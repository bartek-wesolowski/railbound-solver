package model

import model.Action.TakePassenger
import model.Action.ToggleColor
import model.Action.ToggleFork
import model.Board.Companion.buildBoard
import model.Board.Companion.row
import model.Color.PINK
import model.Color.PURPLE
import model.Direction.DOWN
import model.Direction.LEFT
import model.Direction.RIGHT
import model.Direction.UP
import model.Tile.BaseHorizontalTrack.FixedHorizontalTrack
import model.Tile.BaseHorizontalTrack.HorizontalBarrier
import model.Tile.BaseHorizontalTrack.HorizontalStop
import model.Tile.BaseHorizontalTrack.HorizontalTrack
import model.Tile.BaseVerticalTrack.VerticalTrack
import model.Tile.Empty
import model.Tile.EndingTrack
import model.Tile.Fork.BaseUpLeftRightFork.UpLeftRightFork
import model.Tile.Fork.BaseUpLeftRightFork.UpLeftRightSelfToggleableFork
import model.Tile.Fork.BaseUpRightLeftFork.UpRightLeftFork
import model.Tile.Fork.BaseUpRightLeftFork.UpRightLeftSelfToggleableFork
import model.Tile.LeftTunnel
import model.Tile.Obstacle
import model.Tile.Platform.UpPlatform
import model.Tile.UpTunnel
import model.TunnelColor.GRAY
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.util.EnumSet

class BoardTest {
    @Test
    fun pairsTunnelEntrancesWithTheOutwardDirectionAtTheOtherEnd() {
        val leftTunnel = LeftTunnel(GRAY)
        val upTunnel = UpTunnel(GRAY)
        val board = buildBoard {
            row(Empty, leftTunnel, Empty)
            row(Empty, Empty, Empty)
            row(Empty, upTunnel, Empty)
        }

        assertEquals(
            mapOf(
                CarPosition(0, 1, RIGHT) to CarPosition(2, 1, UP),
                CarPosition(2, 1, DOWN) to CarPosition(0, 1, LEFT),
            ),
            board.tunnelExits,
        )
    }

    @Test
    fun marksEmptyConnectionsToStopsAndTheEndingTrackAsRequired() {
        val stop = HorizontalStop(1)
        val platform = UpPlatform(1, isFull = true)
        val board = buildBoard {
            row(FixedHorizontalTrack, stop, Empty, Empty, EndingTrack)
            row(Empty, platform, Empty, Empty, Empty)
        }

        assertEquals(setOf(Position(0, 2), Position(0, 3)), board.requiredTiles)
        assertEquals(Position(1, 1), board.getPlatformPosition(stop))
        assertEquals(platform, board.getPlatform(stop))
    }

    @Test
    fun rejectsInsertionsOutsideTheBoardOrWithBlockedConnections() {
        val board = buildBoard { row(FixedHorizontalTrack, Empty, Obstacle) }

        assertTrue(board.tryInsert(0, 3, HorizontalTrack, emptyMap()).isEmpty())
        assertTrue(board.tryInsert(0, 0, HorizontalTrack, emptyMap()).isEmpty())
        assertTrue(board.tryInsert(0, 1, HorizontalTrack, emptyMap()).isEmpty())
    }

    @Test
    fun branchesOnNeighborUpgradesWhilePreservingPreviousTraversal() {
        val board = buildBoard {
            row(Empty, Empty, Empty)
            row(Empty, Empty, Empty)
            row(Empty, HorizontalTrack, Empty)
        }
        val neighbor = Position(2, 1)

        val branches = board.tryInsert(1, 1, VerticalTrack, emptyMap())
        val afterLeftTraversal = board.tryInsert(1, 1, VerticalTrack, mapOf(neighbor to EnumSet.of(LEFT)))
        val afterBothTraversals = board.tryInsert(1, 1, VerticalTrack, mapOf(neighbor to EnumSet.of(LEFT, RIGHT)))

        assertEquals(2, branches.size)
        assertEquals(setOf(UpLeftRightFork, UpRightLeftFork), branches.map { it[neighbor] }.toSet())
        assertTrue(branches.all { it[1, 1] == VerticalTrack })
        assertEquals(UpLeftRightFork, afterLeftTraversal.single()[neighbor])
        assertTrue(afterBothTraversals.isEmpty())
        assertEquals(HorizontalTrack, board[neighbor])
        assertEquals(Empty, board[1, 1])
    }

    @Test
    fun appliesSwitchAndPassengerActionsToAnIndependentBoard() {
        val stop = HorizontalStop(1)
        val closedBarrier = HorizontalBarrier(PINK, open = false)
        val otherBarrier = HorizontalBarrier(PURPLE, open = false)
        val board = buildBoard {
            row(closedBarrier, stop, otherBarrier, UpLeftRightSelfToggleableFork)
            row(Empty, UpPlatform(1, isFull = true), Empty, Empty)
        }

        val updated = board.withAppliedActions(
            listOf(ToggleColor(PINK), ToggleFork(0, 3), TakePassenger(1, Position(1, 1))),
        )

        assertTrue(board.hasToggleableForks)
        assertEquals(HorizontalBarrier(PINK, open = true), updated[0, 0])
        assertEquals(otherBarrier, updated[0, 2])
        assertEquals(UpRightLeftSelfToggleableFork, updated[0, 3])
        assertTrue(updated.isAllPlatformsEmpty())
        assertFalse(board.isAllPlatformsEmpty())
        assertEquals(closedBarrier, board[0, 0])
        assertEquals(UpLeftRightSelfToggleableFork, board[0, 3])
        assertTrue(board.matches(updated))
    }

    @Test
    fun mergesPlacedTracksWithTheOriginalTileStates() {
        val originalBarrier = HorizontalBarrier(PINK, open = false)
        val original = buildBoard { row(originalBarrier, Empty, EndingTrack) }
        val completedRun = buildBoard { row(originalBarrier.toggled(), HorizontalTrack, EndingTrack) }
        val expected = buildBoard { row(originalBarrier, HorizontalTrack, EndingTrack) }

        val merged = original.merge(completedRun)

        assertEquals(expected, merged)
        assertEquals(expected.hashCode(), merged.hashCode())
    }
}
