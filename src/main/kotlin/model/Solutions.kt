package model

import model.Board.Companion.buildBoard
import model.Board.Companion.row
import model.Color.DARK_GREEN
import model.Color.LIGHT_BLUE
import model.Color.LIGHT_GREEN
import model.Color.ORANGE
import model.Color.PINK
import model.Tile.BaseHorizontalTrack.FixedHorizontalTrack
import model.Tile.BaseHorizontalTrack.HorizontalBarrier
import model.Tile.BaseHorizontalTrack.HorizontalStop
import model.Tile.BaseHorizontalTrack.HorizontalToggle
import model.Tile.BaseHorizontalTrack.HorizontalTrack
import model.Tile.BaseVerticalTrack.FixedVerticalTrack
import model.Tile.BaseVerticalTrack.VerticalBarrier
import model.Tile.BaseVerticalTrack.VerticalStop
import model.Tile.BaseVerticalTrack.VerticalToggle
import model.Tile.BaseVerticalTrack.VerticalTrack
import model.Tile.DownTunnel
import model.Tile.Empty
import model.Tile.EndingTrack
import model.Tile.Fork.BaseDownLeftRightFork.DownLeftRightFork
import model.Tile.Fork.BaseDownLeftRightFork.DownLeftRightSelfToggleableFork
import model.Tile.Fork.BaseDownLeftRightFork.DownLeftRightToggle
import model.Tile.Fork.BaseDownLeftRightFork.DownLeftRightToggleableFork
import model.Tile.Fork.BaseDownLeftRightFork.FixedDownLeftRightFork
import model.Tile.Fork.BaseDownLeftUpFork.DownLeftUpFork
import model.Tile.Fork.BaseDownLeftUpFork.DownLeftUpSelfToggleableFork
import model.Tile.Fork.BaseDownLeftUpFork.DownLeftUpToggle
import model.Tile.Fork.BaseDownLeftUpFork.DownLeftUpToggleableFork
import model.Tile.Fork.BaseDownLeftUpFork.FixedDownLeftUpFork
import model.Tile.Fork.BaseDownRightLeftFork.DownRightLeftFork
import model.Tile.Fork.BaseDownRightLeftFork.DownRightLeftSelfToggleableFork
import model.Tile.Fork.BaseDownRightLeftFork.DownRightLeftToggleableFork
import model.Tile.Fork.BaseDownRightLeftFork.FixedDownRightLeftFork
import model.Tile.Fork.BaseDownRightUpFork.DownRightUpFork
import model.Tile.Fork.BaseDownRightUpFork.DownRightUpSelfToggleableFork
import model.Tile.Fork.BaseDownRightUpFork.DownRightUpToggleableFork
import model.Tile.Fork.BaseDownRightUpFork.FixedDownRightUpFork
import model.Tile.Fork.BaseUpLeftDownFork.FixedUpLeftDownFork
import model.Tile.Fork.BaseUpLeftDownFork.UpLeftDownFork
import model.Tile.Fork.BaseUpLeftDownFork.UpLeftDownSelfToggleableFork
import model.Tile.Fork.BaseUpLeftDownFork.UpLeftDownToggleableFork
import model.Tile.Fork.BaseUpLeftRightFork.FixedUpLeftRightFork
import model.Tile.Fork.BaseUpLeftRightFork.UpLeftRightFork
import model.Tile.Fork.BaseUpLeftRightFork.UpLeftRightSelfToggleableFork
import model.Tile.Fork.BaseUpLeftRightFork.UpLeftRightToggle
import model.Tile.Fork.BaseUpLeftRightFork.UpLeftRightToggleableFork
import model.Tile.Fork.BaseUpRightDownFork.FixedUpRightDownFork
import model.Tile.Fork.BaseUpRightDownFork.UpRightDownFork
import model.Tile.Fork.BaseUpRightDownFork.UpRightDownSelfToggleableFork
import model.Tile.Fork.BaseUpRightDownFork.UpRightDownToggleableFork
import model.Tile.Fork.BaseUpRightLeftFork.FixedUpRightLeftFork
import model.Tile.Fork.BaseUpRightLeftFork.UpRightLeftFork
import model.Tile.Fork.BaseUpRightLeftFork.UpRightLeftToggle
import model.Tile.Fork.BaseUpRightLeftFork.UpRightLeftToggleableFork
import model.Tile.LeftTunnel
import model.Tile.Obstacle
import model.Tile.Platform.DownPlatform
import model.Tile.Platform.LeftPlatform
import model.Tile.Platform.RightPlatform
import model.Tile.Platform.UpPlatform
import model.Tile.RightTunnel
import model.Tile.Turn.BaseDownLeftTurn.DownLeftToggle
import model.Tile.Turn.BaseDownLeftTurn.DownLeftTurn
import model.Tile.Turn.BaseDownLeftTurn.FixedDownLeftTurn
import model.Tile.Turn.BaseDownRightTurn.DownRightBarrier
import model.Tile.Turn.BaseDownRightTurn.DownRightToggle
import model.Tile.Turn.BaseDownRightTurn.DownRightTurn
import model.Tile.Turn.BaseDownRightTurn.FixedDownRightTurn
import model.Tile.Turn.BaseUpLeftTurn.FixedUpLeftTurn
import model.Tile.Turn.BaseUpLeftTurn.UpLeftToggle
import model.Tile.Turn.BaseUpLeftTurn.UpLeftTurn
import model.Tile.Turn.BaseUpRightTurn.FixedUpRightTurn
import model.Tile.Turn.BaseUpRightTurn.UpRightBarrier
import model.Tile.Turn.BaseUpRightTurn.UpRightToggle
import model.Tile.Turn.BaseUpRightTurn.UpRightTurn
import model.Tile.UpTunnel
import model.TunnelColor.BEIGE
import model.TunnelColor.BROWN
import model.TunnelColor.GRAY
import model.TunnelColor.GREEN
import model.TunnelColor.LIGHT_GRAY
import model.TunnelColor.MINT
import model.TunnelColor.NAVY
import model.TunnelColor.PURPLE

object Solutions {
    object World1 {
        val level1_1 = setOf(
            buildBoard {
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, HorizontalTrack, EndingTrack)
            }
        )
        val level1_2 = setOf(
            buildBoard {
                row(DownRightTurn, HorizontalTrack, DownLeftTurn, Obstacle, DownRightTurn, EndingTrack)
                row(VerticalTrack, Obstacle, VerticalTrack, Obstacle, VerticalTrack, Obstacle)
                row(FixedVerticalTrack, Obstacle, UpRightTurn, HorizontalTrack, UpLeftTurn, Obstacle)
            }
        )
        val level1_3 = setOf(
            buildBoard {
                row(FixedHorizontalTrack, FixedDownLeftRightFork, FixedHorizontalTrack, DownRightTurn, EndingTrack)
                row(Empty, FixedVerticalTrack, Empty, FixedVerticalTrack, Empty)
                row(Empty, FixedUpRightTurn, FixedHorizontalTrack, FixedUpLeftTurn, Empty)
            }
        )
        val level1_4 = setOf(
            buildBoard {
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty)
                row(Empty, FixedDownRightTurn, Empty, FixedDownLeftTurn, Empty)
                row(FixedHorizontalTrack, DownLeftTurn, Obstacle, DownRightTurn, EndingTrack)
                row(Empty, FixedUpRightTurn, HorizontalTrack, FixedUpLeftTurn, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty)
                row(Empty, FixedDownRightTurn, HorizontalTrack, FixedDownLeftTurn, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Obstacle, UpRightTurn, EndingTrack)
                row(Empty, FixedUpRightTurn, Empty, FixedUpLeftTurn, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty)
            }
        )
        val level1_5 = setOf(
            buildBoard {
                row(DownRightTurn, HorizontalTrack, HorizontalTrack, EndingTrack)
                row(VerticalTrack, Obstacle, Obstacle, Obstacle)
                row(UpRightTurn, HorizontalTrack, HorizontalTrack, FixedHorizontalTrack)
            }
        )
        val level1_6 = setOf(
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, HorizontalTrack, EndingTrack)
                row(Empty, Empty, Empty, Empty, Empty)
            }
        )
        val level1_7 = setOf(
            buildBoard {
                row(FixedVerticalTrack, Empty, Empty)
                row(VerticalTrack, Obstacle, Empty)
                row(UpRightTurn, HorizontalTrack, EndingTrack)
            }
        )
        val level1_8 = setOf(
            buildBoard {
                row(FixedHorizontalTrack, FixedHorizontalTrack, FixedDownRightLeftFork, EndingTrack)
                row(Empty, DownRightTurn, UpLeftTurn, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty)
            },
            buildBoard {
                row(FixedHorizontalTrack, FixedHorizontalTrack, FixedDownRightLeftFork, EndingTrack)
                row(Empty, Empty, VerticalTrack, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, UpLeftTurn, Empty)
            }
        )
        val level1_9 = setOf(
            buildBoard {
                row(FixedVerticalTrack, Obstacle, FixedVerticalTrack, Empty, Empty)
                row(VerticalTrack, Obstacle, FixedVerticalTrack, Empty, Empty)
                row(UpRightTurn, HorizontalTrack, UpRightLeftFork, FixedHorizontalTrack, EndingTrack)
            }
        )
        val level1_10 = setOf(
            buildBoard {
                row(FixedHorizontalTrack, HorizontalTrack, DownLeftTurn, Empty, Empty)
                row(Empty, FixedDownRightTurn, UpRightLeftFork, FixedDownLeftTurn, Empty)
                row(Empty, FixedVerticalTrack, Obstacle, FixedUpRightDownFork, EndingTrack)
                row(Empty, FixedUpRightTurn, DownLeftTurn, FixedUpLeftTurn, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, UpLeftTurn, Empty, Empty)
            }
        )
        val level1_11 = setOf(
            buildBoard {
                row(DownRightTurn, FixedHorizontalTrack, DownLeftTurn, Empty)
                row(VerticalTrack, Obstacle, UpRightTurn, EndingTrack)
                row(UpRightTurn, FixedHorizontalTrack, Empty, Empty)
            }
        )
        val level1_11A = setOf(
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty, Empty)
                row(Empty, FixedHorizontalTrack, DownRightLeftFork, DownLeftTurn, Empty, Empty)
                row(Empty, Empty, VerticalTrack, VerticalTrack, Obstacle, Empty)
                row(Empty, FixedHorizontalTrack, UpLeftDownFork, UpRightTurn, HorizontalTrack, EndingTrack)
                row(Empty, Empty, VerticalTrack, Empty, Obstacle, Empty)
                row(Empty, FixedHorizontalTrack, UpLeftTurn, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, Empty, Empty)
            }
        )
        val level1_11B = setOf(
            buildBoard {
                row(DownRightTurn, HorizontalTrack, HorizontalTrack, DownLeftTurn, Empty, Empty)
                row(UpRightTurn, FixedHorizontalTrack, DownLeftTurn, VerticalTrack, Empty, Empty)
                row(Empty, Empty, VerticalTrack, VerticalTrack, Obstacle, Empty)
                row(DownRightTurn, FixedHorizontalTrack, UpLeftTurn, UpRightTurn, HorizontalTrack, EndingTrack)
                row(VerticalTrack, Empty, Empty, Empty, Obstacle, Empty)
                row(UpRightTurn, FixedHorizontalTrack, Empty, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty, Empty)
                row(DownRightTurn, FixedHorizontalTrack, DownLeftTurn, Empty, Empty, Empty)
                row(VerticalTrack, Empty, VerticalTrack, Empty, Obstacle, Empty)
                row(VerticalTrack, FixedHorizontalTrack, UpLeftDownFork, DownRightTurn, HorizontalTrack, EndingTrack)
                row(DownRightUpFork, HorizontalTrack, UpLeftTurn, VerticalTrack, Obstacle, Empty)
                row(UpRightTurn, FixedHorizontalTrack, HorizontalTrack, UpLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty, Empty)
                row(DownRightTurn, FixedHorizontalTrack, Empty, Empty, Empty, Empty)
                row(DownRightUpFork, HorizontalTrack, DownLeftTurn, Empty, Obstacle, Empty)
                row(VerticalTrack, FixedHorizontalTrack, UpLeftDownFork, DownRightTurn, HorizontalTrack, EndingTrack)
                row(DownRightUpFork, HorizontalTrack, UpLeftTurn, VerticalTrack, Obstacle, Empty)
                row(UpRightTurn, FixedHorizontalTrack, HorizontalTrack, UpLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, Empty, Empty, Empty)
            }
        )
        val level1_12 = setOf(
            buildBoard {
                row(FixedHorizontalTrack, HorizontalTrack, DownRightLeftFork, HorizontalTrack, EndingTrack)
                row(Empty, Empty, UpRightTurn, DownLeftTurn, Empty)
                row(Empty, Empty, FixedHorizontalTrack, UpLeftTurn, Empty)
            },
        )
        val level1_12A = setOf(
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, DownRightLeftFork, FixedHorizontalTrack, EndingTrack)
                row(Empty, UpRightTurn, UpLeftTurn, Empty, Empty)
            },
            buildBoard {
                row(Empty, DownRightTurn, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, UpRightLeftFork, UpRightLeftFork, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, Empty, Empty, Empty)
            }
        )
        val level1_13 = setOf(
            buildBoard {
                row(FixedHorizontalTrack, DownLeftTurn, Empty, DownRightTurn, FixedHorizontalTrack)
                row(Empty, VerticalTrack, Obstacle, VerticalTrack, Empty)
                row(Empty, DownRightUpFork, HorizontalTrack, UpLeftTurn, Empty)
                row(Empty, VerticalTrack, Obstacle, Empty, Empty)
                row(Empty, UpRightTurn, HorizontalTrack, HorizontalTrack, EndingTrack)
            }
        )
        val level1_13A = setOf(
            buildBoard {
                row(Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, DownLeftUpFork, UpRightTurn, FixedHorizontalTrack)
                row(Empty, VerticalTrack, VerticalTrack, Empty, Empty)
                row(Empty, VerticalTrack, VerticalTrack, Empty, Empty)
                row(Empty, VerticalTrack, VerticalTrack, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, UpRightTurn, HorizontalTrack, EndingTrack)
            },
            buildBoard {
                row(Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, DownLeftUpFork, UpRightTurn, FixedHorizontalTrack)
                row(Empty, VerticalTrack, VerticalTrack, Empty, Empty)
                row(Empty, VerticalTrack, VerticalTrack, Empty, Empty)
                row(Empty, VerticalTrack, UpRightTurn, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, UpRightTurn, EndingTrack)
            },
            buildBoard {
                row(Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, DownLeftUpFork, UpRightTurn, FixedHorizontalTrack)
                row(Empty, VerticalTrack, VerticalTrack, Empty, Empty)
                row(Empty, VerticalTrack, UpRightTurn, DownLeftTurn, Empty)
                row(Empty, VerticalTrack, Empty, VerticalTrack, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, UpRightTurn, EndingTrack)
            },
            buildBoard {
                row(Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, DownLeftUpFork, UpRightTurn, FixedHorizontalTrack)
                row(Empty, VerticalTrack, UpRightTurn, DownLeftTurn, Empty)
                row(Empty, VerticalTrack, Empty, VerticalTrack, Empty)
                row(Empty, VerticalTrack, Empty, VerticalTrack, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, UpRightTurn, EndingTrack)
            },
        )
        val level1_14 = setOf(
            buildBoard {
                row(DownRightTurn, HorizontalTrack, HorizontalTrack, HorizontalTrack, DownLeftTurn, Empty)
                row(UpRightDownFork, FixedHorizontalTrack, FixedHorizontalTrack, DownLeftTurn, UpRightTurn, EndingTrack)
                row(UpRightTurn, HorizontalTrack, HorizontalTrack, UpLeftTurn, Empty, Empty)
            },
            buildBoard {
                row(DownRightTurn, HorizontalTrack, HorizontalTrack, DownLeftTurn, Empty, Empty)
                row(DownRightUpFork, FixedHorizontalTrack, FixedHorizontalTrack, UpLeftTurn, DownRightTurn, EndingTrack)
                row(UpRightTurn, HorizontalTrack, HorizontalTrack, HorizontalTrack, UpLeftTurn, Empty)
            }
        )
        val level1_14A = setOf(
            buildBoard {
                row(DownRightTurn, HorizontalTrack, HorizontalTrack, DownRightLeftFork, HorizontalTrack, DownLeftTurn, Empty, Empty)
                row(UpRightDownFork, FixedHorizontalTrack, FixedHorizontalTrack, DownLeftUpFork, Empty, UpRightTurn, FixedHorizontalTrack, EndingTrack)
                row(UpRightTurn, HorizontalTrack, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(DownRightTurn, HorizontalTrack, HorizontalTrack, DownRightLeftFork, DownLeftTurn, Empty, Empty, Empty)
                row(UpRightDownFork, FixedHorizontalTrack, FixedHorizontalTrack, DownLeftUpFork, UpRightTurn, HorizontalTrack, FixedHorizontalTrack, EndingTrack)
                row(UpRightTurn, HorizontalTrack, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(DownRightTurn, HorizontalTrack, HorizontalTrack, DownLeftTurn, Empty, Empty, Empty, Empty)
                row(DownRightUpFork, FixedHorizontalTrack, FixedHorizontalTrack, UpLeftDownFork, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(UpRightTurn, HorizontalTrack, HorizontalTrack, UpRightLeftFork, HorizontalTrack, UpLeftTurn, Empty, Empty)
            },
            buildBoard {
                row(DownRightTurn, HorizontalTrack, HorizontalTrack, DownLeftTurn, Empty, Empty, Empty, Empty)
                row(DownRightUpFork, FixedHorizontalTrack, FixedHorizontalTrack, UpLeftDownFork, DownRightTurn, HorizontalTrack, FixedHorizontalTrack, EndingTrack)
                row(UpRightTurn, HorizontalTrack, HorizontalTrack, UpRightLeftFork, UpLeftTurn, Empty, Empty, Empty)
            }
        )
        val level1_15 = setOf(
            buildBoard {
                row(FixedHorizontalTrack, FixedHorizontalTrack, DownLeftTurn, DownRightTurn, FixedHorizontalTrack, FixedHorizontalTrack)
                row(Empty, DownRightTurn, FixedUpLeftTurn, FixedUpRightTurn, DownLeftTurn, Empty)
                row(Empty, UpRightTurn, FixedDownLeftTurn, FixedDownRightTurn, UpLeftTurn, Empty)
                row(FixedHorizontalTrack, FixedHorizontalTrack, UpRightLeftFork, UpRightLeftFork, FixedHorizontalTrack, EndingTrack)
            }
        )
        val level1_15A = setOf(
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, FixedHorizontalTrack, DownLeftTurn, VerticalTrack, DownRightUpFork, FixedHorizontalTrack, FixedHorizontalTrack)
                row(Empty, DownRightTurn, FixedUpLeftTurn, VerticalTrack, FixedUpRightTurn, DownLeftTurn, Empty)
                row(Empty, FixedVerticalTrack, Empty, FixedVerticalTrack, Empty, FixedVerticalTrack, Empty)
                row(Empty, UpRightTurn, FixedDownLeftTurn, VerticalTrack, FixedDownRightTurn, UpLeftTurn, Empty)
                row(FixedHorizontalTrack, FixedHorizontalTrack, DownLeftUpFork, FixedVerticalTrack, UpRightTurn, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty)
            }
        )
        val solutions = mapOf(
            "1-1" to level1_1,
            "1-2" to level1_2,
            "1-3" to level1_3,
            "1-4" to level1_4,
            "1-5" to level1_5,
            "1-6" to level1_6,
            "1-7" to level1_7,
            "1-8" to level1_8,
            "1-9" to level1_9,
            "1-10" to level1_10,
            "1-11" to level1_11,
            "1-11A" to level1_11A,
            "1-11B" to level1_11B,
            "1-12" to level1_12,
            "1-12A" to level1_12A,
            "1-13" to level1_13,
            "1-13A" to level1_13A,
            "1-14" to level1_14,
            "1-14A" to level1_14A,
            "1-15" to level1_15,
            "1-15A" to level1_15A,
        )
    }
    object World2 {
        val level2_1 = setOf(
            buildBoard {
                row(Empty, Empty, Empty, RightTunnel(GRAY), HorizontalTrack, HorizontalTrack, EndingTrack)
                row(Empty, Empty, Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, LeftTunnel(GRAY), Empty, Empty, Empty)
            },
        )
        val level2_2 = setOf(
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, EndingTrack)
                row(Empty, Empty, Empty, VerticalTrack, Empty)
                row(RightTunnel(GRAY), DownLeftTurn, Empty, UpRightTurn, LeftTunnel(GRAY))
                row(Empty, VerticalTrack, Empty, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, Empty)
            }
        )
        val level2_3 = setOf(
            buildBoard {
                row(
                    RightTunnel(GRAY),
                    FixedHorizontalTrack,
                    FixedHorizontalTrack,
                    FixedHorizontalTrack,
                    EndingTrack
                )
                row(Empty, Empty, Empty, Empty, Empty)
                row(Empty, DownRightTurn, HorizontalTrack, DownLeftRightFork, FixedHorizontalTrack)
                row(RightTunnel(GRAY), UpLeftTurn, Empty, VerticalTrack, Empty)
                row(Empty, Empty, Empty, UpRightTurn, FixedHorizontalTrack)
            },
            buildBoard {
                row(
                    RightTunnel(GRAY),
                    FixedHorizontalTrack,
                    FixedHorizontalTrack,
                    FixedHorizontalTrack,
                    EndingTrack
                )
                row(Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, DownRightTurn, DownLeftRightFork, FixedHorizontalTrack)
                row(
                    RightTunnel(GRAY),
                    HorizontalTrack,
                    UpLeftTurn,
                    VerticalTrack,
                    Empty
                )
                row(Empty, Empty, Empty, UpRightTurn, FixedHorizontalTrack)
            }
        )
        val level2_3A = setOf(
            buildBoard {
                row(RightTunnel(GRAY), DownLeftTurn, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(Obstacle, FixedVerticalTrack, UpRightTurn, DownLeftTurn, Empty)
                row(Obstacle, UpRightTurn, FixedHorizontalTrack, VerticalTrack, Empty)
                row(Obstacle, Obstacle, Obstacle, VerticalTrack, Empty)
                row(Empty, Empty, Empty, UpRightDownFork, FixedHorizontalTrack)
                row(RightTunnel(GRAY), HorizontalTrack, HorizontalTrack, UpLeftDownFork, Empty)
                row(Empty, Empty, Empty, UpRightTurn, FixedHorizontalTrack)
            }
        )
        val level2_3B = setOf(
            buildBoard {
                row(Empty, Empty, RightTunnel(GRAY), HorizontalTrack, HorizontalTrack, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, Obstacle, Empty, Empty, Obstacle, Empty)
                row(Empty, Empty, Obstacle, DownRightTurn, FixedHorizontalTrack, Obstacle, Empty)
                row(Empty, Empty, Obstacle, UpRightTurn, DownLeftTurn, Obstacle, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, DownLeftRightFork, HorizontalTrack, UpLeftTurn, Empty, Empty)
                row(Empty, UpRightDownFork, UpRightLeftFork, HorizontalTrack, HorizontalTrack, HorizontalTrack, LeftTunnel(GRAY))
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, RightTunnel(GRAY), DownLeftTurn, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, Obstacle, UpRightDownFork, UpLeftTurn, Obstacle, Empty)
                row(Empty, Empty, Obstacle, UpRightTurn, FixedHorizontalTrack, Obstacle, Empty)
                row(Empty, Empty, Obstacle, Empty, Empty, Obstacle, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, HorizontalTrack, DownLeftTurn, DownRightTurn, DownLeftTurn, Empty)
                row(Empty, VerticalTrack, Empty, UpRightTurn, UpRightLeftFork, UpRightLeftFork, LeftTunnel(GRAY))
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, RightTunnel(GRAY), DownLeftTurn, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, Obstacle, UpRightDownFork, UpLeftTurn, Obstacle, Empty)
                row(Empty, Empty, Obstacle, UpRightTurn, FixedHorizontalTrack, Obstacle, Empty)
                row(Empty, Empty, Obstacle, Empty, Empty, Obstacle, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, DownLeftTurn, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(Empty, VerticalTrack, UpRightTurn, HorizontalTrack, UpRightLeftFork, UpRightLeftFork, LeftTunnel(GRAY))
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, RightTunnel(GRAY), DownLeftTurn, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, Obstacle, UpRightDownFork, UpLeftTurn, Obstacle, Empty)
                row(Empty, Empty, Obstacle, UpRightTurn, FixedHorizontalTrack, Obstacle, Empty)
                row(Empty, Empty, Obstacle, Empty, Empty, Obstacle, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, HorizontalTrack, DownRightLeftFork, DownLeftRightFork, DownLeftTurn, Empty)
                row(Empty, VerticalTrack, Empty, UpRightTurn, UpRightLeftFork, UpRightLeftFork, LeftTunnel(GRAY))
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, RightTunnel(GRAY), DownLeftTurn, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, Obstacle, UpRightDownFork, UpLeftTurn, Obstacle, Empty)
                row(Empty, Empty, Obstacle, UpRightTurn, FixedHorizontalTrack, Obstacle, Empty)
                row(Empty, Empty, Obstacle, Empty, Empty, Obstacle, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, HorizontalTrack, DownLeftTurn, Empty, Empty, Empty)
                row(Empty, VerticalTrack, Empty, UpRightTurn, DownRightLeftFork, DownRightLeftFork, LeftTunnel(GRAY))
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, UpRightTurn, UpLeftTurn, Empty)
            },
            buildBoard {
                row(Empty, Empty, RightTunnel(GRAY), DownLeftTurn, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, Obstacle, UpRightDownFork, UpLeftTurn, Obstacle, Empty)
                row(Empty, Empty, Obstacle, UpRightTurn, FixedHorizontalTrack, Obstacle, Empty)
                row(Empty, Empty, Obstacle, Empty, Empty, Obstacle, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, DownRightLeftFork, HorizontalTrack, DownLeftRightFork, DownLeftTurn, Empty)
                row(Empty, UpRightDownFork, UpLeftTurn, Empty, UpRightTurn, UpRightLeftFork, LeftTunnel(GRAY))
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, RightTunnel(GRAY), DownLeftTurn, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, Obstacle, UpRightDownFork, UpLeftTurn, Obstacle, Empty)
                row(Empty, Empty, Obstacle, UpRightTurn, FixedHorizontalTrack, Obstacle, Empty)
                row(Empty, Empty, Obstacle, Empty, Empty, Obstacle, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, DownLeftTurn, Empty, Empty, Empty, Empty)
                row(Empty, VerticalTrack, UpRightTurn, HorizontalTrack, DownRightLeftFork, DownRightLeftFork, LeftTunnel(GRAY))
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, UpRightTurn, UpLeftTurn, Empty)
            }
        )
        val level2_4 = setOf(
            buildBoard {
                row(Empty, Empty, Empty, Empty, DownTunnel(GRAY), Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, VerticalTrack, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, UpLeftRightFork, DownLeftTurn, VerticalTrack, Empty)
                row(Empty, Empty, FixedHorizontalTrack, UpLeftTurn, UpRightTurn, EndingTrack)
            }
        )
        val level2_4A = setOf(
            buildBoard {
                row(Empty, Empty, DownTunnel(GRAY), Empty, Empty)
                row(Empty, Empty, FixedVerticalTrack, DownRightTurn, DownLeftTurn)
                row(Empty, DownRightTurn, UpRightLeftFork, UpLeftRightFork, UpLeftTurn)
                row(Empty, UpRightTurn, DownLeftTurn, Empty, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty)
                row(RightTunnel(GRAY), FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, EndingTrack)
            },
            buildBoard {
                row(Empty, Empty, DownTunnel(GRAY), Empty, Empty)
                row(DownRightTurn, DownLeftTurn, FixedVerticalTrack, Empty, Empty)
                row(UpRightTurn, UpRightLeftFork, UpLeftRightFork, DownLeftTurn, Empty)
                row(Empty, Empty, DownRightTurn, UpLeftTurn, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty)
                row(RightTunnel(GRAY), FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, EndingTrack)
            },
            buildBoard {
                row(Empty, Empty, DownTunnel(GRAY), Empty, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty)
                row(DownRightTurn, DownRightLeftFork, UpLeftRightFork, DownLeftTurn, Empty)
                row(UpRightTurn, UpLeftTurn, DownRightTurn, UpLeftTurn, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty)
                row(RightTunnel(GRAY), FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, EndingTrack)
            }, buildBoard {
                row(Empty, Empty, DownTunnel(GRAY), Empty, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty)
                row(Empty, DownRightTurn, UpRightLeftFork, DownLeftRightFork, DownLeftTurn)
                row(Empty, UpRightTurn, DownLeftTurn, UpRightTurn, UpLeftTurn)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty)
                row(RightTunnel(GRAY), FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, EndingTrack)
            }, buildBoard {
                row(Empty, Empty, DownTunnel(GRAY), DownRightTurn, DownLeftTurn)
                row(Empty, Empty, FixedVerticalTrack, DownRightUpFork, UpLeftTurn)
                row(Empty, Empty, UpRightTurn, UpLeftDownFork, Empty)
                row(Empty, Empty, DownRightTurn, UpLeftTurn, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty)
                row(RightTunnel(GRAY), FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, EndingTrack)
            }, buildBoard {
                row(DownRightTurn, DownLeftTurn, DownTunnel(GRAY), Empty, Empty)
                row(UpRightTurn, DownLeftUpFork, FixedVerticalTrack, Empty, Empty)
                row(Empty, UpRightDownFork, UpLeftTurn, Empty, Empty)
                row(Empty, UpRightTurn, DownLeftTurn, Empty, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty)
                row(RightTunnel(GRAY), FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, EndingTrack)
            }
        )
        val level2_5 = setOf(
            buildBoard {
                row(RightTunnel(BROWN), DownLeftTurn, Empty, Empty, DownTunnel(GRAY), Empty, Empty)
                row(Empty, FixedVerticalTrack, Empty, DownRightTurn, FixedUpLeftDownFork, Empty, Empty)
                row(Empty, FixedVerticalTrack, FixedVerticalTrack, FixedVerticalTrack, Empty, DownRightTurn, EndingTrack)
                row(Empty, FixedVerticalTrack, UpRightTurn, UpLeftTurn, FixedDownRightUpFork, UpLeftTurn, Empty)
                row(RightTunnel(GRAY), UpLeftTurn, Empty, Empty, UpTunnel(BROWN), Empty, Empty)
            }
        )
        val level2_5A = setOf(
            buildBoard {
                row(FixedVerticalTrack, Empty, DownTunnel(GRAY), Empty, FixedVerticalTrack)
                row(UpRightTurn, DownLeftTurn, UpRightDownFork, HorizontalTrack, UpLeftTurn)
                row(Obstacle, UpRightTurn, UpLeftTurn, Empty, Obstacle)
                row(DownRightTurn, HorizontalTrack, DownRightLeftFork, DownLeftTurn, Empty)
                row(FixedVerticalTrack, Empty, UpTunnel(GRAY), UpRightTurn, EndingTrack)
            }
        )
        val level2_5B = setOf(
            buildBoard {
                row(FixedVerticalTrack, Empty, DownTunnel(BROWN), Empty, FixedVerticalTrack)
                row(UpRightTurn, DownLeftTurn, UpRightTurn, DownLeftRightFork, UpLeftTurn)
                row(RightTunnel(GRAY), UpLeftTurn, Obstacle, UpRightTurn, LeftTunnel(GRAY))
                row(DownRightTurn, HorizontalTrack, DownRightLeftFork, DownLeftTurn, Empty)
                row(FixedVerticalTrack, Empty, UpTunnel(BROWN), UpRightTurn, EndingTrack)
            }
        )
        val level2_6 = setOf(
            buildBoard {
                row(FixedHorizontalTrack, HorizontalTrack, LeftTunnel(BROWN), Empty, Empty, DownTunnel(GRAY), Empty)
                row(Empty, Empty, Empty, Empty, Empty, VerticalTrack, Empty)
                row(Obstacle, Obstacle, Empty, Empty, DownRightTurn, UpRightLeftFork, EndingTrack)
                row(Empty, Empty, Empty, Empty, UpRightTurn, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, LeftTunnel(GRAY), Empty, Empty, UpTunnel(BROWN), Empty)
            }
        )
        val level2_6A = setOf(
            buildBoard {
                row(RightTunnel(BROWN), DownLeftRightFork, DownLeftRightFork, FixedHorizontalTrack, Empty, DownTunnel(GRAY), Empty)
                row(Empty, UpRightTurn, UpLeftTurn, Empty, Empty, FixedVerticalTrack, Empty)
                row(Empty, Obstacle, Obstacle, Obstacle, Empty, FixedDownRightUpFork, EndingTrack)
                row(Empty, DownRightTurn, DownLeftTurn, Empty, Empty, FixedVerticalTrack, Empty)
                row(RightTunnel(GRAY), UpLeftTurn, UpRightTurn, FixedHorizontalTrack, Empty, UpTunnel(BROWN), Empty)
            }
        )
        val level2_7 = setOf(
            buildBoard {
                row(Empty, DownTunnel(GRAY), Empty, Empty, DownTunnel(BROWN), Empty, Empty)
                row(Empty, VerticalTrack, Empty, Empty, VerticalTrack, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftDownFork, Empty, FixedHorizontalTrack, UpLeftTurn, DownRightTurn, EndingTrack)
                row(Empty, VerticalTrack, Empty, Empty, DownRightTurn, UpLeftTurn, Empty)
                row(Empty, UpTunnel(BROWN), Empty, Empty, UpTunnel(GRAY), Empty, Empty)
            },
            buildBoard {
                row(Empty, DownTunnel(GRAY), Empty, Empty, DownTunnel(BROWN), Empty, Empty)
                row(Empty, VerticalTrack, Empty, Empty, UpRightTurn, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, DownLeftUpFork, Empty, FixedHorizontalTrack, DownLeftTurn, UpRightTurn, EndingTrack)
                row(Empty, VerticalTrack, Empty, Empty, VerticalTrack, Empty, Empty)
                row(Empty, UpTunnel(BROWN), Empty, Empty, UpTunnel(GRAY), Empty, Empty)
            }
        )
        val level2_7A = setOf(
            buildBoard {
                row(Empty, DownTunnel(GRAY), Empty, DownTunnel(PURPLE), Empty, DownTunnel(BROWN), Empty, Empty)
                row(Empty, VerticalTrack, Empty, VerticalTrack, Obstacle, UpRightTurn, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, DownLeftUpFork, FixedHorizontalTrack, DownLeftUpFork, FixedHorizontalTrack, DownLeftTurn, UpRightTurn, EndingTrack)
                row(Empty, VerticalTrack, Empty, VerticalTrack, Obstacle, VerticalTrack, Empty, Empty)
                row(Empty, UpTunnel(BROWN), Empty, UpTunnel(GRAY), Empty, UpTunnel(PURPLE), Empty, Empty)
            },
            buildBoard {
                row(Empty, DownTunnel(GRAY), Empty, DownTunnel(PURPLE), Empty, DownTunnel(BROWN), Empty, Empty)
                row(Empty, Empty, Empty, VerticalTrack, Obstacle, UpRightTurn, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, DownLeftTurn, FixedHorizontalTrack, DownLeftUpFork, FixedHorizontalTrack, DownLeftTurn, UpRightTurn, EndingTrack)
                row(Empty, DownRightUpFork, HorizontalTrack, UpLeftTurn, Obstacle, VerticalTrack, Empty, Empty)
                row(Empty, UpTunnel(BROWN), Empty, UpTunnel(GRAY), Empty, UpTunnel(PURPLE), Empty, Empty)
            }
        )
        val level2_7B = setOf(
            buildBoard {
                row(Empty, Empty, DownTunnel(BROWN), Empty, DownTunnel(GRAY), Empty, Empty, Empty)
                row(Empty, DownRightTurn, UpLeftRightFork, DownLeftTurn, UpRightTurn, HorizontalTrack, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, DownLeftUpFork, FixedHorizontalTrack, UpLeftTurn, FixedHorizontalTrack, DownLeftTurn, UpRightTurn, EndingTrack)
                row(Empty, UpRightTurn, DownLeftTurn, Empty, DownRightTurn, UpLeftTurn, Empty, Empty)
                row(Empty, Empty, UpTunnel(GRAY), Empty, UpTunnel(BROWN), Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, DownTunnel(BROWN), Empty, DownTunnel(GRAY), Empty, Empty, Empty)
                row(Empty, DownRightTurn, UpLeftTurn, Empty, UpRightTurn, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftDownFork, FixedHorizontalTrack, DownLeftTurn, FixedHorizontalTrack, UpLeftTurn, DownRightTurn, EndingTrack)
                row(Empty, UpRightTurn, DownLeftRightFork, UpLeftTurn, DownRightTurn, HorizontalTrack, UpLeftTurn, Empty)
                row(Empty, Empty, UpTunnel(GRAY), Empty, UpTunnel(BROWN), Empty, Empty, Empty)
            }
        )
        val level2_8 = setOf(
            buildBoard {
                row(Empty, DownRightTurn, HorizontalTrack, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftDownFork, RightTunnel(GRAY), UpLeftTurn, DownRightTurn, FixedHorizontalTrack)
                row(Empty, UpRightTurn, DownLeftRightFork, HorizontalTrack, UpLeftTurn, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, EndingTrack)
            }
        )
        val level2_9 = setOf(
            buildBoard {
                row(Empty, Empty, Empty, Empty, FixedVerticalTrack, Empty, DownTunnel(BROWN), Empty)
                row(Empty, Empty, Empty, Empty, VerticalTrack, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, VerticalTrack, Empty, Empty, Empty)
                row(RightTunnel(GRAY), Empty, Empty, FixedHorizontalTrack, DownLeftUpFork, Empty, DownRightTurn, EndingTrack)
                row(Empty, Empty, Empty, Empty, VerticalTrack, Empty, VerticalTrack, Empty)
                row(Empty, Empty, FixedVerticalTrack, DownRightTurn, UpRightLeftFork, HorizontalTrack, UpLeftTurn, Empty)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty, Empty)
                row(RightTunnel(BROWN), Empty, Empty, Empty, LeftTunnel(GRAY), Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, FixedVerticalTrack, Empty, DownTunnel(BROWN), Empty)
                row(Empty, Empty, Empty, Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, Empty)
                row(Empty, Empty, Empty, Empty, Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), Empty, DownRightTurn, FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, HorizontalTrack, EndingTrack)
                row(Empty, Empty, VerticalTrack, Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty, Empty, Empty)
                row(Empty, DownRightTurn, UpLeftDownFork, Empty, Empty, Empty, Empty, Empty)
                row(RightTunnel(BROWN), UpRightLeftFork, UpLeftTurn, Empty, LeftTunnel(GRAY), Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, FixedVerticalTrack, Empty, DownTunnel(BROWN), Empty)
                row(Empty, Empty, Empty, Empty, VerticalTrack, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, VerticalTrack, Empty, Empty, Empty)
                row(RightTunnel(GRAY), Empty, Empty, FixedHorizontalTrack, DownLeftUpFork, Empty, DownRightTurn, EndingTrack)
                row(Empty, Empty, Empty, Empty, VerticalTrack, DownRightTurn, UpLeftTurn, Empty)
                row(Empty, Empty, FixedVerticalTrack, DownRightTurn, UpRightLeftFork, UpLeftTurn, Empty, Empty)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty, Empty)
                row(RightTunnel(BROWN), Empty, Empty, Empty, LeftTunnel(GRAY), Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, FixedVerticalTrack, Empty, DownTunnel(BROWN), Empty)
                row(Empty, Empty, Empty, Empty, VerticalTrack, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, VerticalTrack, Empty, Empty, Empty)
                row(RightTunnel(GRAY), Empty, Empty, FixedHorizontalTrack, DownLeftUpFork, DownRightTurn, HorizontalTrack, EndingTrack)
                row(Empty, Empty, Empty, Empty, VerticalTrack, VerticalTrack, Empty, Empty)
                row(Empty, Empty, FixedVerticalTrack, DownRightTurn, UpRightLeftFork, UpLeftTurn, Empty, Empty)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty, Empty)
                row(RightTunnel(BROWN), Empty, Empty, Empty, LeftTunnel(GRAY), Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, FixedVerticalTrack, Empty, DownTunnel(BROWN), Empty)
                row(Empty, Empty, Empty, Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, Empty)
                row(Empty, Empty, Empty, Empty, Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, HorizontalTrack, FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, HorizontalTrack, EndingTrack)
                row(Empty, Empty, Empty, Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, VerticalTrack, Empty, Empty, Empty, Empty, Empty)
                row(RightTunnel(BROWN), HorizontalTrack, UpRightLeftFork, HorizontalTrack, LeftTunnel(GRAY), Empty, Empty, Empty)
            }
        )
        val solutions = mapOf(
            "2-1" to level2_1,
            "2-2" to level2_2,
            "2-3" to level2_3,
            "2-3A" to level2_3A,
            "2-3B" to level2_3B,
            "2-4" to level2_4,
            "2-4A" to level2_4A,
            "2-5" to level2_5,
            "2-5A" to level2_5A,
            "2-5B" to level2_5B,
            "2-6" to level2_6,
            "2-6A" to level2_6A,
            "2-7" to level2_7,
            "2-7A" to level2_7A,
            "2-7B" to level2_7B,
            "2-8" to level2_8,
            "2-9" to level2_9,
        )
    }

    object World3 {
        val level3_1 = setOf(
            buildBoard {
                row(FixedHorizontalTrack, HorizontalBarrier(DARK_GREEN, false), HorizontalTrack, DownRightLeftFork, HorizontalTrack, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, Empty, VerticalToggle(DARK_GREEN), Empty, Empty, Empty)
                row(Empty, Empty, Empty, VerticalTrack, Empty, Empty, Empty)
                row(Empty, Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty)
            }
        )
        val level3_2 = setOf(
            buildBoard {
                row(Empty, Empty, Empty, FixedVerticalTrack, Empty, Empty)
                row(Empty, Empty, Empty, VerticalBarrier(DARK_GREEN, false), Empty, Empty)
                row(Empty, Empty, DownRightTurn, UpRightLeftFork, DownLeftTurn, Empty)
                row(Empty, Empty, UpRightTurn, DownLeftTurn, VerticalTrack, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalToggle(DARK_GREEN), UpLeftTurn, UpRightTurn, EndingTrack)
            }
        )
        val level3_3 = setOf(
            buildBoard {
                row(DownRightTurn, HorizontalBarrier(DARK_GREEN, false), FixedHorizontalTrack, DownRightTurn, FixedDownLeftRightFork, FixedHorizontalTrack)
                row(UpRightTurn, DownRightLeftFork, DownRightLeftFork, UpLeftTurn, VerticalToggle(DARK_GREEN), Empty)
                row(Empty, UpRightTurn, UpLeftTurn, Empty, FixedUpRightTurn, EndingTrack)
            },
            buildBoard {
                row(DownRightTurn, HorizontalBarrier(DARK_GREEN, false), FixedHorizontalTrack, DownRightTurn, FixedDownLeftRightFork, FixedHorizontalTrack)
                row(UpRightTurn, HorizontalTrack, DownRightLeftFork, UpLeftDownFork, VerticalToggle(DARK_GREEN), Empty)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, FixedUpRightTurn, EndingTrack)
            },
            buildBoard {
                row(DownRightTurn, HorizontalBarrier(DARK_GREEN, false), FixedHorizontalTrack, DownRightTurn, FixedDownLeftRightFork, FixedHorizontalTrack)
                row(DownRightUpFork, DownRightLeftFork, HorizontalTrack, UpLeftTurn, VerticalToggle(DARK_GREEN), Empty)
                row(UpRightTurn, UpLeftTurn, Empty, Empty, FixedUpRightTurn, EndingTrack)
            }
        )
        val level3_3A = setOf(
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty)
                row(Empty, Empty, Empty, FixedVerticalTrack, Empty, Empty)
                row(DownRightTurn, DownLeftTurn, Empty, VerticalBarrier(DARK_GREEN, false), Empty, Empty)
                row(UpRightTurn, UpRightLeftFork, FixedHorizontalTrack, UpRightLeftFork, HorizontalToggle(DARK_GREEN), EndingTrack)
            },
            buildBoard {
                row(Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty)
                row(Empty, Empty, UpRightTurn, DownLeftUpFork, Empty, Empty)
                row(Empty, Empty, Empty, FixedVerticalTrack, Empty, Empty)
                row(DownRightTurn, DownLeftTurn, Empty, VerticalBarrier(DARK_GREEN, false), Empty, Empty)
                row(UpRightTurn, UpRightLeftFork, FixedHorizontalTrack, UpRightLeftFork, HorizontalToggle(DARK_GREEN), EndingTrack)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty)
                row(Empty, Empty, VerticalTrack, FixedVerticalTrack, Empty, Empty)
                row(DownRightTurn, DownLeftRightFork, UpLeftTurn, VerticalBarrier(DARK_GREEN, false), Empty, Empty)
                row(UpRightTurn, UpRightLeftFork, FixedHorizontalTrack, HorizontalTrack, HorizontalToggle(DARK_GREEN), EndingTrack)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty, Empty)
                row(Empty, DownRightTurn, HorizontalTrack, DownLeftTurn, Empty, Empty)
                row(Empty, VerticalTrack, Empty, FixedVerticalTrack, Empty, Empty)
                row(DownRightTurn, DownLeftUpFork, Empty, VerticalBarrier(DARK_GREEN, false), Empty, Empty)
                row(UpRightTurn, UpRightLeftFork, FixedHorizontalTrack, HorizontalTrack, HorizontalToggle(DARK_GREEN), EndingTrack)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty)
                row(Empty, DownRightTurn, UpLeftTurn, FixedVerticalTrack, Empty, Empty)
                row(DownRightTurn, DownLeftUpFork, Empty, VerticalBarrier(DARK_GREEN, false), Empty, Empty)
                row(UpRightTurn, UpRightLeftFork, FixedHorizontalTrack, HorizontalTrack, HorizontalToggle(DARK_GREEN), EndingTrack)
            }
        )
        val level3_4 = setOf(
            buildBoard {
                row(FixedHorizontalTrack, DownLeftTurn, Empty, Empty, Empty, DownRightTurn, HorizontalBarrier(DARK_GREEN, false), FixedDownLeftTurn)
                row(DownRightTurn, UpLeftTurn, Empty, Empty, Empty, VerticalTrack, FixedDownRightTurn, FixedUpLeftTurn)
                row(DownRightUpFork, HorizontalToggle(DARK_GREEN), DownRightLeftFork, HorizontalTrack, HorizontalToggle(DARK_GREEN), UpLeftTurn, FixedUpRightTurn, FixedDownLeftTurn)
                row(UpRightDownFork, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty, FixedDownRightTurn, FixedUpLeftTurn)
                row(FixedVerticalTrack, Empty, Empty, Empty, Empty, Empty, FixedUpRightTurn, EndingTrack)
            },
            buildBoard {
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, DownLeftTurn, Empty, DownRightTurn, HorizontalBarrier(DARK_GREEN, false), FixedDownLeftTurn)
                row(Empty, Empty, DownRightTurn, UpLeftTurn, Empty, VerticalTrack, FixedDownRightTurn, FixedUpLeftTurn)
                row(DownRightTurn, HorizontalToggle(DARK_GREEN), UpRightLeftFork, HorizontalTrack, HorizontalToggle(DARK_GREEN), UpLeftTurn, FixedUpRightTurn, FixedDownLeftTurn)
                row(VerticalTrack, Empty, Empty, Empty, Empty, Empty, FixedDownRightTurn, FixedUpLeftTurn)
                row(FixedVerticalTrack, Empty, Empty, Empty, Empty, Empty, FixedUpRightTurn, EndingTrack)
            },
            buildBoard {
                row(FixedHorizontalTrack, DownLeftTurn, Empty, Empty, Empty, DownRightTurn, HorizontalBarrier(DARK_GREEN, false), FixedDownLeftTurn)
                row(DownRightTurn, UpLeftTurn, Empty, Empty, Empty, VerticalTrack, FixedDownRightTurn, FixedUpLeftTurn)
                row(UpRightTurn, HorizontalToggle(DARK_GREEN), DownRightLeftFork, HorizontalTrack, HorizontalToggle(DARK_GREEN), UpLeftTurn, FixedUpRightTurn, FixedDownLeftTurn)
                row(DownRightTurn, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty, FixedDownRightTurn, FixedUpLeftTurn)
                row(FixedVerticalTrack, Empty, Empty, Empty, Empty, Empty, FixedUpRightTurn, EndingTrack)
            },
        )
        val level3_5 = setOf(
            buildBoard {
                row(FixedHorizontalTrack, HorizontalBarrier(DARK_GREEN, false), HorizontalTrack, HorizontalTrack, HorizontalBarrier(DARK_GREEN, true), DownLeftTurn, Empty)
                row(DownRightTurn, DownLeftTurn, Empty, Empty, Empty, VerticalTrack, Empty)
                row(UpRightTurn, UpRightLeftFork, HorizontalToggle(DARK_GREEN), FixedHorizontalTrack, HorizontalBarrier(DARK_GREEN, true), UpRightLeftFork, EndingTrack)
            }
        )
        val level3_6 = setOf(
            buildBoard {
                row(DownRightTurn, DownRightLeftFork, FixedHorizontalTrack, HorizontalToggle(DARK_GREEN), DownLeftTurn, Empty, Empty, Empty)
                row(UpRightTurn, UpLeftTurn, Empty, Empty, VerticalBarrier(DARK_GREEN, false), Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, UpRightDownFork, HorizontalToggle(DARK_GREEN), HorizontalBarrier(DARK_GREEN, true), EndingTrack)
                row(Empty, Empty, Empty, Empty, VerticalToggle(DARK_GREEN), Empty, Empty, Empty)
                row(Empty, Empty, FixedHorizontalTrack, HorizontalBarrier(DARK_GREEN, false), UpLeftTurn, Empty, Empty, Empty)
            }
        )
        val level3_7 = setOf(
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty, Empty)
                row(DownRightTurn, HorizontalTrack, HorizontalTrack, HorizontalBarrier(LIGHT_GREEN, false), HorizontalToggle(DARK_GREEN), FixedHorizontalTrack)
                row(DownRightUpFork, FixedHorizontalTrack, EndingTrack, FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack)
                row(UpRightTurn, HorizontalTrack, HorizontalBarrier(DARK_GREEN, false), DownLeftRightToggle(LIGHT_GREEN), DownLeftRightFork, FixedHorizontalTrack)
                row(Empty, Empty, Empty, UpRightTurn, UpLeftTurn, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty, Empty)
                row(DownRightTurn, HorizontalTrack, HorizontalTrack, HorizontalBarrier(LIGHT_GREEN, false), HorizontalToggle(DARK_GREEN), FixedHorizontalTrack)
                row(DownRightUpFork, FixedHorizontalTrack, EndingTrack, FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack)
                row(UpRightDownFork, DownLeftRightFork, HorizontalBarrier(DARK_GREEN, false), DownLeftRightToggle(LIGHT_GREEN), HorizontalTrack, FixedHorizontalTrack)
                row(UpRightTurn, UpLeftTurn, Empty, Empty, Empty, Empty)
            }
        )
        val level3_7A = setOf(
            buildBoard {
                row(Empty, DownRightTurn, HorizontalBarrier(LIGHT_GREEN, false), HorizontalBarrier(DARK_GREEN, true), EndingTrack)
                row(Empty, UpRightDownFork, HorizontalToggle(LIGHT_GREEN), HorizontalTrack, FixedHorizontalTrack)
                row(DownRightTurn, UpRightLeftFork, HorizontalToggle(DARK_GREEN), DownLeftRightFork, DownLeftTurn)
                row(FixedVerticalTrack, Empty, Empty, UpRightTurn, UpLeftTurn)
            }
        )
        val level3_8 = setOf(
            buildBoard {
                row(Empty, FixedVerticalTrack, Empty, Empty, FixedVerticalTrack, Empty)
                row(Empty, UpRightTurn, DownLeftTurn, Empty, FixedVerticalTrack, Empty)
                row(DownRightTurn, DownLeftTurn, VerticalTrack, Empty, VerticalBarrier(DARK_GREEN, false), Empty)
                row(VerticalToggle(PINK), VerticalToggle(LIGHT_GREEN), VerticalToggle(DARK_GREEN), Empty, VerticalBarrier(LIGHT_GREEN, false), Empty)
                row(UpRightTurn, DownLeftUpFork, DownRightUpFork, DownLeftTurn, VerticalBarrier(PINK, false), Empty)
                row(Empty, UpRightTurn, UpLeftTurn, UpRightTurn, FixedUpRightLeftFork, EndingTrack)
            },
            buildBoard {
                row(Empty, FixedVerticalTrack, Empty, Empty, FixedVerticalTrack, Empty)
                row(DownRightTurn, DownLeftUpFork, Empty, Empty, FixedVerticalTrack, Empty)
                row(VerticalTrack, UpRightDownFork, DownLeftTurn, Empty, VerticalBarrier(DARK_GREEN, false), Empty)
                row(VerticalToggle(PINK), VerticalToggle(LIGHT_GREEN), VerticalToggle(DARK_GREEN), Empty, VerticalBarrier(LIGHT_GREEN, false), Empty)
                row(VerticalTrack, UpRightTurn, UpLeftTurn, Empty, VerticalBarrier(PINK, false), Empty)
                row(UpRightTurn, HorizontalTrack, HorizontalTrack, HorizontalTrack, FixedUpRightLeftFork, EndingTrack)
            },
            buildBoard {
                row(Empty, FixedVerticalTrack, Empty, Empty, FixedVerticalTrack, Empty)
                row(Empty, UpRightTurn, DownLeftTurn, Empty, FixedVerticalTrack, Empty)
                row(DownRightTurn, DownLeftTurn, DownRightUpFork, DownLeftTurn, VerticalBarrier(DARK_GREEN, false), Empty)
                row(VerticalToggle(PINK), VerticalToggle(LIGHT_GREEN), VerticalToggle(DARK_GREEN), VerticalTrack, VerticalBarrier(LIGHT_GREEN, false), Empty)
                row(UpRightTurn, UpRightLeftFork, UpLeftTurn, VerticalTrack, VerticalBarrier(PINK, false), Empty)
                row(Empty, Empty, Empty, UpRightTurn, FixedUpRightLeftFork, EndingTrack)
            },
            buildBoard {
                row(Empty, FixedVerticalTrack, Empty, Empty, FixedVerticalTrack, Empty)
                row(Empty, UpRightTurn, DownLeftTurn, Empty, FixedVerticalTrack, Empty)
                row(DownRightTurn, DownLeftTurn, VerticalTrack, Empty, VerticalBarrier(DARK_GREEN, false), Empty)
                row(VerticalToggle(PINK), VerticalToggle(LIGHT_GREEN), VerticalToggle(DARK_GREEN), Empty, VerticalBarrier(LIGHT_GREEN, false), Empty)
                row(VerticalTrack, UpRightTurn, UpLeftTurn, Empty, VerticalBarrier(PINK, false), Empty)
                row(UpRightTurn, HorizontalTrack, HorizontalTrack, HorizontalTrack, FixedUpRightLeftFork, EndingTrack)
            }
        )
        val level3_8A = setOf(
            buildBoard {
                row(DownRightTurn, FixedHorizontalTrack, DownRightTurn, HorizontalBarrier(DARK_GREEN, false), HorizontalBarrier(LIGHT_GREEN, true), HorizontalBarrier(PINK, false), EndingTrack)
                row(VerticalTrack, Empty, VerticalTrack, Empty, DownRightTurn, HorizontalTrack, DownLeftTurn)
                row(UpRightTurn, HorizontalToggle(PINK), UpRightLeftFork, HorizontalToggle(LIGHT_GREEN), UpLeftRightFork, HorizontalToggle(DARK_GREEN), UpLeftTurn)
            }
        )
        val level3_8B = setOf(
            buildBoard {
                row(Empty, Empty, HorizontalToggle(DARK_GREEN), DownRightTurn, HorizontalToggle(Color.PURPLE), DownLeftTurn, HorizontalToggle(DARK_GREEN), Empty, HorizontalToggle(Color.PURPLE), Empty, Empty)
                row(FixedHorizontalTrack, DownLeftTurn, Obstacle, VerticalToggle(DARK_GREEN), Obstacle, VerticalToggle(LIGHT_GREEN), Obstacle, VerticalToggle(PINK), Obstacle, DownRightTurn, LeftTunnel(BROWN))
                row(Empty, UpRightTurn, HorizontalToggle(LIGHT_GREEN), UpLeftTurn, HorizontalToggle(PINK), UpRightTurn, HorizontalToggle(LIGHT_GREEN), HorizontalTrack, HorizontalToggle(PINK), UpLeftTurn, Empty)
                row(Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle)
                row(RightTunnel(BROWN), FixedHorizontalTrack, HorizontalBarrier(LIGHT_GREEN, false), HorizontalBarrier(DARK_GREEN, false), HorizontalBarrier(Color.PURPLE, false), HorizontalBarrier(LIGHT_GREEN, false), HorizontalBarrier(DARK_GREEN, false), HorizontalBarrier(Color.PURPLE, false), HorizontalBarrier(PINK, false), FixedHorizontalTrack, EndingTrack)
            },
            buildBoard {
                row(Empty, DownRightTurn, HorizontalToggle(DARK_GREEN), DownLeftTurn, HorizontalToggle(Color.PURPLE), DownRightTurn, HorizontalToggle(DARK_GREEN), HorizontalTrack, HorizontalToggle(Color.PURPLE), DownLeftTurn, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Obstacle, VerticalToggle(DARK_GREEN), Obstacle, VerticalToggle(LIGHT_GREEN), Obstacle, VerticalToggle(PINK), Obstacle, UpRightTurn, LeftTunnel(BROWN))
                row(Empty, Empty, HorizontalToggle(LIGHT_GREEN), UpRightTurn, HorizontalToggle(PINK), UpLeftTurn, HorizontalToggle(LIGHT_GREEN), Empty, HorizontalToggle(PINK), Empty, Empty)
                row(Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle)
                row(RightTunnel(BROWN), FixedHorizontalTrack, HorizontalBarrier(LIGHT_GREEN, false), HorizontalBarrier(DARK_GREEN, false), HorizontalBarrier(Color.PURPLE, false), HorizontalBarrier(LIGHT_GREEN, false), HorizontalBarrier(DARK_GREEN, false), HorizontalBarrier(Color.PURPLE, false), HorizontalBarrier(PINK, false), FixedHorizontalTrack, EndingTrack)
            }
        )
        val level3_9 = setOf(
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty, Empty)
                row(Empty, Empty, Empty, VerticalBarrier(PINK, false), UpRightTurn, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, DownLeftTurn, VerticalToggle(LIGHT_GREEN), Empty, VerticalToggle(DARK_GREEN), Empty, Empty)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, DownRightTurn, UpRightLeftFork, HorizontalBarrier(DARK_GREEN, false), EndingTrack)
                row(FixedHorizontalTrack, HorizontalBarrier(LIGHT_GREEN, false), HorizontalTrack, DownLeftTurn, VerticalBarrier(DARK_GREEN, false), Empty, Empty, Empty)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(PINK), Empty, Empty, Empty)
                row(Empty, Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, HorizontalTrack, DownLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, VerticalBarrier(PINK, false), Empty, VerticalTrack, Empty, Empty)
                row(FixedHorizontalTrack, DownLeftTurn, Empty, VerticalToggle(LIGHT_GREEN), Empty, VerticalToggle(DARK_GREEN), Empty, Empty)
                row(Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, DownRightTurn, UpRightLeftFork, HorizontalBarrier(DARK_GREEN, false), EndingTrack)
                row(FixedHorizontalTrack, HorizontalBarrier(LIGHT_GREEN, false), HorizontalTrack, DownLeftTurn, VerticalBarrier(DARK_GREEN, false), Empty, Empty, Empty)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(PINK), Empty, Empty, Empty)
                row(Empty, Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, HorizontalTrack, DownLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, VerticalBarrier(PINK, false), Empty, VerticalTrack, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, DownLeftTurn, VerticalToggle(LIGHT_GREEN), Empty, VerticalToggle(DARK_GREEN), Empty, Empty)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, DownRightTurn, UpRightLeftFork, HorizontalBarrier(DARK_GREEN, false), EndingTrack)
                row(FixedHorizontalTrack, HorizontalBarrier(LIGHT_GREEN, false), DownLeftTurn, Empty, VerticalBarrier(DARK_GREEN, false), Empty, Empty, Empty)
                row(Empty, Empty, UpRightTurn, DownLeftTurn, VerticalToggle(PINK), Empty, Empty, Empty)
                row(Empty, Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty, Empty)
                row(Empty, Empty, Empty, VerticalBarrier(PINK, false), UpRightTurn, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, DownLeftTurn, Empty, VerticalToggle(LIGHT_GREEN), Empty, VerticalToggle(DARK_GREEN), Empty, Empty)
                row(Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, DownRightTurn, UpRightLeftFork, HorizontalBarrier(DARK_GREEN, false), EndingTrack)
                row(FixedHorizontalTrack, HorizontalBarrier(LIGHT_GREEN, false), DownLeftTurn, Empty, VerticalBarrier(DARK_GREEN, false), Empty, Empty, Empty)
                row(Empty, Empty, VerticalTrack, Empty, VerticalToggle(PINK), Empty, Empty, Empty)
                row(Empty, Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty, Empty)
                row(Empty, Empty, Empty, VerticalBarrier(PINK, false), UpRightTurn, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, DownLeftTurn, Empty, VerticalToggle(LIGHT_GREEN), Empty, VerticalToggle(DARK_GREEN), Empty, Empty)
                row(Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, DownRightTurn, UpRightLeftFork, HorizontalBarrier(DARK_GREEN, false), EndingTrack)
                row(FixedHorizontalTrack, HorizontalBarrier(LIGHT_GREEN, false), HorizontalTrack, DownLeftTurn, VerticalBarrier(DARK_GREEN, false), Empty, Empty, Empty)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(PINK), Empty, Empty, Empty)
                row(Empty, Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty, Empty)
                row(Empty, Empty, Empty, VerticalBarrier(PINK, false), UpRightTurn, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, DownLeftTurn, VerticalToggle(LIGHT_GREEN), Empty, VerticalToggle(DARK_GREEN), Empty, Empty)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, DownRightTurn, UpRightLeftFork, HorizontalBarrier(DARK_GREEN, false), EndingTrack)
                row(FixedHorizontalTrack, HorizontalBarrier(LIGHT_GREEN, false), DownLeftTurn, Empty, VerticalBarrier(DARK_GREEN, false), Empty, Empty, Empty)
                row(Empty, Empty, UpRightTurn, DownLeftTurn, VerticalToggle(PINK), Empty, Empty, Empty)
                row(Empty, Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty, Empty)
                row(Empty, Empty, Empty, VerticalBarrier(PINK, false), UpRightTurn, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, DownLeftTurn, VerticalToggle(LIGHT_GREEN), Empty, VerticalToggle(DARK_GREEN), Empty, Empty)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, DownRightTurn, UpRightLeftFork, HorizontalBarrier(DARK_GREEN, false), EndingTrack)
                row(FixedHorizontalTrack, HorizontalBarrier(LIGHT_GREEN, false), DownLeftTurn, Empty, VerticalBarrier(DARK_GREEN, false), Empty, Empty, Empty)
                row(Empty, Empty, VerticalTrack, Empty, VerticalToggle(PINK), Empty, Empty, Empty)
                row(Empty, Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty, Empty)
                row(Empty, Empty, Empty, VerticalBarrier(PINK, false), UpRightTurn, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, DownLeftTurn, Empty, VerticalToggle(LIGHT_GREEN), Empty, VerticalToggle(DARK_GREEN), Empty, Empty)
                row(Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, DownRightTurn, UpRightLeftFork, HorizontalBarrier(DARK_GREEN, false), EndingTrack)
                row(FixedHorizontalTrack, HorizontalBarrier(LIGHT_GREEN, false), DownLeftTurn, Empty, VerticalBarrier(DARK_GREEN, false), Empty, Empty, Empty)
                row(Empty, Empty, UpRightTurn, DownLeftTurn, VerticalToggle(PINK), Empty, Empty, Empty)
                row(Empty, Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, HorizontalTrack, DownLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, VerticalBarrier(PINK, false), Empty, VerticalTrack, Empty, Empty)
                row(FixedHorizontalTrack, DownLeftTurn, Empty, VerticalToggle(LIGHT_GREEN), Empty, VerticalToggle(DARK_GREEN), Empty, Empty)
                row(Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, DownRightTurn, UpRightLeftFork, HorizontalBarrier(DARK_GREEN, false), EndingTrack)
                row(FixedHorizontalTrack, HorizontalBarrier(LIGHT_GREEN, false), DownLeftTurn, Empty, VerticalBarrier(DARK_GREEN, false), Empty, Empty, Empty)
                row(Empty, Empty, VerticalTrack, Empty, VerticalToggle(PINK), Empty, Empty, Empty)
                row(Empty, Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, HorizontalTrack, DownLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, VerticalBarrier(PINK, false), Empty, VerticalTrack, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, DownLeftTurn, VerticalToggle(LIGHT_GREEN), Empty, VerticalToggle(DARK_GREEN), Empty, Empty)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, DownRightTurn, UpRightLeftFork, HorizontalBarrier(DARK_GREEN, false), EndingTrack)
                row(FixedHorizontalTrack, HorizontalBarrier(LIGHT_GREEN, false), DownLeftTurn, Empty, VerticalBarrier(DARK_GREEN, false), Empty, Empty, Empty)
                row(Empty, Empty, VerticalTrack, Empty, VerticalToggle(PINK), Empty, Empty, Empty)
                row(Empty, Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, HorizontalTrack, DownLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, VerticalBarrier(PINK, false), Empty, VerticalTrack, Empty, Empty)
                row(FixedHorizontalTrack, DownLeftTurn, Empty, VerticalToggle(LIGHT_GREEN), Empty, VerticalToggle(DARK_GREEN), Empty, Empty)
                row(Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, DownRightTurn, UpRightLeftFork, HorizontalBarrier(DARK_GREEN, false), EndingTrack)
                row(FixedHorizontalTrack, HorizontalBarrier(LIGHT_GREEN, false), DownLeftTurn, Empty, VerticalBarrier(DARK_GREEN, false), Empty, Empty, Empty)
                row(Empty, Empty, UpRightTurn, DownLeftTurn, VerticalToggle(PINK), Empty, Empty, Empty)
                row(Empty, Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, HorizontalTrack, DownLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, VerticalBarrier(PINK, false), Empty, VerticalTrack, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, DownLeftTurn, VerticalToggle(LIGHT_GREEN), Empty, VerticalToggle(DARK_GREEN), Empty, Empty)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, DownRightTurn, UpRightLeftFork, HorizontalBarrier(DARK_GREEN, false), EndingTrack)
                row(FixedHorizontalTrack, HorizontalBarrier(LIGHT_GREEN, false), HorizontalTrack, DownLeftTurn, VerticalBarrier(DARK_GREEN, false), Empty, Empty, Empty)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(PINK), Empty, Empty, Empty)
                row(Empty, Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty)
            }
        )
        val level3_10 = setOf(
            buildBoard {
                row(DownTunnel(BROWN), Empty, Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty)
                row(UpRightDownFork, DownLeftTurn, Empty, Empty, VerticalTrack, Empty, Empty, Empty)
                row(VerticalToggle(DARK_GREEN), VerticalTrack, Empty, Empty, VerticalTrack, Empty, Empty, Empty)
                row(UpRightTurn, UpLeftTurn, Empty, Empty, DownRightUpFork, HorizontalTrack, HorizontalBarrier(DARK_GREEN, false), EndingTrack)
                row(Empty, Empty, Empty, RightTunnel(BROWN), UpLeftTurn, Empty, Empty, Empty)
            }
        )
        val level3_10A = setOf(
            buildBoard {
                row(Empty, DownTunnel(BROWN), Empty, RightTunnel(GRAY), DownLeftRightFork, HorizontalToggle(DARK_GREEN), DownLeftTurn)
                row(DownRightTurn, UpLeftTurn, Empty, Empty, UpRightTurn, HorizontalTrack, UpLeftTurn)
                row(UpRightTurn, FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, HorizontalBarrier(LIGHT_GREEN, true), HorizontalBarrier(DARK_GREEN, false), EndingTrack)
                row(Empty, Empty, Empty, Empty, Empty, Empty, Empty)
                row(Empty, RightTunnel(GRAY), HorizontalToggle(LIGHT_GREEN), LeftTunnel(BROWN), Empty, Empty, Empty)
            }
        )
        val level3_10B = setOf(
            buildBoard {
                row(FixedVerticalTrack, Empty, Empty, DownTunnel(BROWN), Empty, Empty, Empty)
                row(FixedUpRightTurn, HorizontalBarrier(DARK_GREEN, false), HorizontalTrack, UpLeftTurn, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, DownRightTurn, FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, EndingTrack)
                row(Empty, DownRightTurn, UpLeftDownFork, Empty, Empty, Empty, Empty)
                row(Empty, VerticalTrack, UpRightDownFork, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, UpRightToggle(DARK_GREEN), UpLeftTurn, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(FixedVerticalTrack, Empty, Empty, DownTunnel(BROWN), Empty, Empty, Empty)
                row(FixedUpRightTurn, HorizontalBarrier(DARK_GREEN, false), HorizontalTrack, UpLeftTurn, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, Empty, Empty, Empty)
                row(Empty, DownRightTurn, HorizontalTrack, FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, EndingTrack)
                row(Empty, VerticalTrack, Empty, Empty, Empty, Empty, Empty)
                row(Empty, UpRightDownFork, DownLeftRightFork, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, UpRightToggle(DARK_GREEN), UpLeftTurn, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(FixedVerticalTrack, Empty, Empty, DownTunnel(BROWN), Empty, Empty, Empty)
                row(FixedUpRightTurn, HorizontalBarrier(DARK_GREEN, false), HorizontalTrack, UpLeftTurn, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, DownRightTurn, FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, EndingTrack)
                row(Empty, DownRightTurn, UpLeftTurn, Empty, Empty, Empty, Empty)
                row(Empty, UpRightDownFork, DownLeftRightFork, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, UpRightToggle(DARK_GREEN), UpLeftTurn, Empty, Empty, Empty, Empty)
            }
        )
        val level3_10C = setOf(
            buildBoard {
                row(RightTunnel(GREEN), DownLeftRightFork, HorizontalToggle(DARK_GREEN), FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, HorizontalToggle(PINK), HorizontalTrack, LeftTunnel(GRAY))
                row(Empty, UpRightTurn, DownLeftTurn, Empty, DownTunnel(GREEN), Empty, Empty, Empty, Empty)
                row(Empty, Empty, DownRightUpFork, DownRightLeftFork, UpLeftTurn, Empty, Empty, Empty, Empty)
                row(RightTunnel(BROWN), FixedHorizontalTrack, UpLeftTurn, UpRightTurn, DownRightLeftFork, HorizontalBarrier(DARK_GREEN, true), HorizontalBarrier(LIGHT_GREEN, false), HorizontalBarrier(PINK, true), EndingTrack)
                row(Empty, Empty, Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, Empty, Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, HorizontalToggle(DARK_GREEN), FixedHorizontalTrack, HorizontalToggle(LIGHT_GREEN), FixedHorizontalTrack, HorizontalToggle(PINK), HorizontalTrack, LeftTunnel(BROWN))
            },
            buildBoard {
                row(RightTunnel(GREEN), HorizontalTrack, HorizontalToggle(DARK_GREEN), FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, HorizontalToggle(PINK), HorizontalTrack, LeftTunnel(GRAY))
                row(Empty, Empty, Empty, Empty, DownTunnel(GREEN), Empty, Empty, Empty, Empty)
                row(Empty, Empty, Empty, DownRightTurn, UpLeftTurn, Empty, Empty, Empty, Empty)
                row(RightTunnel(BROWN), FixedHorizontalTrack, HorizontalTrack, UpLeftTurn, DownRightTurn, HorizontalBarrier(DARK_GREEN, true), HorizontalBarrier(LIGHT_GREEN, false), HorizontalBarrier(PINK, true), EndingTrack)
                row(Empty, Empty, Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, UpRightTurn, HorizontalTrack, HorizontalTrack, DownLeftTurn, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, HorizontalToggle(DARK_GREEN), FixedHorizontalTrack, HorizontalToggle(LIGHT_GREEN), FixedHorizontalTrack, HorizontalToggle(PINK), UpLeftTurn, LeftTunnel(BROWN))
            },
            buildBoard {
                row(RightTunnel(GREEN), DownRightTurn, HorizontalToggle(DARK_GREEN), FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, HorizontalToggle(PINK), HorizontalTrack, LeftTunnel(GRAY))
                row(Empty, VerticalTrack, Empty, Empty, DownTunnel(GREEN), Empty, Empty, Empty, Empty)
                row(Empty, UpRightTurn, DownLeftTurn, Empty, Empty, Empty, Empty, Empty, Empty)
                row(RightTunnel(BROWN), FixedHorizontalTrack, UpLeftTurn, Empty, DownRightTurn, HorizontalBarrier(DARK_GREEN, true), HorizontalBarrier(LIGHT_GREEN, false), HorizontalBarrier(PINK, true), EndingTrack)
                row(Empty, Empty, Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, UpRightTurn, HorizontalTrack, HorizontalTrack, DownLeftTurn, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, HorizontalToggle(DARK_GREEN), FixedHorizontalTrack, HorizontalToggle(LIGHT_GREEN), FixedHorizontalTrack, HorizontalToggle(PINK), UpLeftTurn, LeftTunnel(BROWN))
            },
            buildBoard {
                row(RightTunnel(GREEN), HorizontalTrack, HorizontalToggle(DARK_GREEN), FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, HorizontalToggle(PINK), HorizontalTrack, LeftTunnel(GRAY))
                row(Empty, Empty, Empty, Empty, DownTunnel(GREEN), Empty, Empty, Empty, Empty)
                row(Empty, Empty, Empty, DownRightTurn, UpLeftTurn, Empty, Empty, Empty, Empty)
                row(RightTunnel(BROWN), FixedHorizontalTrack, DownLeftTurn, UpRightTurn, DownRightLeftFork, HorizontalBarrier(DARK_GREEN, true), HorizontalBarrier(LIGHT_GREEN, false), HorizontalBarrier(PINK, true), EndingTrack)
                row(Empty, DownRightTurn, UpLeftDownFork, Empty, FixedVerticalTrack, Empty, Empty, Empty, Empty)
                row(Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, HorizontalToggle(DARK_GREEN), FixedHorizontalTrack, HorizontalToggle(LIGHT_GREEN), FixedHorizontalTrack, HorizontalToggle(PINK), HorizontalTrack, LeftTunnel(BROWN))
            },
            buildBoard {
                row(RightTunnel(GREEN), HorizontalTrack, HorizontalToggle(DARK_GREEN), FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, HorizontalToggle(PINK), HorizontalTrack, LeftTunnel(GRAY))
                row(Empty, Empty, Empty, Empty, DownTunnel(GREEN), Empty, Empty, Empty, Empty)
                row(Empty, Empty, Empty, DownRightTurn, UpLeftTurn, Empty, Empty, Empty, Empty)
                row(RightTunnel(BROWN), FixedHorizontalTrack, DownLeftTurn, UpRightTurn, DownRightLeftFork, HorizontalBarrier(DARK_GREEN, true), HorizontalBarrier(LIGHT_GREEN, false), HorizontalBarrier(PINK, true), EndingTrack)
                row(Empty, Empty, UpRightDownFork, DownLeftTurn, FixedVerticalTrack, Empty, Empty, Empty, Empty)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, HorizontalToggle(DARK_GREEN), FixedHorizontalTrack, HorizontalToggle(LIGHT_GREEN), FixedHorizontalTrack, HorizontalToggle(PINK), HorizontalTrack, LeftTunnel(BROWN))
            },
            buildBoard {
                row(RightTunnel(GREEN), DownRightTurn, HorizontalToggle(DARK_GREEN), FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, HorizontalToggle(PINK), HorizontalTrack, LeftTunnel(GRAY))
                row(Empty, UpRightTurn, DownLeftTurn, Empty, DownTunnel(GREEN), Empty, Empty, Empty, Empty)
                row(Empty, Empty, VerticalTrack, Empty, Empty, Empty, Empty, Empty, Empty)
                row(RightTunnel(BROWN), FixedHorizontalTrack, UpLeftTurn, Empty, DownRightTurn, HorizontalBarrier(DARK_GREEN, true), HorizontalBarrier(LIGHT_GREEN, false), HorizontalBarrier(PINK, true), EndingTrack)
                row(Empty, Empty, Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, UpRightTurn, HorizontalTrack, HorizontalTrack, DownLeftTurn, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, HorizontalToggle(DARK_GREEN), FixedHorizontalTrack, HorizontalToggle(LIGHT_GREEN), FixedHorizontalTrack, HorizontalToggle(PINK), UpLeftTurn, LeftTunnel(BROWN))
            },
            buildBoard {
                row(RightTunnel(GREEN), HorizontalTrack, HorizontalToggle(DARK_GREEN), FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, HorizontalToggle(PINK), HorizontalTrack, LeftTunnel(GRAY))
                row(Empty, Empty, Empty, Empty, DownTunnel(GREEN), Empty, Empty, Empty, Empty)
                row(Empty, Empty, DownRightTurn, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty, Empty)
                row(RightTunnel(BROWN), FixedHorizontalTrack, UpLeftTurn, Empty, DownRightTurn, HorizontalBarrier(DARK_GREEN, true), HorizontalBarrier(LIGHT_GREEN, false), HorizontalBarrier(PINK, true), EndingTrack)
                row(Empty, Empty, Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, UpRightTurn, HorizontalTrack, HorizontalTrack, DownLeftTurn, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, HorizontalToggle(DARK_GREEN), FixedHorizontalTrack, HorizontalToggle(LIGHT_GREEN), FixedHorizontalTrack, HorizontalToggle(PINK), UpLeftTurn, LeftTunnel(BROWN))
            },
            buildBoard {
                row(RightTunnel(GREEN), HorizontalTrack, HorizontalToggle(DARK_GREEN), FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, HorizontalToggle(PINK), HorizontalTrack, LeftTunnel(GRAY))
                row(Empty, DownRightTurn, DownLeftTurn, Empty, DownTunnel(GREEN), Empty, Empty, Empty, Empty)
                row(Empty, UpRightTurn, DownLeftUpFork, DownRightTurn, UpLeftTurn, Empty, Empty, Empty, Empty)
                row(RightTunnel(BROWN), FixedHorizontalTrack, UpLeftTurn, UpRightTurn, DownRightLeftFork, HorizontalBarrier(DARK_GREEN, true), HorizontalBarrier(LIGHT_GREEN, false), HorizontalBarrier(PINK, true), EndingTrack)
                row(Empty, Empty, Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, Empty, Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, HorizontalToggle(DARK_GREEN), FixedHorizontalTrack, HorizontalToggle(LIGHT_GREEN), FixedHorizontalTrack, HorizontalToggle(PINK), HorizontalTrack, LeftTunnel(BROWN))
            }
        )
        val level3_11 = setOf(
            buildBoard {
                row(Empty, Empty, DownTunnel(BROWN), Empty, DownTunnel(GRAY), Empty, Empty)
                row(Empty, Empty, UpRightDownFork, DownLeftTurn, VerticalToggle(DARK_GREEN), Empty, Empty)
                row(FixedHorizontalTrack, DownLeftTurn, UpRightTurn, UpLeftTurn, FixedDownRightUpFork, FixedHorizontalTrack, EndingTrack)
                row(Empty, UpRightTurn, DownLeftTurn, Empty, VerticalBarrier(DARK_GREEN, false), Empty, Empty)
                row(Empty, Empty, UpTunnel(GRAY), Empty, UpTunnel(BROWN), Empty, Empty)
            },
        )
        val level3_11A = setOf(
            buildBoard {
                row(Empty, Empty, Empty, Empty, DownTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, Empty, Empty, DownRightTurn, DownLeftUpFork, Empty, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalToggle(LIGHT_GREEN), DownLeftUpFork, UpRightTurn, HorizontalBarrier(LIGHT_GREEN, false), FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, Empty, UpRightTurn, DownLeftTurn, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, UpTunnel(BROWN), Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, DownTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, Empty, Empty, DownRightTurn, UpLeftTurn, Empty, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalToggle(LIGHT_GREEN), UpLeftDownFork, DownRightTurn, HorizontalBarrier(LIGHT_GREEN, false), FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, Empty, UpRightTurn, UpLeftDownFork, Empty, Empty, Empty)
                row(Empty, Empty, Empty, Empty, UpTunnel(BROWN), Empty, Empty, Empty)
            }
        )
        val level3_11B = setOf(
            buildBoard {
                row(DownRightTurn, HorizontalTrack, FixedHorizontalTrack, HorizontalBarrier(DARK_GREEN, true), FixedHorizontalTrack, HorizontalBarrier(DARK_GREEN, false), FixedHorizontalTrack)
                row(UpRightTurn, DownRightLeftFork, HorizontalToggle(DARK_GREEN), DownLeftRightFork, DownLeftTurn, Empty, Empty)
                row(RightTunnel(BROWN), UpLeftTurn, Empty, UpRightTurn, UpLeftTurn, Empty, Empty)
                row(Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle)
                row(RightTunnel(BROWN), HorizontalBarrier(DARK_GREEN, false), FixedHorizontalTrack, HorizontalBarrier(DARK_GREEN, true), DownLeftTurn, DownRightTurn, EndingTrack)
                row(Empty, DownRightTurn, DownLeftTurn, Empty, DownRightUpFork, UpLeftTurn, Empty)
                row(Empty, UpRightTurn, UpRightLeftFork, HorizontalToggle(DARK_GREEN), UpLeftTurn, Empty, Empty)
            }
        )
        val solutions = mapOf(
            "3-1" to level3_1,
            "3-2" to level3_2,
            "3-3" to level3_3,
            "3-3A" to level3_3A,
            "3-4" to level3_4,
            "3-5" to level3_5,
            "3-6" to level3_6,
            "3-7" to level3_7,
            "3-7A" to level3_7A,
            "3-8" to level3_8,
            "3-8A" to level3_8A,
            "3-8B" to level3_8B,
            "3-9" to level3_9,
            "3-10" to level3_10,
            "3-10A" to level3_10A,
            "3-10B" to level3_10B,
            "3-10C" to level3_10C,
            "3-11" to level3_11,
            "3-11A" to level3_11A,
            "3-11B" to level3_11B,
        )
    }

    object World4 {
        val level4_1 = setOf(
            buildBoard {
                row(DownRightTurn, HorizontalToggle(Color.PURPLE), HorizontalTrack, HorizontalTrack, FixedHorizontalTrack)
                row(VerticalTrack, Empty, Empty, Empty, Empty)
                row(DownRightUpToggleableFork(Color.PURPLE), FixedHorizontalTrack, EndingTrack, FixedHorizontalTrack, FixedHorizontalTrack)
                row(VerticalTrack, Empty, Empty, Empty, Empty)
                row(FixedVerticalTrack, Empty, Empty, Empty, Empty)
            }
        )
        val level4_2 = setOf(
            buildBoard {
                row(FixedVerticalTrack, Empty, FixedVerticalTrack, Empty, Empty)
                row(UpRightTurn, HorizontalTrack, DownLeftUpFork, Empty, Empty)
                row(Obstacle, Obstacle, VerticalToggle(Color.PURPLE), Empty, Empty)
                row(DownRightTurn, DownLeftTurn, FixedVerticalTrack, Empty, Empty)
                row(UpRightTurn, UpRightLeftFork, UpRightLeftToggleableFork(Color.PURPLE), HorizontalTrack, EndingTrack)
            }
        )
        val level4_3 = setOf(
            buildBoard {
                row(Empty, DownRightTurn, HorizontalTrack, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, DownLeftUpToggleableFork(Color.PURPLE), Obstacle, UpRightDownToggleableFork(Color.PURPLE), EndingTrack)
                row(DownRightTurn, UpLeftDownFork, DownRightTurn, UpLeftDownFork, Empty)
                row(UpRightTurn, UpLeftToggle(Color.PURPLE), UpRightTurn, FixedUpLeftTurn, Empty)
            }
        )
        val level4_3A = setOf(
            buildBoard {
                row(Empty, DownRightTurn, HorizontalToggle(Color.PURPLE), HorizontalTrack, DownRightLeftFork, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, UpLeftDownToggleableFork(Color.PURPLE), FixedHorizontalTrack, DownLeftTurn, VerticalToggle(Color.PURPLE), UpRightDownToggleableFork(Color.PURPLE), EndingTrack)
                row(Empty, UpRightTurn, HorizontalToggle(Color.PURPLE), UpLeftTurn, UpRightTurn, UpLeftTurn, Empty)
            }
        )
        val level4_3B = setOf(
            buildBoard {
                row(FixedVerticalTrack, Empty, Empty, Empty, Empty, Empty)
                row(FixedVerticalTrack, DownRightTurn, DownLeftTurn, DownRightTurn, DownLeftTurn, Empty)
                row(DownRightUpFork, UpLeftDownFork, VerticalToggle(Color.PURPLE), VerticalTrack, DownRightUpFork, EndingTrack)
                row(UpRightTurn, UpLeftRightFork, UpLeftRightToggleableFork(Color.PURPLE), UpLeftRightToggleableFork(Color.PURPLE), UpLeftTurn, Empty)
                row(Empty, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(FixedVerticalTrack, DownRightTurn, DownLeftTurn, Empty, Empty, Empty)
                row(FixedVerticalTrack, VerticalTrack, VerticalTrack, DownRightTurn, DownLeftTurn, Empty)
                row(UpRightTurn, UpLeftDownFork, VerticalToggle(Color.PURPLE), VerticalTrack, DownRightUpFork, EndingTrack)
                row(Empty, UpRightTurn, UpLeftRightToggleableFork(Color.PURPLE), UpLeftRightToggleableFork(Color.PURPLE), UpLeftTurn, Empty)
                row(Empty, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(FixedVerticalTrack, Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(FixedVerticalTrack, DownRightTurn, DownLeftTurn, DownRightUpFork, UpLeftTurn, Empty)
                row(UpRightTurn, UpLeftDownFork, VerticalToggle(Color.PURPLE), VerticalTrack, DownRightTurn, EndingTrack)
                row(Empty, UpRightTurn, UpLeftRightToggleableFork(Color.PURPLE), UpLeftRightToggleableFork(Color.PURPLE), UpLeftTurn, Empty)
                row(Empty, Empty, Empty, Empty, Empty, Empty)
            }
        )
        val level4_4 = setOf(
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty)
                row(DownRightTurn, HorizontalTrack, HorizontalTrack, DownLeftTurn, Empty)
                row(FixedVerticalTrack, DownRightToggle(Color.PURPLE), DownLeftToggle(Color.PURPLE), DownRightUpToggleableFork(Color.PURPLE), EndingTrack)
                row(Empty, UpRightTurn, UpRightLeftFork, UpLeftTurn, Empty)
                row(Empty, Empty, Empty, Empty, Empty)
            }
        )
        val level4_4A = setOf(
            buildBoard {
                row(Empty, Empty, DownRightTurn, HorizontalTrack, FixedHorizontalTrack)
                row(DownRightTurn, DownLeftTurn, FixedDownRightUpFork, FixedDownLeftTurn, Empty)
                row(UpRightTurn, DownLeftUpToggle(Color.PURPLE), VerticalToggle(Color.PURPLE), DownRightUpToggleableFork(Color.PURPLE), EndingTrack)
                row(Empty, UpRightDownFork, FixedUpRightLeftFork, FixedUpLeftTurn, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, Empty)
            }
        )
        val level4_5 = setOf(
            buildBoard {
                row(Empty, Empty, DownRightTurn, DownRightLeftFork, DownLeftTurn, Empty, Empty)
                row(Empty, Empty, UpRightTurn, UpLeftDownFork, VerticalToggle(Color.PURPLE), Empty, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, FixedHorizontalTrack, UpLeftRightFork, UpLeftRightToggleableFork(ORANGE), DownLeftRightToggleableFork(Color.PURPLE), EndingTrack)
                row(Empty, VerticalTrack, FixedDownRightTurn, HorizontalTrack, HorizontalTrack, UpLeftToggle(ORANGE), Empty)
                row(Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(Color.PURPLE), Empty, Empty)
                row(FixedHorizontalTrack, DownLeftTurn, FixedHorizontalTrack, UpRightLeftFork, UpLeftRightToggleableFork(ORANGE), DownLeftRightToggleableFork(Color.PURPLE), EndingTrack)
                row(DownRightTurn, UpLeftTurn, FixedDownRightTurn, HorizontalTrack, HorizontalTrack, UpLeftToggle(ORANGE), Empty)
                row(UpRightTurn, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(Color.PURPLE), Empty, Empty)
                row(FixedHorizontalTrack, DownLeftTurn, FixedHorizontalTrack, UpRightLeftFork, UpLeftRightToggleableFork(ORANGE), DownLeftRightToggleableFork(Color.PURPLE), EndingTrack)
                row(Empty, VerticalTrack, FixedDownRightTurn, DownLeftTurn, DownRightTurn, UpLeftToggle(ORANGE), Empty)
                row(Empty, UpRightTurn, UpLeftTurn, UpRightTurn, UpLeftTurn, Empty, Empty)
            }
        )
        val level4_5A = setOf(
            buildBoard {
                row(Empty, Empty, DownRightTurn, HorizontalTrack, DownLeftTurn, Empty)
                row(Empty, Empty, VerticalTrack, DownRightToggle(ORANGE), UpLeftTurn, Empty)
                row(DownRightTurn, FixedHorizontalTrack, UpRightLeftFork, UpLeftRightToggleableFork(ORANGE), DownLeftRightToggleableFork(Color.PURPLE), EndingTrack)
                row(UpRightDownFork, HorizontalTrack, DownLeftTurn, Empty, UpRightToggle(Color.PURPLE), DownLeftTurn)
                row(UpRightTurn, FixedHorizontalTrack, UpLeftRightFork, HorizontalTrack, HorizontalTrack, UpLeftTurn)
            },
            buildBoard {
                row(Empty, Empty, DownRightTurn, HorizontalTrack, DownLeftTurn, Empty)
                row(DownRightTurn, HorizontalTrack, UpLeftTurn, DownRightToggle(ORANGE), UpLeftTurn, Empty)
                row(UpRightTurn, FixedHorizontalTrack, DownRightLeftFork, UpLeftRightToggleableFork(ORANGE), DownLeftRightToggleableFork(Color.PURPLE), EndingTrack)
                row(Empty, Empty, UpRightDownFork, DownLeftTurn, UpRightToggle(Color.PURPLE), DownLeftTurn)
                row(Empty, FixedHorizontalTrack, UpRightLeftFork, UpLeftRightFork, HorizontalTrack, UpLeftTurn)
            },
            buildBoard {
                row(DownRightTurn, HorizontalTrack, HorizontalTrack, HorizontalTrack, DownLeftTurn, Empty)
                row(VerticalTrack, Empty, Empty, DownRightToggle(ORANGE), UpLeftTurn, Empty)
                row(UpRightTurn, FixedHorizontalTrack, DownRightLeftFork, UpLeftRightToggleableFork(ORANGE), DownLeftRightToggleableFork(Color.PURPLE), EndingTrack)
                row(Empty, Empty, UpRightDownFork, DownLeftTurn, UpRightToggle(Color.PURPLE), DownLeftTurn)
                row(Empty, FixedHorizontalTrack, UpRightLeftFork, UpLeftRightFork, HorizontalTrack, UpLeftTurn)
            },
            buildBoard {
                row(Empty, DownRightTurn, HorizontalTrack, HorizontalTrack, DownLeftTurn, Empty)
                row(DownRightTurn, UpLeftTurn, Empty, DownRightToggle(ORANGE), UpLeftTurn, Empty)
                row(UpRightTurn, FixedHorizontalTrack, DownRightLeftFork, UpLeftRightToggleableFork(ORANGE), DownLeftRightToggleableFork(Color.PURPLE), EndingTrack)
                row(Empty, Empty, UpRightDownFork, DownLeftTurn, UpRightToggle(Color.PURPLE), DownLeftTurn)
                row(Empty, FixedHorizontalTrack, UpRightLeftFork, UpLeftRightFork, HorizontalTrack, UpLeftTurn)
            },
            buildBoard {
                row(Empty, Empty, DownRightTurn, HorizontalTrack, DownLeftTurn, Empty)
                row(Empty, Empty, VerticalTrack, DownRightToggle(ORANGE), UpLeftTurn, Empty)
                row(DownRightTurn, FixedHorizontalTrack, UpRightLeftFork, UpLeftRightToggleableFork(ORANGE), DownLeftRightToggleableFork(Color.PURPLE), EndingTrack)
                row(UpRightTurn, HorizontalTrack, DownLeftRightFork, DownLeftTurn, UpRightToggle(Color.PURPLE), DownLeftTurn)
                row(Empty, FixedHorizontalTrack, UpLeftTurn, UpRightTurn, HorizontalTrack, UpLeftTurn)
            }
        )
        val level4_6 = setOf(
            buildBoard {
                row(DownRightTurn, DownLeftTurn, FixedVerticalTrack, Empty, Empty, Empty)
                row(VerticalTrack, UpRightTurn, UpLeftTurn, Empty, Empty, Empty)
                row(VerticalToggle(Color.PURPLE), Empty, FixedVerticalTrack, DownRightTurn, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(DownRightUpFork, DownLeftTurn, FixedVerticalTrack, VerticalTrack, Empty, Empty)
                row(UpRightTurn, UpRightLeftFork, UpLeftRightToggleableFork(Color.PURPLE), UpLeftTurn, Empty, Empty)
            }
        )
        val level4_6A = setOf(
            buildBoard {
                row(FixedDownRightTurn, FixedDownLeftTurn, Empty, Empty, DownRightTurn, HorizontalBarrier(Color.PURPLE, true), EndingTrack)
                row(UpRightDownToggleableFork(Color.PURPLE), UpLeftRightToggleableFork(Color.PURPLE), DownLeftTurn, DownRightTurn, UpLeftDownFork, Empty, Empty)
                row(FixedVerticalTrack, Empty, UpRightTurn, UpRightLeftToggle(Color.PURPLE), UpLeftRightFork, FixedHorizontalTrack, Empty)
            }
        )
        val level4_6B = setOf(
            buildBoard {
                row(DownRightTurn, FixedHorizontalTrack, HorizontalToggle(Color.PURPLE), DownLeftRightFork, DownLeftTurn, Empty, Empty)
                row(VerticalTrack, Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty)
                row(UpRightDownFork, HorizontalTrack, HorizontalTrack, HorizontalTrack, HorizontalTrack, HorizontalBarrier(Color.PURPLE, true), EndingTrack)
                row(VerticalTrack, Empty, FixedDownRightTurn, FixedDownLeftTurn, Empty, DownRightTurn, DownLeftTurn)
                row(UpRightTurn, FixedHorizontalTrack, UpLeftRightToggleableFork(Color.PURPLE), UpRightLeftToggleableFork(Color.PURPLE), HorizontalToggle(Color.PURPLE), UpLeftRightFork, UpLeftTurn)
            }
        )
        val level4_6C = setOf(
            buildBoard {
                row(Empty, FixedVerticalTrack, Empty, Empty, Empty)
                row(Empty, DownRightUpFork, DownLeftTurn, Empty, Empty)
                row(Empty, FixedVerticalTrack, DownRightUpToggleableFork(Color.PURPLE), HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(DownRightTurn, UpLeftDownFork, UpRightTurn, HorizontalTrack, DownLeftTurn)
                row(UpRightTurn, UpLeftRightToggleableFork(Color.PURPLE), HorizontalTrack, HorizontalToggle(Color.PURPLE), UpLeftTurn)
            }
        )
        val level4_7 = setOf(
            buildBoard {
                row(FixedDownRightTurn, FixedHorizontalTrack, FixedDownRightLeftFork, FixedDownLeftTurn, Empty)
                row(DownRightUpToggleableFork(Color.PURPLE), HorizontalToggle(Color.PURPLE), FixedDownLeftUpFork, FixedVerticalTrack, Empty)
                row(UpRightDownFork, DownLeftRightFork, DownLeftUpFork, FixedVerticalTrack, Empty)
                row(VerticalTrack, UpRightTurn, UpLeftDownFork, VerticalBarrier(Color.PURPLE, false), Empty)
                row(FixedVerticalTrack, Empty, FixedVerticalTrack, FixedUpRightTurn, EndingTrack)
            },
            buildBoard {
                row(FixedDownRightTurn, FixedHorizontalTrack, FixedDownRightLeftFork, FixedDownLeftTurn, Empty)
                row(DownRightUpToggleableFork(Color.PURPLE), HorizontalToggle(Color.PURPLE), FixedDownLeftUpFork, FixedVerticalTrack, Empty)
                row(UpRightDownFork, HorizontalTrack, DownLeftUpFork, FixedVerticalTrack, Empty)
                row(UpRightDownFork, HorizontalTrack, UpLeftDownFork, VerticalBarrier(Color.PURPLE, false), Empty)
                row(FixedVerticalTrack, Empty, FixedVerticalTrack, FixedUpRightTurn, EndingTrack)
            },
            buildBoard {
                row(FixedDownRightTurn, FixedHorizontalTrack, FixedDownRightLeftFork, FixedDownLeftTurn, Empty)
                row(DownRightUpToggleableFork(Color.PURPLE), HorizontalToggle(Color.PURPLE), FixedDownLeftUpFork, FixedVerticalTrack, Empty)
                row(UpRightDownFork, HorizontalTrack, UpLeftTurn, FixedVerticalTrack, Empty)
                row(UpRightDownFork, HorizontalTrack, DownLeftTurn, VerticalBarrier(Color.PURPLE, false), Empty)
                row(FixedVerticalTrack, Empty, FixedVerticalTrack, FixedUpRightTurn, EndingTrack)
            },
            buildBoard {
                row(FixedDownRightTurn, FixedHorizontalTrack, FixedDownRightLeftFork, FixedDownLeftTurn, Empty)
                row(DownRightUpToggleableFork(Color.PURPLE), HorizontalToggle(Color.PURPLE), FixedDownLeftUpFork, FixedVerticalTrack, Empty)
                row(DownRightUpFork, DownRightLeftFork, UpLeftDownFork, FixedVerticalTrack, Empty)
                row(UpRightDownFork, UpLeftTurn, VerticalTrack, VerticalBarrier(Color.PURPLE, false), Empty)
                row(FixedVerticalTrack, Empty, FixedVerticalTrack, FixedUpRightTurn, EndingTrack)
            },
            buildBoard {
                row(FixedDownRightTurn, FixedHorizontalTrack, FixedDownRightLeftFork, FixedDownLeftTurn, Empty)
                row(DownRightUpToggleableFork(Color.PURPLE), HorizontalToggle(Color.PURPLE), FixedDownLeftUpFork, FixedVerticalTrack, Empty)
                row(DownRightUpFork, HorizontalTrack, UpLeftDownFork, FixedVerticalTrack, Empty)
                row(UpRightDownFork, HorizontalTrack, UpLeftDownFork, VerticalBarrier(Color.PURPLE, false), Empty)
                row(FixedVerticalTrack, Empty, FixedVerticalTrack, FixedUpRightTurn, EndingTrack)
            },
            buildBoard {
                row(FixedDownRightTurn, FixedHorizontalTrack, FixedDownRightLeftFork, FixedDownLeftTurn, Empty)
                row(DownRightUpToggleableFork(Color.PURPLE), HorizontalToggle(Color.PURPLE), FixedDownLeftUpFork, FixedVerticalTrack, Empty)
                row(UpRightTurn, HorizontalTrack, UpLeftDownFork, FixedVerticalTrack, Empty)
                row(DownRightTurn, HorizontalTrack, UpLeftDownFork, VerticalBarrier(Color.PURPLE, false), Empty)
                row(FixedVerticalTrack, Empty, FixedVerticalTrack, FixedUpRightTurn, EndingTrack)
            },
            buildBoard {
                row(FixedDownRightTurn, FixedHorizontalTrack, FixedDownRightLeftFork, FixedDownLeftTurn, Empty)
                row(DownRightUpToggleableFork(Color.PURPLE), HorizontalToggle(Color.PURPLE), FixedDownLeftUpFork, FixedVerticalTrack, Empty)
                row(VerticalTrack, DownRightTurn, DownLeftUpFork, FixedVerticalTrack, Empty)
                row(UpRightDownFork, UpLeftRightFork, UpLeftDownFork, VerticalBarrier(Color.PURPLE, false), Empty)
                row(FixedVerticalTrack, Empty, FixedVerticalTrack, FixedUpRightTurn, EndingTrack)
            },
            buildBoard {
                row(FixedDownRightTurn, FixedHorizontalTrack, FixedDownRightLeftFork, FixedDownLeftTurn, Empty)
                row(DownRightUpToggleableFork(Color.PURPLE), HorizontalToggle(Color.PURPLE), FixedDownLeftUpFork, FixedVerticalTrack, Empty)
                row(VerticalTrack, DownRightTurn, UpLeftTurn, FixedVerticalTrack, Empty)
                row(UpRightDownFork, UpLeftRightFork, DownLeftTurn, VerticalBarrier(Color.PURPLE, false), Empty)
                row(FixedVerticalTrack, Empty, FixedVerticalTrack, FixedUpRightTurn, EndingTrack)
            },
            buildBoard {
                row(FixedDownRightTurn, FixedHorizontalTrack, FixedDownRightLeftFork, FixedDownLeftTurn, Empty)
                row(DownRightUpToggleableFork(Color.PURPLE), HorizontalToggle(Color.PURPLE), FixedDownLeftUpFork, FixedVerticalTrack, Empty)
                row(UpRightDownFork, DownLeftRightFork, UpLeftTurn, FixedVerticalTrack, Empty)
                row(VerticalTrack, UpRightTurn, DownLeftTurn, VerticalBarrier(Color.PURPLE, false), Empty)
                row(FixedVerticalTrack, Empty, FixedVerticalTrack, FixedUpRightTurn, EndingTrack)
            },
            buildBoard {
                row(FixedDownRightTurn, FixedHorizontalTrack, FixedDownRightLeftFork, FixedDownLeftTurn, Empty)
                row(DownRightUpToggleableFork(Color.PURPLE), HorizontalToggle(Color.PURPLE), FixedDownLeftUpFork, FixedVerticalTrack, Empty)
                row(UpRightTurn, DownLeftTurn, VerticalTrack, FixedVerticalTrack, Empty)
                row(DownRightTurn, UpRightLeftFork, UpLeftDownFork, VerticalBarrier(Color.PURPLE, false), Empty)
                row(FixedVerticalTrack, Empty, FixedVerticalTrack, FixedUpRightTurn, EndingTrack)
            },
            buildBoard {
                row(FixedDownRightTurn, FixedHorizontalTrack, FixedDownRightLeftFork, FixedDownLeftTurn, Empty)
                row(DownRightUpToggleableFork(Color.PURPLE), HorizontalToggle(Color.PURPLE), FixedDownLeftUpFork, FixedVerticalTrack, Empty)
                row(UpRightTurn, DownRightLeftFork, UpLeftDownFork, FixedVerticalTrack, Empty)
                row(DownRightTurn, UpLeftTurn, VerticalTrack, VerticalBarrier(Color.PURPLE, false), Empty)
                row(FixedVerticalTrack, Empty, FixedVerticalTrack, FixedUpRightTurn, EndingTrack)
            },
            buildBoard {
                row(FixedDownRightTurn, FixedHorizontalTrack, FixedDownRightLeftFork, FixedDownLeftTurn, Empty)
                row(DownRightUpToggleableFork(Color.PURPLE), HorizontalToggle(Color.PURPLE), FixedDownLeftUpFork, FixedVerticalTrack, Empty)
                row(DownRightUpFork, DownLeftTurn, VerticalTrack, FixedVerticalTrack, Empty)
                row(UpRightDownFork, UpRightLeftFork, UpLeftDownFork, VerticalBarrier(Color.PURPLE, false), Empty)
                row(FixedVerticalTrack, Empty, FixedVerticalTrack, FixedUpRightTurn, EndingTrack)
            }
        )
        val level4_7A = setOf(
            buildBoard {
                row(FixedHorizontalTrack, DownRightLeftFork, HorizontalToggle(Color.PURPLE), HorizontalBarrier(ORANGE, false), DownLeftToggle(Color.PURPLE), Empty, Empty, FixedVerticalTrack, Empty)
                row(Empty, UpRightTurn, DownLeftTurn, Empty, FixedVerticalTrack, Empty, Empty, VerticalTrack, Empty)
                row(Empty, Empty, VerticalTrack, Empty, FixedVerticalTrack, Empty, Empty, DownRightUpFork, EndingTrack)
                row(Empty, Empty, VerticalTrack, Empty, VerticalToggle(ORANGE), Empty, Empty, VerticalTrack, Empty)
                row(Empty, Empty, UpRightTurn, HorizontalTrack, UpRightLeftToggleableFork(ORANGE), HorizontalBarrier(Color.PURPLE, true), HorizontalToggle(ORANGE), UpLeftTurn, Empty)
            },
            buildBoard {
                row(FixedHorizontalTrack, DownRightLeftFork, HorizontalToggle(Color.PURPLE), HorizontalBarrier(ORANGE, false), DownLeftToggle(Color.PURPLE), Empty, Empty, FixedVerticalTrack, Empty)
                row(Empty, VerticalTrack, Empty, Empty, FixedVerticalTrack, Empty, Empty, VerticalTrack, Empty)
                row(Empty, UpRightTurn, DownLeftTurn, Empty, FixedVerticalTrack, Empty, Empty, DownRightUpFork, EndingTrack)
                row(Empty, Empty, VerticalTrack, Empty, VerticalToggle(ORANGE), Empty, Empty, VerticalTrack, Empty)
                row(Empty, Empty, UpRightTurn, HorizontalTrack, UpRightLeftToggleableFork(ORANGE), HorizontalBarrier(Color.PURPLE, true), HorizontalToggle(ORANGE), UpLeftTurn, Empty)
            },
            buildBoard {
                row(FixedHorizontalTrack, DownRightLeftFork, HorizontalToggle(Color.PURPLE), HorizontalBarrier(ORANGE, false), DownLeftToggle(Color.PURPLE), Empty, Empty, FixedVerticalTrack, Empty)
                row(Empty, VerticalTrack, Empty, Empty, FixedVerticalTrack, Empty, Empty, VerticalTrack, Empty)
                row(Empty, VerticalTrack, Empty, Empty, FixedVerticalTrack, Empty, Empty, DownRightUpFork, EndingTrack)
                row(Empty, UpRightTurn, HorizontalTrack, DownLeftTurn, VerticalToggle(ORANGE), Empty, Empty, VerticalTrack, Empty)
                row(Empty, Empty, Empty, UpRightTurn, UpRightLeftToggleableFork(ORANGE), HorizontalBarrier(Color.PURPLE, true), HorizontalToggle(ORANGE), UpLeftTurn, Empty)
            },
            buildBoard {
                row(FixedHorizontalTrack, DownRightLeftFork, HorizontalToggle(Color.PURPLE), HorizontalBarrier(ORANGE, false), DownLeftToggle(Color.PURPLE), Empty, Empty, FixedVerticalTrack, Empty)
                row(Empty, VerticalTrack, Empty, Empty, FixedVerticalTrack, Empty, Empty, VerticalTrack, Empty)
                row(Empty, VerticalTrack, Empty, Empty, FixedVerticalTrack, Empty, Empty, DownRightUpFork, EndingTrack)
                row(Empty, VerticalTrack, Empty, Empty, VerticalToggle(ORANGE), Empty, Empty, VerticalTrack, Empty)
                row(Empty, UpRightTurn, HorizontalTrack, HorizontalTrack, UpRightLeftToggleableFork(ORANGE), HorizontalBarrier(Color.PURPLE, true), HorizontalToggle(ORANGE), UpLeftTurn, Empty)
            },
            buildBoard {
                row(FixedHorizontalTrack, DownRightLeftFork, HorizontalToggle(Color.PURPLE), HorizontalBarrier(ORANGE, false), DownLeftToggle(Color.PURPLE), Empty, Empty, FixedVerticalTrack, Empty)
                row(Empty, UpRightTurn, DownLeftTurn, Empty, FixedVerticalTrack, Empty, Empty, VerticalTrack, Empty)
                row(Empty, Empty, UpRightTurn, DownLeftTurn, FixedVerticalTrack, Empty, Empty, DownRightUpFork, EndingTrack)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(ORANGE), Empty, Empty, VerticalTrack, Empty)
                row(Empty, Empty, Empty, UpRightTurn, UpRightLeftToggleableFork(ORANGE), HorizontalBarrier(Color.PURPLE, true), HorizontalToggle(ORANGE), UpLeftTurn, Empty)
            },
            buildBoard {
                row(FixedHorizontalTrack, DownRightLeftFork, HorizontalToggle(Color.PURPLE), HorizontalBarrier(ORANGE, false), DownLeftToggle(Color.PURPLE), Empty, Empty, FixedVerticalTrack, Empty)
                row(Empty, UpRightTurn, DownLeftTurn, Empty, FixedVerticalTrack, Empty, Empty, VerticalTrack, Empty)
                row(Empty, Empty, VerticalTrack, Empty, FixedVerticalTrack, Empty, Empty, DownRightUpFork, EndingTrack)
                row(Empty, Empty, UpRightTurn, DownLeftTurn, VerticalToggle(ORANGE), Empty, Empty, VerticalTrack, Empty)
                row(Empty, Empty, Empty, UpRightTurn, UpRightLeftToggleableFork(ORANGE), HorizontalBarrier(Color.PURPLE, true), HorizontalToggle(ORANGE), UpLeftTurn, Empty)
            },
            buildBoard {
                row(FixedHorizontalTrack, DownRightLeftFork, HorizontalToggle(Color.PURPLE), HorizontalBarrier(ORANGE, false), DownLeftToggle(Color.PURPLE), Empty, Empty, FixedVerticalTrack, Empty)
                row(Empty, VerticalTrack, Empty, Empty, FixedVerticalTrack, Empty, Empty, VerticalTrack, Empty)
                row(Empty, UpRightTurn, DownLeftTurn, Empty, FixedVerticalTrack, Empty, Empty, DownRightUpFork, EndingTrack)
                row(Empty, Empty, UpRightTurn, DownLeftTurn, VerticalToggle(ORANGE), Empty, Empty, VerticalTrack, Empty)
                row(Empty, Empty, Empty, UpRightTurn, UpRightLeftToggleableFork(ORANGE), HorizontalBarrier(Color.PURPLE, true), HorizontalToggle(ORANGE), UpLeftTurn, Empty)
            },
            buildBoard {
                row(FixedHorizontalTrack, DownRightLeftFork, HorizontalToggle(Color.PURPLE), HorizontalBarrier(ORANGE, false), DownLeftToggle(Color.PURPLE), Empty, Empty, FixedVerticalTrack, Empty)
                row(Empty, VerticalTrack, Empty, Empty, FixedVerticalTrack, Empty, Empty, VerticalTrack, Empty)
                row(Empty, UpRightTurn, HorizontalTrack, DownLeftTurn, FixedVerticalTrack, Empty, Empty, DownRightUpFork, EndingTrack)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(ORANGE), Empty, Empty, VerticalTrack, Empty)
                row(Empty, Empty, Empty, UpRightTurn, UpRightLeftToggleableFork(ORANGE), HorizontalBarrier(Color.PURPLE, true), HorizontalToggle(ORANGE), UpLeftTurn, Empty)
            },
            buildBoard {
                row(FixedHorizontalTrack, DownRightLeftFork, HorizontalToggle(Color.PURPLE), HorizontalBarrier(ORANGE, false), DownLeftToggle(Color.PURPLE), Empty, Empty, FixedVerticalTrack, Empty)
                row(Empty, UpRightTurn, HorizontalTrack, DownLeftTurn, FixedVerticalTrack, Empty, Empty, VerticalTrack, Empty)
                row(Empty, Empty, Empty, VerticalTrack, FixedVerticalTrack, Empty, Empty, DownRightUpFork, EndingTrack)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(ORANGE), Empty, Empty, VerticalTrack, Empty)
                row(Empty, Empty, Empty, UpRightTurn, UpRightLeftToggleableFork(ORANGE), HorizontalBarrier(Color.PURPLE, true), HorizontalToggle(ORANGE), UpLeftTurn, Empty)
            },
            buildBoard {
                row(FixedHorizontalTrack, DownRightLeftFork, HorizontalToggle(Color.PURPLE), HorizontalBarrier(ORANGE, false), DownLeftToggle(Color.PURPLE), Empty, Empty, FixedVerticalTrack, Empty)
                row(Empty, VerticalTrack, Empty, Empty, FixedVerticalTrack, Empty, Empty, VerticalTrack, Empty)
                row(Empty, VerticalTrack, Empty, Empty, FixedVerticalTrack, Empty, Empty, DownRightUpFork, EndingTrack)
                row(Empty, UpRightTurn, DownLeftTurn, Empty, VerticalToggle(ORANGE), Empty, Empty, VerticalTrack, Empty)
                row(Empty, Empty, UpRightTurn, HorizontalTrack, UpRightLeftToggleableFork(ORANGE), HorizontalBarrier(Color.PURPLE, true), HorizontalToggle(ORANGE), UpLeftTurn, Empty)
            }
        )
        val level4_7B = setOf(
            buildBoard {
                row(DownRightTurn, FixedHorizontalTrack, HorizontalToggle(ORANGE), DownLeftRightFork, DownLeftTurn, Empty)
                row(UpRightTurn, HorizontalTrack, DownLeftTurn, UpRightTurn, UpLeftTurn, Empty)
                row(Empty, Empty, UpRightTurn, DownRightLeftFork, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, UpRightTurn, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpRightLeftToggleableFork(ORANGE), HorizontalToggle(Color.PURPLE), UpLeftTurn, Empty)
            },
            buildBoard {
                row(DownRightTurn, FixedHorizontalTrack, HorizontalToggle(ORANGE), DownLeftRightFork, DownLeftTurn, Empty)
                row(VerticalTrack, Empty, Empty, UpRightTurn, UpLeftTurn, Empty)
                row(UpRightTurn, HorizontalTrack, HorizontalTrack, DownRightLeftFork, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, UpRightTurn, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpRightLeftToggleableFork(ORANGE), HorizontalToggle(Color.PURPLE), UpLeftTurn, Empty)
            },
            buildBoard {
                row(DownRightTurn, FixedHorizontalTrack, HorizontalToggle(ORANGE), DownLeftRightFork, DownLeftTurn, Empty)
                row(UpRightTurn, DownLeftTurn, Empty, UpRightTurn, UpLeftTurn, Empty)
                row(Empty, UpRightTurn, HorizontalTrack, DownRightLeftFork, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, UpRightTurn, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpRightLeftToggleableFork(ORANGE), HorizontalToggle(Color.PURPLE), UpLeftTurn, Empty)
            }
        )
        val level4_8 = setOf(
            buildBoard {
                row(Empty, FixedVerticalTrack, Empty)
                row(DownRightTurn, UpLeftRightFork, DownLeftTurn)
                row(VerticalToggle(Color.PURPLE), Obstacle, VerticalToggle(ORANGE))
                row(UpRightDownToggleableFork(ORANGE), HorizontalTrack, UpLeftDownToggleableFork(Color.PURPLE))
                row(UpRightTurn, DownRightLeftFork, UpLeftTurn)
                row(Empty, FixedVerticalTrack, Empty)
                row(Empty, UpRightBarrier(Color.PURPLE, false), EndingTrack)
            }
        )
        val level4_8A = setOf(
            buildBoard {
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, UpRightTurn, DownLeftTurn, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, DownLeftRightToggleableFork(Color.PURPLE), DownLeftUpFork, Empty, Empty, Empty, Empty)
                row(Empty, VerticalTrack, VerticalToggle(Color.PURPLE), VerticalToggle(ORANGE), Empty, Empty, Empty, Empty)
                row(Empty, UpRightDownFork, UpLeftRightToggleableFork(ORANGE), FixedUpRightLeftFork, FixedHorizontalTrack, HorizontalBarrier(ORANGE, false), HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(Empty, UpRightTurn, DownLeftTurn, Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty, Empty, Empty)
            }
        )
        val level4_8B = setOf(
            buildBoard {
                row(RightTunnel(GRAY), DownRightLeftFork, DownLeftTurn, Empty, DownTunnel(BEIGE), Empty, Empty, Empty)
                row(Empty, VerticalToggle(Color.PURPLE), VerticalTrack, Empty, FixedUpRightTurn, HorizontalBarrier(ORANGE, false), FixedHorizontalTrack, EndingTrack)
                row(Empty, VerticalTrack, DownRightUpFork, HorizontalToggle(ORANGE), HorizontalTrack, DownLeftTurn, Empty, Empty)
                row(RightTunnel(GRAY), DownLeftUpToggleableFork(ORANGE), UpRightTurn, HorizontalToggle(Color.PURPLE), DownRightLeftToggleableFork(Color.PURPLE), UpLeftRightToggleableFork(ORANGE), FixedHorizontalTrack, LeftTunnel(BEIGE))
                row(Empty, UpRightTurn, DownLeftRightFork, HorizontalTrack, UpLeftDownFork, Empty, Empty, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, FixedVerticalTrack, Empty, Empty, Empty)
            }
        )
        val level4_9 = setOf(
            buildBoard {
                row(Empty, FixedVerticalTrack, Empty, Empty, Empty, FixedVerticalTrack, Empty, Empty)
                row(Empty, UpRightTurn, DownLeftTurn, Empty, Empty, VerticalBarrier(Color.PURPLE, false), Empty, Empty)
                row(DownRightTurn, DownRightLeftToggleableFork(Color.PURPLE), VerticalTrack, Empty, Empty, VerticalBarrier(ORANGE, false), Empty, Empty)
                row(VerticalToggle(Color.PURPLE), VerticalToggle(ORANGE), VerticalToggle(LIGHT_BLUE), Empty, Empty, VerticalBarrier(LIGHT_BLUE, false), Empty, Empty)
                row(VerticalTrack, UpLeftRightToggleableFork(LIGHT_BLUE), UpRightLeftFork, HorizontalTrack, HorizontalTrack, UpRightLeftFork, FixedHorizontalTrack, EndingTrack)
                row(UpRightTurn, DownLeftTurn, Empty, Empty, Empty, Empty, Empty, Empty)
                row(Empty, FixedVerticalTrack, Empty, Empty, Empty, Empty, Empty, Empty)
            }
        )
        val level4_9A = setOf(
            buildBoard {
                row(Empty, Empty, Empty, Empty, DownTunnel(BEIGE), Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, DownLeftToggle(ORANGE), Empty, FixedUpRightTurn, FixedHorizontalTrack, HorizontalBarrier(ORANGE, false), FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, UpRightTurn, DownLeftTurn, Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, DownRightTurn, DownLeftUpFork, Empty, Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, UpLeftToggle(Color.PURPLE), UpRightDownFork, HorizontalToggle(Color.PURPLE), HorizontalTrack, DownRightLeftFork, DownRightLeftToggleableFork(Color.PURPLE), LeftTunnel(BEIGE))
                row(Empty, Empty, Empty, VerticalTrack, Empty, DownRightTurn, DownLeftUpFork, VerticalTrack, Empty)
                row(Empty, Empty, Empty, FixedVerticalTrack, Empty, FixedVerticalTrack, UpRightTurn, UpLeftTurn, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, DownTunnel(BEIGE), Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, DownLeftToggle(ORANGE), Empty, FixedUpRightTurn, FixedHorizontalTrack, HorizontalBarrier(ORANGE, false), FixedHorizontalTrack, EndingTrack)
                row(Empty, DownRightTurn, DownLeftUpFork, Empty, Empty, Empty, Empty, Empty, Empty)
                row(Empty, UpRightTurn, UpRightLeftFork, HorizontalTrack, HorizontalTrack, DownLeftTurn, Empty, Empty, Empty)
                row(RightTunnel(GRAY), DownLeftTurn, UpLeftToggle(Color.PURPLE), Empty, HorizontalToggle(Color.PURPLE), UpRightDownFork, HorizontalTrack, DownRightLeftToggleableFork(Color.PURPLE), LeftTunnel(BEIGE))
                row(Empty, UpRightTurn, HorizontalTrack, DownLeftTurn, Empty, VerticalTrack, Empty, Empty, Empty)
                row(Empty, Empty, Empty, FixedVerticalTrack, Empty, FixedVerticalTrack, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, DownTunnel(BEIGE), Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, DownLeftToggle(ORANGE), Empty, FixedUpRightTurn, FixedHorizontalTrack, HorizontalBarrier(ORANGE, false), FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, UpRightTurn, DownLeftTurn, Empty, Empty, Empty, Empty, Empty)
                row(Empty, DownRightTurn, HorizontalTrack, UpRightLeftFork, HorizontalTrack, DownLeftTurn, Empty, Empty, Empty)
                row(RightTunnel(GRAY), UpLeftDownFork, UpLeftToggle(Color.PURPLE), Empty, HorizontalToggle(Color.PURPLE), UpRightDownFork, HorizontalTrack, DownRightLeftToggleableFork(Color.PURPLE), LeftTunnel(BEIGE))
                row(Empty, UpRightTurn, HorizontalTrack, DownLeftTurn, Empty, VerticalTrack, Empty, Empty, Empty)
                row(Empty, Empty, Empty, FixedVerticalTrack, Empty, FixedVerticalTrack, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, DownTunnel(BEIGE), Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, DownLeftToggle(ORANGE), Empty, FixedUpRightTurn, FixedHorizontalTrack, HorizontalBarrier(ORANGE, false), FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, UpRightTurn, DownLeftTurn, Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, DownRightTurn, UpRightLeftFork, HorizontalTrack, DownLeftTurn, Empty, Empty, Empty)
                row(RightTunnel(GRAY), DownRightLeftFork, UpLeftToggle(Color.PURPLE), Empty, HorizontalToggle(Color.PURPLE), VerticalTrack, Empty, DownRightLeftToggleableFork(Color.PURPLE), LeftTunnel(BEIGE))
                row(Empty, UpRightTurn, HorizontalTrack, DownLeftTurn, Empty, UpRightDownFork, HorizontalTrack, UpLeftTurn, Empty)
                row(Empty, Empty, Empty, FixedVerticalTrack, Empty, FixedVerticalTrack, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, DownTunnel(BEIGE), Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, DownLeftToggle(ORANGE), Empty, FixedUpRightTurn, FixedHorizontalTrack, HorizontalBarrier(ORANGE, false), FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, UpRightTurn, DownLeftTurn, Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, DownRightTurn, UpRightLeftFork, HorizontalTrack, DownLeftTurn, Empty, Empty, Empty)
                row(RightTunnel(GRAY), DownRightLeftFork, UpLeftToggle(Color.PURPLE), Empty, HorizontalToggle(Color.PURPLE), VerticalTrack, DownRightTurn, DownRightLeftToggleableFork(Color.PURPLE), LeftTunnel(BEIGE))
                row(Empty, UpRightTurn, HorizontalTrack, DownLeftTurn, Empty, UpRightDownFork, UpLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, FixedVerticalTrack, Empty, FixedVerticalTrack, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, DownTunnel(BEIGE), Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, DownLeftToggle(ORANGE), Empty, FixedUpRightTurn, FixedHorizontalTrack, HorizontalBarrier(ORANGE, false), FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, DownRightUpFork, DownLeftTurn, Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, UpRightTurn, UpRightLeftFork, HorizontalTrack, HorizontalTrack, DownLeftTurn, Empty, Empty)
                row(RightTunnel(GRAY), DownLeftTurn, UpLeftToggle(Color.PURPLE), Empty, HorizontalToggle(Color.PURPLE), Empty, UpRightDownFork, DownRightLeftToggleableFork(Color.PURPLE), LeftTunnel(BEIGE))
                row(Empty, UpRightTurn, HorizontalTrack, DownLeftTurn, Empty, DownRightTurn, UpLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, FixedVerticalTrack, Empty, FixedVerticalTrack, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, DownTunnel(BEIGE), Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, DownLeftToggle(ORANGE), Empty, FixedUpRightTurn, FixedHorizontalTrack, HorizontalBarrier(ORANGE, false), FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, UpRightTurn, DownLeftTurn, Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, DownRightTurn, DownLeftUpFork, Empty, Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, UpLeftToggle(Color.PURPLE), UpRightDownFork, HorizontalToggle(Color.PURPLE), HorizontalTrack, DownLeftRightFork, DownRightLeftToggleableFork(Color.PURPLE), LeftTunnel(BEIGE))
                row(Empty, Empty, Empty, VerticalTrack, Empty, DownRightTurn, DownLeftUpFork, VerticalTrack, Empty)
                row(Empty, Empty, Empty, FixedVerticalTrack, Empty, FixedVerticalTrack, UpRightTurn, UpLeftTurn, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, DownTunnel(BEIGE), Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, DownLeftToggle(ORANGE), Empty, FixedUpRightTurn, FixedHorizontalTrack, HorizontalBarrier(ORANGE, false), FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, UpRightTurn, DownLeftTurn, Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, DownRightTurn, DownLeftUpFork, Empty, DownRightTurn, DownLeftTurn, Empty, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, UpLeftToggle(Color.PURPLE), UpRightDownFork, HorizontalToggle(Color.PURPLE), UpLeftDownFork, UpRightTurn, DownRightLeftToggleableFork(Color.PURPLE), LeftTunnel(BEIGE))
                row(Empty, Empty, Empty, VerticalTrack, Empty, UpRightDownFork, HorizontalTrack, UpLeftTurn, Empty)
                row(Empty, Empty, Empty, FixedVerticalTrack, Empty, FixedVerticalTrack, Empty, Empty, Empty)
            }
        )
        val level4_9B = setOf(
            buildBoard {
                row(Empty, Empty, Empty, Empty, DownTunnel(BEIGE), Empty, Empty, Empty, Empty)
                row(RightTunnel(MINT), HorizontalTrack, DownLeftToggle(ORANGE), Empty, FixedUpRightTurn, FixedHorizontalTrack, HorizontalBarrier(ORANGE, false), FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, VerticalTrack, Obstacle, Empty, Empty, Empty, Empty, Empty)
                row(Empty, Empty, VerticalTrack, Obstacle, Empty, Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, UpLeftToggle(Color.PURPLE), DownRightTurn, HorizontalToggle(Color.PURPLE), HorizontalTrack, HorizontalTrack, DownRightLeftToggleableFork(Color.PURPLE), LeftTunnel(BEIGE))
                row(Empty, Empty, Empty, VerticalTrack, Obstacle, Empty, Empty, VerticalTrack, Empty)
                row(Empty, Empty, Empty, VerticalTrack, Empty, Empty, DownRightTurn, UpLeftDownFork, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, DownLeftTurn, UpRightTurn, DownRightLeftFork, HorizontalTrack, UpRightLeftFork, UpLeftRightToggleableFork(Color.PURPLE), LeftTunnel(MINT))
                row(Empty, Empty, FixedVerticalTrack, Empty, FixedVerticalTrack, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, DownTunnel(BEIGE), Empty, Empty, Empty, Empty)
                row(RightTunnel(MINT), HorizontalTrack, DownLeftToggle(ORANGE), Empty, FixedUpRightTurn, FixedHorizontalTrack, HorizontalBarrier(ORANGE, false), FixedHorizontalTrack, EndingTrack)
                row(Empty, DownRightTurn, UpLeftTurn, Obstacle, Empty, Empty, Empty, Empty, Empty)
                row(Empty, UpRightDownFork, DownLeftTurn, Obstacle, Empty, Empty, Empty, Empty, Empty)
                row(RightTunnel(GRAY), UpRightLeftFork, UpLeftToggle(Color.PURPLE), Empty, HorizontalToggle(Color.PURPLE), Empty, DownRightTurn, DownRightLeftToggleableFork(Color.PURPLE), LeftTunnel(BEIGE))
                row(Empty, Empty, Empty, Empty, Obstacle, Empty, UpRightTurn, DownLeftUpFork, Empty)
                row(Empty, Empty, Empty, Empty, Empty, Empty, DownRightTurn, UpLeftDownFork, Empty)
                row(RightTunnel(GRAY), HorizontalTrack, DownLeftTurn, Empty, DownRightTurn, HorizontalTrack, UpRightLeftFork, UpLeftRightToggleableFork(Color.PURPLE), LeftTunnel(MINT))
                row(Empty, Empty, FixedVerticalTrack, Empty, FixedVerticalTrack, Empty, Empty, Empty, Empty)
            }
        )

        val solutions = mapOf(
            "4-1" to level4_1,
            "4-2" to level4_2,
            "4-3" to level4_3,
            "4-3A" to level4_3A,
            "4-3B" to level4_3B,
            "4-4" to level4_4,
            "4-4A" to level4_4A,
            "4-5" to level4_5,
            "4-5A" to level4_5A,
            "4-6" to level4_6,
            "4-6A" to level4_6A,
            "4-6B" to level4_6B,
            "4-6C" to level4_6C,
            "4-7" to level4_7,
            "4-7A" to level4_7A,
            "4-7B" to level4_7B,
            "4-8" to level4_8,
            "4-8A" to level4_8A,
            "4-8B" to level4_8B,
            "4-9" to level4_9,
            "4-9A" to level4_9A,
            "4-9B" to level4_9B,
        )
    }

    object World5 {
        val level5_1 = setOf(
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle)
                row(Empty, DownRightTurn, HorizontalStop(1), DownLeftTurn, Empty)
                row(Empty, VerticalTrack, Empty, VerticalTrack, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, UpRightTurn, EndingTrack)
            }
        )
        val level5_2 = setOf(
            buildBoard {
                row(DownRightTurn, HorizontalTrack, HorizontalTrack, EndingTrack)
                row(VerticalStop(1), LeftPlatform(1, true), Empty, Empty)
                row(FixedVerticalTrack, Empty, Empty, Empty)
                row(UpRightTurn, HorizontalTrack, FixedHorizontalTrack, Empty)
            }
        )
        val level5_3 = setOf(
            buildBoard {
                row(Empty, DownRightTurn, HorizontalTrack, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, UpRightLeftFork, FixedHorizontalTrack, DownLeftUpFork, Empty)
                row(Obstacle, Obstacle, DownPlatform(2, true), UpRightDownFork, EndingTrack)
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalStop(2), UpLeftTurn, Empty)
                row(Empty, Empty, Empty, Empty, Empty)
            }
        )
        val level5_3A = setOf(
            buildBoard {
                row(DownRightTurn, HorizontalStop(1), HorizontalTrack, DownRightLeftFork, DownLeftTurn, Empty, Empty)
                row(VerticalTrack, UpPlatform(1, true), DownRightTurn, UpLeftTurn, UpRightTurn, DownLeftTurn, Empty)
                row(UpRightTurn, FixedHorizontalTrack, UpLeftTurn, FixedHorizontalTrack, DownRightLeftFork, UpLeftTurn, Empty)
                row(Empty, Empty, Empty, Empty, UpRightTurn, FixedHorizontalTrack, EndingTrack)
            },
            buildBoard {
                row(DownRightTurn, HorizontalStop(1), DownRightLeftFork, DownRightLeftFork, DownLeftTurn, Empty, Empty)
                row(VerticalTrack, UpPlatform(1, true), UpRightTurn, UpLeftTurn, UpRightTurn, DownLeftTurn, Empty)
                row(UpRightTurn, FixedHorizontalTrack, Empty, FixedHorizontalTrack, DownRightLeftFork, UpLeftTurn, Empty)
                row(Empty, Empty, Empty, Empty, UpRightTurn, FixedHorizontalTrack, EndingTrack)
            },
            buildBoard {
                row(DownRightTurn, HorizontalStop(1), DownRightLeftFork, HorizontalTrack, DownRightLeftFork, DownLeftTurn, Empty)
                row(VerticalTrack, UpPlatform(1, true), UpRightTurn, HorizontalTrack, UpLeftTurn, VerticalTrack, Empty)
                row(UpRightTurn, FixedHorizontalTrack, Empty, FixedHorizontalTrack, DownRightLeftFork, UpLeftTurn, Empty)
                row(Empty, Empty, Empty, Empty, UpRightTurn, FixedHorizontalTrack, EndingTrack)
            },
            buildBoard {
                row(DownRightTurn, HorizontalStop(1), HorizontalTrack, DownRightLeftFork, HorizontalTrack, DownLeftTurn, Empty)
                row(VerticalTrack, UpPlatform(1, true), DownRightTurn, UpLeftTurn, Empty, VerticalTrack, Empty)
                row(UpRightTurn, FixedHorizontalTrack, UpLeftTurn, FixedHorizontalTrack, DownRightLeftFork, UpLeftTurn, Empty)
                row(Empty, Empty, Empty, Empty, UpRightTurn, FixedHorizontalTrack, EndingTrack)
            },
            buildBoard {
                row(DownRightTurn, HorizontalStop(1), DownRightLeftFork, DownRightLeftFork, HorizontalTrack, DownLeftTurn, Empty)
                row(VerticalTrack, UpPlatform(1, true), UpRightTurn, UpLeftTurn, Empty, VerticalTrack, Empty)
                row(UpRightTurn, FixedHorizontalTrack, Empty, FixedHorizontalTrack, DownRightLeftFork, UpLeftTurn, Empty)
                row(Empty, Empty, Empty, Empty, UpRightTurn, FixedHorizontalTrack, EndingTrack)
            }
        )
        val level5_3B = setOf(
            buildBoard {
                row(Empty, Empty, DownRightTurn, FixedHorizontalTrack, Empty, Empty)
                row(Empty, DownRightTurn, DownLeftUpFork, Empty, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftDownFork, VerticalTrack, Empty, DownRightTurn, EndingTrack)
                row(Empty, UpRightTurn, DownLeftUpFork, Empty, UpRightTurn, DownLeftTurn)
                row(Empty, Empty, FixedUpRightTurn, HorizontalStop(2), FixedHorizontalTrack, UpLeftTurn)
                row(Obstacle, Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle)
            }
        )
        val level5_4 = setOf(
            buildBoard {
                row(Empty, FixedHorizontalTrack, FixedHorizontalTrack, DownLeftTurn, Empty)
                row(DownRightTurn, HorizontalTrack, HorizontalTrack, UpLeftTurn, Empty)
                row(UpRightTurn, HorizontalStop(2), HorizontalStop(1), DownLeftTurn, Empty)
                row(Empty, UpPlatform(2, true), UpPlatform(1, true), VerticalTrack, Empty)
                row(Empty, Empty, Empty, UpRightTurn, EndingTrack)
            }
        )
        val level5_4A = setOf(
            buildBoard {
                row(Empty, Empty, DownPlatform(2, true), Empty, Empty)
                row(Empty, FixedHorizontalTrack, HorizontalStop(2), DownLeftTurn, Empty)
                row(Empty, DownPlatform(1, true), Empty, DownRightUpFork, EndingTrack)
                row(DownRightTurn, HorizontalStop(1), FixedHorizontalTrack, UpLeftDownFork, Empty)
                row(UpRightTurn, HorizontalTrack, HorizontalTrack, UpLeftTurn, Empty)
            }
        )
        val level5_4B = setOf(
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle)
                row(FixedVerticalTrack, DownRightTurn, HorizontalStop(1), HorizontalTrack, EndingTrack)
                row(DownRightUpFork, UpLeftTurn, Empty, DownRightTurn, DownLeftTurn)
                row(UpRightTurn, DownLeftRightFork, HorizontalTrack, DownLeftUpFork, FixedVerticalTrack)
                row(DownRightTurn, DownLeftUpFork, Empty, VerticalTrack, FixedVerticalTrack)
                row(FixedVerticalTrack, DownRightUpFork, HorizontalTrack, UpLeftDownFork, Empty)
                row(FixedVerticalTrack, UpRightTurn, HorizontalStop(2), UpLeftTurn, Empty)
                row(Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle)
                row(FixedVerticalTrack, DownRightTurn, HorizontalStop(1), HorizontalTrack, EndingTrack)
                row(DownRightUpFork, UpLeftRightFork, HorizontalTrack, HorizontalTrack, DownLeftTurn)
                row(UpRightTurn, DownLeftRightFork, DownLeftTurn, Empty, FixedVerticalTrack)
                row(DownRightTurn, DownLeftUpFork, VerticalTrack, Empty, FixedVerticalTrack)
                row(FixedVerticalTrack, VerticalTrack, UpRightTurn, DownLeftTurn, Empty)
                row(FixedVerticalTrack, UpRightTurn, HorizontalStop(2), UpLeftTurn, Empty)
                row(Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle)
                row(FixedVerticalTrack, DownRightTurn, HorizontalStop(1), HorizontalTrack, EndingTrack)
                row(DownRightUpFork, UpLeftRightFork, HorizontalTrack, HorizontalTrack, DownLeftTurn)
                row(UpRightTurn, DownLeftRightFork, DownLeftTurn, Empty, FixedVerticalTrack)
                row(DownRightTurn, DownLeftUpFork, UpRightTurn, DownLeftTurn, FixedVerticalTrack)
                row(FixedVerticalTrack, VerticalTrack, Empty, VerticalTrack, Empty)
                row(FixedVerticalTrack, UpRightTurn, HorizontalStop(2), UpLeftTurn, Empty)
                row(Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle)
                row(FixedVerticalTrack, DownRightTurn, HorizontalStop(1), HorizontalTrack, EndingTrack)
                row(DownRightUpFork, UpLeftRightFork, HorizontalTrack, HorizontalTrack, DownLeftTurn)
                row(UpRightTurn, DownLeftRightFork, HorizontalTrack, DownLeftTurn, FixedVerticalTrack)
                row(DownRightTurn, DownLeftUpFork, Empty, VerticalTrack, FixedVerticalTrack)
                row(FixedVerticalTrack, VerticalTrack, Empty, VerticalTrack, Empty)
                row(FixedVerticalTrack, UpRightTurn, HorizontalStop(2), UpLeftTurn, Empty)
                row(Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle)
                row(FixedVerticalTrack, DownRightTurn, HorizontalStop(1), HorizontalTrack, EndingTrack)
                row(DownRightUpFork, UpLeftRightFork, HorizontalTrack, HorizontalTrack, DownLeftTurn)
                row(UpRightTurn, DownLeftTurn, Empty, Empty, FixedVerticalTrack)
                row(DownRightTurn, UpRightLeftFork, DownLeftRightFork, DownLeftTurn, FixedVerticalTrack)
                row(FixedVerticalTrack, DownRightTurn, UpLeftTurn, VerticalTrack, Empty)
                row(FixedVerticalTrack, UpRightTurn, HorizontalStop(2), UpLeftTurn, Empty)
                row(Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle)
                row(FixedVerticalTrack, DownRightTurn, HorizontalStop(1), HorizontalTrack, EndingTrack)
                row(DownRightUpFork, UpLeftRightFork, DownLeftTurn, DownRightTurn, DownLeftTurn)
                row(UpRightDownFork, DownLeftTurn, UpRightTurn, UpLeftTurn, FixedVerticalTrack)
                row(UpRightDownFork, DownLeftUpFork, Empty, Empty, FixedVerticalTrack)
                row(FixedVerticalTrack, UpRightDownFork, HorizontalTrack, DownLeftTurn, Empty)
                row(FixedVerticalTrack, UpRightTurn, HorizontalStop(2), UpLeftTurn, Empty)
                row(Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle)
                row(FixedVerticalTrack, DownRightTurn, HorizontalStop(1), HorizontalTrack, EndingTrack)
                row(DownRightUpFork, UpLeftRightFork, DownLeftTurn, DownRightTurn, DownLeftTurn)
                row(UpRightDownFork, DownLeftTurn, UpRightTurn, UpLeftTurn, FixedVerticalTrack)
                row(VerticalTrack, VerticalTrack, Empty, Empty, FixedVerticalTrack)
                row(FixedVerticalTrack, UpRightDownFork, HorizontalTrack, DownLeftTurn, Empty)
                row(FixedVerticalTrack, UpRightTurn, HorizontalStop(2), UpLeftTurn, Empty)
                row(Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle)
                row(FixedVerticalTrack, DownRightTurn, HorizontalStop(1), HorizontalTrack, EndingTrack)
                row(DownRightUpFork, UpLeftTurn, Empty, DownRightTurn, DownLeftTurn)
                row(UpRightDownFork, DownLeftRightFork, HorizontalTrack, DownLeftUpFork, FixedVerticalTrack)
                row(VerticalTrack, DownRightUpFork, HorizontalTrack, UpLeftDownFork, FixedVerticalTrack)
                row(FixedVerticalTrack, VerticalTrack, Empty, VerticalTrack, Empty)
                row(FixedVerticalTrack, UpRightTurn, HorizontalStop(2), UpLeftTurn, Empty)
                row(Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle)
                row(FixedVerticalTrack, DownRightTurn, HorizontalStop(1), HorizontalTrack, EndingTrack)
                row(DownRightUpFork, UpLeftTurn, Empty, DownRightTurn, DownLeftTurn)
                row(UpRightDownFork, DownLeftRightFork, HorizontalTrack, DownLeftUpFork, FixedVerticalTrack)
                row(VerticalTrack, VerticalTrack, Empty, VerticalTrack, FixedVerticalTrack)
                row(FixedVerticalTrack, DownRightUpFork, HorizontalTrack, UpLeftDownFork, Empty)
                row(FixedVerticalTrack, UpRightTurn, HorizontalStop(2), UpLeftTurn, Empty)
                row(Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle)
                row(FixedVerticalTrack, DownRightTurn, HorizontalStop(1), HorizontalTrack, EndingTrack)
                row(DownRightUpFork, UpLeftTurn, DownRightTurn, HorizontalTrack, DownLeftTurn)
                row(UpRightDownFork, DownLeftRightFork, DownLeftUpFork, Empty, FixedVerticalTrack)
                row(VerticalTrack, DownRightUpFork, UpLeftTurn, Empty, FixedVerticalTrack)
                row(FixedVerticalTrack, UpRightDownFork, HorizontalTrack, DownLeftTurn, Empty)
                row(FixedVerticalTrack, UpRightTurn, HorizontalStop(2), UpLeftTurn, Empty)
                row(Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle)
                row(FixedVerticalTrack, DownRightTurn, HorizontalStop(1), DownRightLeftFork, EndingTrack)
                row(DownRightUpFork, UpLeftTurn, DownRightTurn, UpLeftRightFork, DownLeftTurn)
                row(UpRightDownFork, DownLeftTurn, VerticalTrack, Empty, FixedVerticalTrack)
                row(VerticalTrack, DownRightUpFork, UpLeftTurn, Empty, FixedVerticalTrack)
                row(FixedVerticalTrack, UpRightDownFork, HorizontalTrack, DownLeftTurn, Empty)
                row(FixedVerticalTrack, UpRightTurn, HorizontalStop(2), UpLeftTurn, Empty)
                row(Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle)
                row(FixedVerticalTrack, DownRightTurn, HorizontalStop(1), HorizontalTrack, EndingTrack)
                row(DownRightUpFork, UpLeftTurn, DownRightTurn, HorizontalTrack, DownLeftTurn)
                row(UpRightDownFork, DownLeftRightFork, DownLeftUpFork, Empty, FixedVerticalTrack)
                row(VerticalTrack, DownRightUpFork, UpLeftDownFork, Empty, FixedVerticalTrack)
                row(FixedVerticalTrack, VerticalTrack, UpRightTurn, DownLeftTurn, Empty)
                row(FixedVerticalTrack, UpRightTurn, HorizontalStop(2), UpLeftTurn, Empty)
                row(Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle)
                row(FixedVerticalTrack, DownRightTurn, HorizontalStop(1), DownRightLeftFork, EndingTrack)
                row(DownRightUpFork, UpLeftTurn, DownRightTurn, UpLeftRightFork, DownLeftTurn)
                row(UpRightDownFork, DownLeftTurn, VerticalTrack, Empty, FixedVerticalTrack)
                row(VerticalTrack, DownRightUpFork, UpLeftDownFork, Empty, FixedVerticalTrack)
                row(FixedVerticalTrack, VerticalTrack, UpRightTurn, DownLeftTurn, Empty)
                row(FixedVerticalTrack, UpRightTurn, HorizontalStop(2), UpLeftTurn, Empty)
                row(Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle)
                row(FixedVerticalTrack, DownRightTurn, HorizontalStop(1), HorizontalTrack, EndingTrack)
                row(DownRightUpFork, UpLeftTurn, Empty, DownRightTurn, DownLeftTurn)
                row(UpRightDownFork, DownRightLeftFork, DownLeftRightFork, UpLeftTurn, FixedVerticalTrack)
                row(UpRightDownFork, DownLeftUpFork, VerticalTrack, Empty, FixedVerticalTrack)
                row(FixedVerticalTrack, UpRightDownFork, UpRightLeftFork, DownLeftTurn, Empty)
                row(FixedVerticalTrack, UpRightTurn, HorizontalStop(2), UpLeftTurn, Empty)
                row(Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle)
            }
        )
        val level5_4C = setOf(
            buildBoard {
                row(Obstacle, DownRightTurn, HorizontalTrack, HorizontalTrack, HorizontalTrack, DownLeftTurn, Empty)
                row(RightPlatform(3, true), VerticalStop(3), Empty, DownRightTurn, FixedHorizontalTrack, UpLeftTurn, Empty)
                row(Obstacle, VerticalTrack, DownRightTurn, UpLeftDownFork, Empty, Empty, Empty)
                row(Obstacle, VerticalTrack, VerticalTrack, UpRightTurn, FixedHorizontalTrack, DownRightTurn, EndingTrack)
                row(Obstacle, DownRightUpFork, UpLeftTurn, DownRightTurn, HorizontalTrack, UpLeftTurn, Empty)
                row(RightPlatform(1, true), VerticalStop(1), Empty, VerticalTrack, FixedHorizontalTrack, DownLeftTurn, Empty)
                row(Obstacle, UpRightTurn, HorizontalTrack, UpLeftRightFork, HorizontalTrack, UpLeftTurn, Empty)
            }
        )
        val level5_5 = setOf(
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(2, true), Obstacle, Obstacle)
                row(DownRightTurn, FixedHorizontalTrack, HorizontalStop(2), DownLeftTurn, Empty)
                row(VerticalTrack, Empty, Empty, UpRightDownFork, DownLeftTurn)
                row(DownRightUpFork, FixedHorizontalTrack, HorizontalStop(1), UpLeftRightFork, UpLeftTurn)
                row(FixedVerticalTrack, Empty, UpPlatform(1, true), Empty, Empty)
                row(UpRightTurn, FixedHorizontalTrack, EndingTrack, FixedHorizontalTrack, FixedHorizontalTrack)
            }
        )
        val level5_5A = setOf(
            buildBoard {
                row(Obstacle, Obstacle, Obstacle, Obstacle, DownPlatform(2, true), Obstacle, Obstacle)
                row(Obstacle, DownRightTurn, FixedHorizontalTrack, DownLeftRightFork, HorizontalStop(2), DownLeftTurn, Obstacle)
                row(Obstacle, DownRightUpFork, HorizontalTrack, UpRightLeftFork, DownLeftTurn, VerticalStop(1), LeftPlatform(1, true))
                row(Obstacle, VerticalTrack, Empty, Empty, UpRightTurn, UpLeftTurn, Obstacle)
                row(RightPlatform(2, true), VerticalStop(2), Empty, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(Obstacle, UpRightTurn, HorizontalStop(1), HorizontalTrack, UpLeftRightFork, FixedHorizontalTrack, Obstacle)
                row(Obstacle, Obstacle, UpPlatform(1, true), Obstacle, Obstacle, Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, Obstacle, Obstacle, DownPlatform(2, true), Obstacle, Obstacle)
                row(Obstacle, DownRightTurn, FixedHorizontalTrack, DownLeftRightFork, HorizontalStop(2), DownLeftTurn, Obstacle)
                row(Obstacle, VerticalTrack, Empty, VerticalTrack, Empty, VerticalStop(1), LeftPlatform(1, true))
                row(Obstacle, DownRightUpFork, HorizontalTrack, UpRightLeftFork, HorizontalTrack, UpLeftTurn, Obstacle)
                row(RightPlatform(2, true), VerticalStop(2), Empty, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(Obstacle, UpRightTurn, HorizontalStop(1), HorizontalTrack, UpLeftRightFork, FixedHorizontalTrack, Obstacle)
                row(Obstacle, Obstacle, UpPlatform(1, true), Obstacle, Obstacle, Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, Obstacle, Obstacle, DownPlatform(2, true), Obstacle, Obstacle)
                row(Obstacle, DownRightTurn, FixedHorizontalTrack, DownLeftRightFork, HorizontalStop(2), DownLeftTurn, Obstacle)
                row(Obstacle, DownRightUpFork, HorizontalTrack, DownLeftUpFork, Empty, VerticalStop(1), LeftPlatform(1, true))
                row(Obstacle, VerticalTrack, Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, Obstacle)
                row(RightPlatform(2, true), VerticalStop(2), Empty, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(Obstacle, UpRightTurn, HorizontalStop(1), HorizontalTrack, UpLeftRightFork, FixedHorizontalTrack, Obstacle)
                row(Obstacle, Obstacle, UpPlatform(1, true), Obstacle, Obstacle, Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, Obstacle, Obstacle, DownPlatform(2, true), Obstacle, Obstacle)
                row(Obstacle, Empty, FixedHorizontalTrack, DownRightLeftFork, HorizontalStop(2), DownLeftTurn, Obstacle)
                row(Obstacle, Empty, DownRightTurn, UpLeftTurn, Empty, VerticalStop(1), LeftPlatform(1, true))
                row(Obstacle, DownRightTurn, UpLeftRightFork, HorizontalTrack, HorizontalTrack, UpLeftTurn, Obstacle)
                row(RightPlatform(2, true), VerticalStop(2), Empty, DownRightTurn, HorizontalTrack, FixedHorizontalTrack, EndingTrack)
                row(Obstacle, UpRightTurn, HorizontalStop(1), UpLeftRightFork, HorizontalTrack, FixedHorizontalTrack, Obstacle)
                row(Obstacle, Obstacle, UpPlatform(1, true), Obstacle, Obstacle, Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, Obstacle, Obstacle, DownPlatform(2, true), Obstacle, Obstacle)
                row(Obstacle, Empty, FixedHorizontalTrack, DownRightLeftFork, HorizontalStop(2), DownLeftTurn, Obstacle)
                row(Obstacle, Empty, DownRightTurn, UpLeftTurn, Empty, VerticalStop(1), LeftPlatform(1, true))
                row(Obstacle, DownRightTurn, UpLeftRightFork, HorizontalTrack, HorizontalTrack, UpLeftTurn, Obstacle)
                row(RightPlatform(2, true), VerticalStop(2), Empty, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(Obstacle, UpRightTurn, HorizontalStop(1), HorizontalTrack, UpLeftRightFork, FixedHorizontalTrack, Obstacle)
                row(Obstacle, Obstacle, UpPlatform(1, true), Obstacle, Obstacle, Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, Obstacle, Obstacle, DownPlatform(2, true), Obstacle, Obstacle)
                row(Obstacle, DownRightTurn, FixedHorizontalTrack, HorizontalTrack, HorizontalStop(2), DownLeftTurn, Obstacle)
                row(Obstacle, UpRightTurn, DownLeftTurn, Empty, Empty, VerticalStop(1), LeftPlatform(1, true))
                row(Obstacle, DownRightTurn, UpLeftRightFork, HorizontalTrack, HorizontalTrack, UpLeftTurn, Obstacle)
                row(RightPlatform(2, true), VerticalStop(2), Empty, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(Obstacle, UpRightTurn, HorizontalStop(1), HorizontalTrack, UpLeftRightFork, FixedHorizontalTrack, Obstacle)
                row(Obstacle, Obstacle, UpPlatform(1, true), Obstacle, Obstacle, Obstacle, Obstacle)
            }
        )
        val level5_5B = setOf(
            buildBoard {
                row(Empty, Empty, DownPlatform(1, true), Empty, DownRightTurn, HorizontalTrack, DownLeftTurn, Empty, Empty)
                row(DownRightTurn, HorizontalTrack, HorizontalStop(1), DownRightLeftFork, UpLeftTurn, Empty, VerticalStop(1), LeftPlatform(1, true), Empty)
                row(UpRightTurn, HorizontalTrack, DownLeftRightFork, UpLeftTurn, Empty, DownRightTurn, UpLeftTurn, Empty, Empty)
                row(Empty, FixedHorizontalTrack, UpLeftTurn, DownRightTurn, FixedHorizontalTrack, UpLeftTurn, Empty, DownRightTurn, EndingTrack)
                row(Empty, Empty, DownRightTurn, UpLeftTurn, Empty, Empty, Empty, VerticalTrack, Empty)
                row(Empty, RightPlatform(1, true), VerticalStop(1), Empty, Empty, DownRightTurn, HorizontalStop(1), UpLeftTurn, Empty)
                row(Empty, Empty, UpRightTurn, HorizontalTrack, HorizontalTrack, UpLeftTurn, UpPlatform(1, true), Empty, Empty)
            }
        )
        val level5_6 = setOf(
            buildBoard {
                row(Empty, Empty, DownTunnel(LIGHT_GRAY), Empty, Empty, DownTunnel(GRAY), Empty, Empty)
                row(Empty, Empty, VerticalTrack, Empty, Empty, FixedVerticalTrack, Empty, Empty)
                row(Empty, Empty, VerticalTrack, Empty, Empty, FixedUpRightTurn, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty, Empty, Empty)
                row(Empty, RightTunnel(GRAY), UpLeftRightFork, HorizontalTrack, HorizontalStop(1), HorizontalTrack, DownLeftTurn, Empty)
                row(Empty, Empty, Empty, Empty, UpPlatform(1, true), DownRightTurn, UpRightLeftFork, LeftTunnel(LIGHT_GRAY))
                row(Empty, FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, HorizontalStop(2), UpLeftTurn, Obstacle, Empty)
                row(Obstacle, Obstacle, Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle, Obstacle)
            }
        )
        val level5_6A = setOf(
            buildBoard {
                row(Empty, Empty, DownTunnel(LIGHT_GRAY), Empty, Empty, DownTunnel(GRAY), Empty, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty, FixedVerticalTrack, Empty, Empty)
                row(DownRightTurn, FixedHorizontalTrack, FixedUpLeftTurn, Empty, Empty, FixedUpRightTurn, FixedHorizontalTrack, EndingTrack)
                row(UpRightTurn, HorizontalTrack, DownLeftTurn, Empty, Empty, Empty, Empty, Empty)
                row(Empty, RightTunnel(GRAY), UpLeftTurn, DownRightTurn, HorizontalStop(2), HorizontalTrack, DownLeftTurn, Empty)
                row(Empty, Empty, Empty, VerticalTrack, UpPlatform(2, true), DownRightTurn, UpRightLeftFork, LeftTunnel(LIGHT_GRAY))
                row(Empty, FixedHorizontalTrack, HorizontalTrack, UpRightLeftFork, HorizontalStop(1), UpLeftTurn, Obstacle, Empty)
                row(Obstacle, Obstacle, Obstacle, Obstacle, UpPlatform(1, true), Obstacle, Obstacle, Obstacle)
            }
        )
        val level5_6B = setOf(
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle)
                row(RightTunnel(LIGHT_GRAY), DownLeftRightFork, HorizontalStop(1), DownLeftTurn, Empty, RightTunnel(GRAY), FixedHorizontalTrack, Empty, Empty)
                row(Empty, UpRightTurn, HorizontalTrack, UpLeftRightFork, DownLeftTurn, Obstacle, Empty, DownRightTurn, EndingTrack)
                row(RightTunnel(GRAY), HorizontalTrack, HorizontalStop(2), HorizontalTrack, UpLeftTurn, RightTunnel(LIGHT_GRAY), FixedHorizontalTrack, UpLeftTurn, Empty)
                row(Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle)
            },
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle)
                row(RightTunnel(LIGHT_GRAY), HorizontalTrack, HorizontalStop(1), DownRightLeftFork, DownLeftTurn, RightTunnel(GRAY), FixedHorizontalTrack, DownLeftTurn, Empty)
                row(Empty, Empty, Empty, VerticalTrack, VerticalTrack, Obstacle, Empty, UpRightTurn, EndingTrack)
                row(RightTunnel(GRAY), HorizontalTrack, HorizontalStop(2), UpLeftRightFork, UpLeftTurn, RightTunnel(LIGHT_GRAY), FixedHorizontalTrack, Empty, Empty)
                row(Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, Obstacle)
            }
        )
        val level5_7 = setOf(
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, DownLeftUpToggleableFork(LIGHT_BLUE), UpRightTurn, DownRightLeftFork, EndingTrack)
                row(Empty, Empty, Empty, UpRightDownFork, DownLeftTurn, UpRightTurn, DownLeftTurn)
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalToggle(LIGHT_BLUE), UpLeftTurn, UpRightTurn, HorizontalStop(3), UpLeftTurn)
                row(Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, UpPlatform(3, true), Obstacle)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, DownLeftUpToggleableFork(LIGHT_BLUE), UpRightTurn, HorizontalTrack, EndingTrack)
                row(Empty, Empty, Empty, UpRightDownFork, DownLeftRightFork, HorizontalTrack, DownLeftTurn)
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalToggle(LIGHT_BLUE), UpLeftTurn, UpRightTurn, HorizontalStop(3), UpLeftTurn)
                row(Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, UpPlatform(3, true), Obstacle)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, HorizontalTrack, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, DownLeftUpToggleableFork(LIGHT_BLUE), Empty, UpRightTurn, EndingTrack)
                row(Empty, Empty, Empty, UpRightDownFork, DownLeftRightFork, HorizontalTrack, DownLeftTurn)
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalToggle(LIGHT_BLUE), UpLeftTurn, UpRightTurn, HorizontalStop(3), UpLeftTurn)
                row(Obstacle, Obstacle, Obstacle, Obstacle, Obstacle, UpPlatform(3, true), Obstacle)
            }
        )
        val level5_7A = setOf(
            buildBoard {
                row(DownRightTurn, FixedHorizontalTrack, DownRightLeftFork, HorizontalTrack, HorizontalTrack, DownLeftTurn, Empty)
                row(UpRightDownFork, HorizontalTrack, UpLeftTurn, Empty, Empty, VerticalStop(2), LeftPlatform(2, true))
                row(VerticalTrack, Empty, DownRightTurn, FixedHorizontalTrack, Empty, UpRightDownToggleableFork(LIGHT_BLUE), EndingTrack)
                row(VerticalTrack, Empty, UpRightTurn, HorizontalTrack, DownLeftTurn, VerticalStop(1), LeftPlatform(1, true))
                row(UpRightTurn, FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, UpLeftRightToggle(LIGHT_BLUE), UpLeftTurn, Empty)
            },
            buildBoard {
                row(DownRightTurn, FixedHorizontalTrack, Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(VerticalTrack, Empty, Empty, Empty, VerticalTrack, VerticalStop(2), LeftPlatform(2, true))
                row(DownRightUpFork, DownLeftTurn, DownRightTurn, FixedHorizontalTrack, UpLeftDownFork, UpRightDownToggleableFork(LIGHT_BLUE), EndingTrack)
                row(DownRightUpFork, UpLeftTurn, UpRightDownFork, HorizontalTrack, UpLeftDownFork, VerticalStop(1), LeftPlatform(1, true))
                row(UpRightTurn, FixedHorizontalTrack, UpRightLeftFork, HorizontalTrack, UpLeftRightToggle(LIGHT_BLUE), UpLeftTurn, Empty)
            }
        )
        val level5_8 = setOf(
            buildBoard {
                row(DownRightTurn, HorizontalStop(1), HorizontalTrack, DownLeftRightToggleableFork(LIGHT_BLUE), HorizontalTrack, DownLeftTurn, DownRightTurn, DownLeftTurn)
                row(VerticalToggle(LIGHT_BLUE), UpPlatform(1, true), Empty, VerticalTrack, Obstacle, VerticalTrack, VerticalToggle(LIGHT_BLUE), VerticalTrack)
                row(UpRightTurn, HorizontalTrack, FixedHorizontalTrack, DownLeftUpFork, FixedHorizontalTrack, UpRightLeftFork, UpLeftRightFork, UpLeftTurn)
                row(Empty, Empty, Obstacle, UpRightTurn, HorizontalBarrier(LIGHT_BLUE, false), FixedHorizontalTrack, EndingTrack, FixedHorizontalTrack)
            }
        )
        val level5_8A = setOf(
            buildBoard {
                row(Obstacle, Obstacle, DownPlatform(1, true), Obstacle, Obstacle)
                row(Empty, DownRightTurn, HorizontalStop(1), DownRightLeftFork, DownLeftToggle(PINK))
                row(Empty, VerticalTrack, DownRightTurn, UpLeftRightFork, UpLeftTurn)
                row(FixedHorizontalTrack, DownLeftUpToggleableFork(PINK), UpRightDownToggleableFork(LIGHT_BLUE), FixedHorizontalTrack, EndingTrack)
                row(Empty, VerticalTrack, UpRightTurn, DownRightLeftFork, DownLeftTurn)
                row(Empty, UpRightTurn, HorizontalStop(2), UpLeftRightFork, UpLeftToggle(LIGHT_BLUE))
                row(Obstacle, Obstacle, UpPlatform(2, true), Obstacle, Obstacle)
            }
        )

        val solutions = mapOf(
            "5-1" to level5_1,
            "5-2" to level5_2,
            "5-3" to level5_3,
            "5-3A" to level5_3A,
            "5-3B" to level5_3B,
            "5-4" to level5_4,
            "5-4A" to level5_4A,
            "5-4B" to level5_4B,
            "5-4C" to level5_4C,
            "5-5" to level5_5,
            "5-5A" to level5_5A,
            "5-5B" to level5_5B,
            "5-6" to level5_6,
            "5-6A" to level5_6A,
            "5-6B" to level5_6B,
            "5-7" to level5_7,
            "5-7A" to level5_7A,
            "5-8" to level5_8,
            "5-8A" to level5_8A,
        )
    }

    object World6 {
        val level6_1 = setOf(
            buildBoard {
                row(DownRightTurn, DownLeftRightFork, FixedHorizontalTrack)
                row(UpRightTurn, UpLeftRightSelfToggleableFork, EndingTrack)
            }
        )
        val level6_2 = setOf(
            buildBoard {
                row(Empty, Empty, FixedDownRightTurn, DownRightLeftFork, FixedDownLeftTurn, Empty)
                row(FixedHorizontalTrack, FixedHorizontalTrack, UpLeftDownSelfToggleableFork, VerticalTrack, FixedUpRightTurn, EndingTrack)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty)
            }
        )
        val level6_2A = setOf(
            buildBoard {
                row(Empty, Empty, FixedVerticalTrack, Empty)
                row(Empty, DownRightTurn, UpLeftRightFork, DownLeftTurn)
                row(FixedHorizontalTrack, UpRightLeftFork, DownLeftRightSelfToggleableFork, UpLeftDownFork)
                row(Empty, Empty, DownRightUpFork, UpLeftTurn)
                row(Empty, Empty, FixedVerticalTrack, Empty)
                row(Empty, Empty, UpRightTurn, EndingTrack)
            }
        )
        val level6_3 = setOf(
            buildBoard {
                row(FixedHorizontalTrack, HorizontalTrack, DownRightLeftFork, DownRightLeftSelfToggleableFork, HorizontalTrack, HorizontalTrack, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, UpRightDownFork, UpLeftTurn, Empty, Empty, Empty, Empty)
                row(Empty, Empty, UpRightTurn, DownLeftTurn, Empty, Empty, Empty, Empty)
                row(Empty, Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(FixedHorizontalTrack, HorizontalTrack, DownRightLeftFork, DownRightLeftSelfToggleableFork, HorizontalTrack, HorizontalTrack, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, UpRightDownFork, DownLeftUpFork, Empty, Empty, Empty, Empty)
                row(Empty, Empty, UpRightTurn, UpLeftDownFork, Empty, Empty, Empty, Empty)
                row(Empty, Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty, Empty)
            }
        )
        val level6_3A = setOf(
            buildBoard {
                row(Empty, Empty, FixedVerticalTrack, Empty)
                row(Empty, DownRightTurn, DownLeftUpFork, Empty)
                row(Empty, UpRightDownSelfToggleableFork, DownLeftUpFork, Empty)
                row(Empty, UpRightDownFork, DownLeftUpSelfToggleableFork, Empty)
                row(Empty, VerticalTrack, VerticalTrack, Empty)
                row(Empty, FixedVerticalTrack, FixedVerticalTrack, Empty)
                row(Empty, DownRightTurn, UpLeftTurn, Empty)
                row(Empty, UpRightTurn, FixedHorizontalTrack, EndingTrack)
            }
        )
        val level6_3B = setOf(
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty, Empty, Empty)
                row(DownRightTurn, FixedHorizontalTrack, DownRightLeftSelfToggleableFork, DownLeftTurn, Empty, Empty, Empty)
                row(VerticalTrack, Empty, DownRightUpFork, UpLeftRightSelfToggleableFork, DownLeftRightSelfToggleableFork, FixedHorizontalTrack, EndingTrack)
                row(UpRightTurn, FixedHorizontalTrack, DownLeftUpSelfToggleableFork, DownRightTurn, UpLeftTurn, Empty, Empty)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty, Empty, Empty)
                row(DownRightTurn, FixedHorizontalTrack, DownRightLeftSelfToggleableFork, DownLeftTurn, Empty, Empty, Empty)
                row(VerticalTrack, Empty, UpRightDownFork, UpLeftRightSelfToggleableFork, DownLeftRightSelfToggleableFork, FixedHorizontalTrack, EndingTrack)
                row(UpRightTurn, FixedHorizontalTrack, DownLeftUpSelfToggleableFork, DownRightTurn, UpLeftTurn, Empty, Empty)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty, Empty, Empty)
                row(DownRightTurn, FixedHorizontalTrack, DownRightLeftSelfToggleableFork, DownLeftTurn, Empty, Empty, Empty)
                row(VerticalTrack, Empty, DownRightUpFork, UpLeftRightSelfToggleableFork, DownLeftRightSelfToggleableFork, FixedHorizontalTrack, EndingTrack)
                row(UpRightTurn, FixedHorizontalTrack, DownLeftUpSelfToggleableFork, Empty, VerticalTrack, Empty, Empty)
                row(Empty, Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty, Empty, Empty)
                row(DownRightTurn, FixedHorizontalTrack, DownRightLeftSelfToggleableFork, DownLeftTurn, Empty, Empty, Empty)
                row(VerticalTrack, Empty, UpRightDownFork, UpLeftRightSelfToggleableFork, DownLeftRightSelfToggleableFork, FixedHorizontalTrack, EndingTrack)
                row(UpRightTurn, FixedHorizontalTrack, DownLeftUpSelfToggleableFork, Empty, VerticalTrack, Empty, Empty)
                row(Empty, Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, Empty, Empty)
            }
        )
        val level6_4 = setOf(
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, FixedHorizontalTrack, DownRightLeftSelfToggleableFork, DownLeftUpSelfToggleableFork, VerticalTrack, Empty)
                row(DownRightTurn, DownLeftTurn, DownRightUpSelfToggleableFork, UpLeftRightSelfToggleableFork, UpRightLeftFork, EndingTrack)
                row(UpRightTurn, UpRightLeftFork, UpLeftTurn, Empty, Empty, Empty)
            }
        )
        val level6_4A = setOf(
            buildBoard {
                row(DownRightTurn, DownLeftTurn, FixedVerticalTrack, DownRightTurn, EndingTrack)
                row(FixedVerticalTrack, UpRightTurn, DownLeftUpSelfToggleableFork, VerticalTrack, Empty)
                row(FixedVerticalTrack, Empty, UpRightDownSelfToggleableFork, UpLeftTurn, FixedVerticalTrack)
                row(Empty, DownRightTurn, DownLeftUpSelfToggleableFork, Empty, FixedVerticalTrack)
                row(Empty, UpRightTurn, UpLeftRightFork, HorizontalTrack, UpLeftTurn)
            }
        )
        val level6_4B = setOf(
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, DownLeftTurn, UpLeftRightSelfToggleableFork, Empty, Empty)
                row(FixedHorizontalTrack, DownLeftUpFork, Empty, DownLeftUpSelfToggleableFork, Empty)
                row(Empty, DownRightUpFork, DownLeftRightSelfToggleableFork, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, UpRightLeftFork, UpLeftTurn, UpRightTurn, EndingTrack)
            },
            buildBoard {
                row(Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, UpLeftRightSelfToggleableFork, UpLeftTurn, Empty)
                row(FixedHorizontalTrack, DownLeftUpFork, Empty, DownLeftUpSelfToggleableFork, Empty)
                row(Empty, DownRightUpFork, DownLeftRightSelfToggleableFork, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, UpRightLeftFork, UpLeftTurn, UpRightTurn, EndingTrack)
            },
            buildBoard {
                row(Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, UpLeftRightSelfToggleableFork, UpLeftDownFork, Empty)
                row(FixedHorizontalTrack, UpRightLeftFork, HorizontalTrack, DownLeftUpSelfToggleableFork, Empty)
                row(Empty, DownRightTurn, DownLeftRightSelfToggleableFork, DownLeftUpFork, Empty)
                row(FixedHorizontalTrack, UpRightLeftFork, UpLeftTurn, UpRightTurn, EndingTrack)
            },
            buildBoard {
                row(Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, UpLeftRightSelfToggleableFork, VerticalTrack, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, HorizontalTrack, DownLeftUpSelfToggleableFork, Empty)
                row(Empty, DownRightUpFork, DownLeftRightSelfToggleableFork, DownLeftUpFork, Empty)
                row(FixedHorizontalTrack, UpRightLeftFork, UpLeftTurn, UpRightTurn, EndingTrack)
            },
            buildBoard {
                row(Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, UpLeftRightSelfToggleableFork, DownLeftUpFork, Empty)
                row(FixedHorizontalTrack, UpRightLeftFork, HorizontalTrack, DownLeftUpSelfToggleableFork, Empty)
                row(Empty, DownRightTurn, DownLeftRightSelfToggleableFork, DownLeftUpFork, Empty)
                row(FixedHorizontalTrack, UpRightLeftFork, UpLeftTurn, UpRightTurn, EndingTrack)
            },
            buildBoard {
                row(Empty, DownRightTurn, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, UpRightLeftFork, UpLeftRightSelfToggleableFork, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, HorizontalTrack, DownLeftUpSelfToggleableFork, Empty)
                row(Empty, DownRightUpFork, DownLeftRightSelfToggleableFork, DownLeftUpFork, Empty)
                row(FixedHorizontalTrack, UpRightLeftFork, UpLeftTurn, UpRightTurn, EndingTrack)
            }
        )
        val level6_4C = setOf(
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(DownRightTurn, FixedHorizontalTrack, DownRightLeftFork, DownLeftUpSelfToggleableFork, VerticalTrack, Empty)
                row(UpRightDownFork, FixedHorizontalTrack, UpLeftRightFork, DownLeftUpSelfToggleableFork, UpRightTurn, EndingTrack)
                row(UpRightDownFork, FixedHorizontalTrack, DownLeftRightFork, DownLeftUpSelfToggleableFork, Empty, Empty)
                row(UpRightTurn, HorizontalTrack, UpLeftRightFork, UpLeftTurn, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(DownRightTurn, FixedHorizontalTrack, DownRightLeftFork, DownLeftUpSelfToggleableFork, VerticalTrack, Empty)
                row(UpRightTurn, FixedHorizontalTrack, UpLeftRightFork, DownLeftUpSelfToggleableFork, UpRightTurn, EndingTrack)
                row(DownRightTurn, FixedHorizontalTrack, DownRightLeftFork, DownLeftUpSelfToggleableFork, Empty, Empty)
                row(UpRightTurn, HorizontalTrack, UpLeftRightFork, UpLeftTurn, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(Empty, FixedHorizontalTrack, DownRightLeftFork, DownLeftUpSelfToggleableFork, VerticalTrack, Empty)
                row(DownRightTurn, FixedHorizontalTrack, UpLeftRightFork, DownLeftUpSelfToggleableFork, UpRightTurn, EndingTrack)
                row(UpRightDownFork, FixedHorizontalTrack, DownRightLeftFork, DownLeftUpSelfToggleableFork, Empty, Empty)
                row(UpRightTurn, HorizontalTrack, UpLeftRightFork, UpLeftTurn, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(Empty, FixedHorizontalTrack, DownRightLeftFork, DownLeftUpSelfToggleableFork, VerticalTrack, Empty)
                row(DownRightTurn, FixedHorizontalTrack, UpLeftRightFork, DownLeftUpSelfToggleableFork, UpRightTurn, EndingTrack)
                row(VerticalTrack, FixedHorizontalTrack, DownRightLeftFork, DownLeftUpSelfToggleableFork, Empty, Empty)
                row(UpRightTurn, HorizontalTrack, UpLeftRightFork, UpLeftTurn, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(DownRightTurn, FixedHorizontalTrack, DownRightLeftFork, DownLeftUpSelfToggleableFork, VerticalTrack, Empty)
                row(UpRightDownFork, FixedHorizontalTrack, UpLeftRightFork, DownLeftUpSelfToggleableFork, UpRightTurn, EndingTrack)
                row(VerticalTrack, FixedHorizontalTrack, DownRightLeftFork, DownLeftUpSelfToggleableFork, Empty, Empty)
                row(UpRightTurn, HorizontalTrack, UpLeftRightFork, UpLeftTurn, Empty, Empty)
            },
            buildBoard {
                row(DownRightTurn, HorizontalTrack, DownLeftRightFork, DownLeftTurn, Empty, Empty)
                row(DownRightUpFork, FixedHorizontalTrack, UpLeftRightFork, DownLeftUpSelfToggleableFork, Empty, Empty)
                row(DownRightUpFork, FixedHorizontalTrack, DownRightLeftFork, DownLeftUpSelfToggleableFork, DownRightTurn, EndingTrack)
                row(UpRightTurn, FixedHorizontalTrack, UpLeftRightFork, DownLeftUpSelfToggleableFork, VerticalTrack, Empty)
                row(Empty, Empty, Empty, UpRightTurn, UpLeftTurn, Empty)
            }
        )
        val level6_5 = setOf(
            buildBoard {
                row(FixedHorizontalTrack, HorizontalTrack, DownLeftTurn, Empty, DownTunnel(NAVY))
                row(Empty, DownRightTurn, UpLeftDownSelfToggleableFork, Empty, FixedVerticalTrack)
                row(FixedHorizontalTrack, DownLeftUpFork, DownRightUpSelfToggleableFork, DownRightLeftFork, UpLeftTurn)
                row(Empty, UpRightTurn, UpLeftRightSelfToggleableFork, UpLeftTurn, Empty)
                row(Empty, Empty, Empty, Empty, Empty)
                row(RightTunnel(NAVY), FixedHorizontalTrack, FixedHorizontalTrack, EndingTrack, FixedHorizontalTrack)
            }
        )
        val level6_5A = setOf(
            buildBoard {
                row(DownRightTurn, DownRightLeftFork, DownRightLeftSelfToggleableFork, HorizontalTrack, LeftTunnel(BROWN))
                row(FixedVerticalTrack, UpRightTurn, UpLeftTurn, Empty, Empty)
                row(RightTunnel(NAVY), FixedHorizontalTrack, EndingTrack, FixedHorizontalTrack, FixedHorizontalTrack)
                row(FixedVerticalTrack, DownRightTurn, DownLeftRightSelfToggleableFork, DownRightTurn, LeftTunnel(NAVY))
                row(UpRightTurn, UpRightLeftFork, UpLeftRightSelfToggleableFork, UpRightLeftFork, LeftTunnel(BROWN))
            }
        )
        val level6_6 = setOf(
            buildBoard {
                row(DownRightTurn, FixedHorizontalTrack, FixedHorizontalTrack, Empty)
                row(UpRightDownSelfToggleableFork, HorizontalTrack, DownLeftTurn, Empty)
                row(FixedVerticalTrack, Empty, VerticalToggle(Color.PURPLE), Empty)
                row(UpRightDownSelfToggleableFork, DownLeftRightFork, UpLeftTurn, Empty)
                row(UpRightTurn, UpRightLeftFork, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
            }
        )
        val level6_6A = setOf(
            buildBoard {
                row(FixedDownRightTurn, HorizontalBarrier(LIGHT_GREEN, false), HorizontalBarrier(PINK, false), HorizontalBarrier(Color.PURPLE, true), EndingTrack, FixedHorizontalTrack)
                row(DownRightUpSelfToggleableFork, HorizontalTrack, DownLeftToggle(Color.PURPLE), Empty, Empty, Empty)
                row(VerticalToggle(LIGHT_GREEN), Empty, UpRightDownFork, HorizontalTrack, HorizontalTrack, DownLeftTurn)
                row(FixedUpRightTurn, HorizontalToggle(PINK), UpRightLeftFork, FixedHorizontalTrack, FixedHorizontalTrack, UpLeftTurn)
            },
            buildBoard {
                row(FixedDownRightTurn, HorizontalBarrier(LIGHT_GREEN, false), HorizontalBarrier(PINK, false), HorizontalBarrier(Color.PURPLE, true), EndingTrack, FixedHorizontalTrack)
                row(DownRightUpSelfToggleableFork, HorizontalTrack, DownLeftToggle(Color.PURPLE), DownRightTurn, DownLeftTurn, Empty)
                row(VerticalToggle(LIGHT_GREEN), Empty, UpRightTurn, UpLeftRightFork, UpLeftTurn, Empty)
                row(FixedUpRightTurn, HorizontalToggle(PINK), HorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, Empty)
            }
        )
        val level6_7 = setOf(
            buildBoard {
                row(FixedVerticalTrack, DownRightToggle(Color.PURPLE), DownLeftTurn, Empty)
                row(DownRightUpFork, UpLeftTurn, VerticalBarrier(PINK, false), Empty)
                row(VerticalTrack, Obstacle, VerticalTrack, Empty)
                row(UpRightDownSelfToggleableFork, HorizontalTrack, DownLeftUpSelfToggleableFork, Empty)
                row(UpRightTurn, DownLeftTurn, VerticalToggle(PINK), Empty)
                row(DownRightTurn, UpLeftTurn, VerticalBarrier(Color.PURPLE, false), Empty)
                row(FixedVerticalTrack, Empty, FixedUpRightTurn, EndingTrack)
            }
        )
        val level6_7A = setOf(
            buildBoard {
                row(Obstacle, Empty, Empty, DownRightBarrier(Color.PURPLE, false), FixedHorizontalTrack, FixedHorizontalTrack, EndingTrack)
                row(Obstacle, DownRightToggle(Color.PURPLE), DownLeftTurn, FixedVerticalTrack, Empty, Empty, Obstacle)
                row(Obstacle, UpRightTurn, UpRightLeftFork, UpLeftDownFork, DownRightTurn, DownLeftTurn, Obstacle)
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, UpLeftRightSelfToggleableFork, UpLeftTurn, UpRightTurn, FixedHorizontalTrack)
            },
            buildBoard {
                row(Obstacle, Empty, Empty, DownRightBarrier(Color.PURPLE, false), FixedHorizontalTrack, FixedHorizontalTrack, EndingTrack)
                row(Obstacle, DownRightToggle(Color.PURPLE), DownLeftTurn, FixedVerticalTrack, Empty, Empty, Obstacle)
                row(Obstacle, VerticalTrack, UpRightTurn, UpLeftDownFork, DownRightTurn, DownLeftTurn, Obstacle)
                row(FixedHorizontalTrack, UpRightLeftFork, HorizontalTrack, UpLeftRightSelfToggleableFork, UpLeftTurn, UpRightTurn, FixedHorizontalTrack)
            }
        )
        val level6_8 = setOf(
            buildBoard {
                row(Empty, Empty, RightTunnel(NAVY), FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), DownLeftTurn)
                row(FixedHorizontalTrack, DownLeftTurn, DownRightTurn, DownLeftRightFork, HorizontalTrack, UpLeftTurn)
                row(Empty, DownRightUpFork, UpLeftDownSelfToggleableFork, UpRightTurn, HorizontalToggle(Color.PURPLE), EndingTrack)
                row(Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty)
                row(FixedHorizontalTrack, FixedHorizontalTrack, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, RightTunnel(NAVY), FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), DownLeftTurn)
                row(FixedHorizontalTrack, DownRightLeftFork, DownLeftTurn, DownRightTurn, HorizontalTrack, UpLeftTurn)
                row(Empty, UpRightTurn, UpLeftDownSelfToggleableFork, DownRightUpFork, HorizontalToggle(Color.PURPLE), EndingTrack)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, FixedHorizontalTrack, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, RightTunnel(NAVY), FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), DownLeftTurn)
                row(FixedHorizontalTrack, DownRightLeftFork, DownLeftRightFork, HorizontalTrack, HorizontalTrack, UpLeftTurn)
                row(Empty, UpRightTurn, UpLeftDownSelfToggleableFork, DownRightTurn, HorizontalToggle(Color.PURPLE), EndingTrack)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, FixedHorizontalTrack, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, RightTunnel(NAVY), FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), DownLeftTurn)
                row(FixedHorizontalTrack, HorizontalTrack, DownRightLeftFork, DownLeftRightFork, HorizontalTrack, UpLeftTurn)
                row(Empty, DownRightTurn, UpLeftDownSelfToggleableFork, UpRightTurn, HorizontalToggle(Color.PURPLE), EndingTrack)
                row(Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty)
                row(FixedHorizontalTrack, FixedHorizontalTrack, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, RightTunnel(NAVY), FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), DownLeftTurn)
                row(FixedHorizontalTrack, DownRightLeftFork, DownRightLeftFork, DownLeftRightFork, HorizontalTrack, UpLeftTurn)
                row(Empty, UpRightTurn, UpLeftDownSelfToggleableFork, UpRightTurn, HorizontalToggle(Color.PURPLE), EndingTrack)
                row(Empty, Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, FixedHorizontalTrack, LeftTunnel(NAVY), Empty, Empty, Empty)
            }
        )
        val level6_8A = setOf(
            buildBoard {
                row(DownTunnel(NAVY), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, Empty)
                row(VerticalTrack, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty)
                row(VerticalTrack, Empty, Empty, Empty, UpRightDownSelfToggleableFork, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, Empty, Empty, DownRightTurn, UpLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, UpRightDownFork, LeftTunnel(NAVY), Empty, Empty)
                row(Empty, DownRightTurn, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(DownTunnel(NAVY), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, Empty)
                row(VerticalTrack, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty)
                row(VerticalTrack, Empty, Empty, Empty, UpRightDownSelfToggleableFork, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, Empty, Empty, DownRightTurn, UpLeftTurn, Empty, Empty)
                row(VerticalTrack, Empty, Empty, UpRightTurn, LeftTunnel(NAVY), Empty, Empty)
                row(UpRightTurn, DownLeftTurn, Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(DownTunnel(NAVY), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, Empty)
                row(VerticalTrack, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty)
                row(VerticalTrack, Empty, Empty, Empty, UpRightDownSelfToggleableFork, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, Empty, Empty, DownRightTurn, UpLeftTurn, Empty, Empty)
                row(UpRightTurn, DownLeftTurn, Empty, UpRightTurn, LeftTunnel(NAVY), Empty, Empty)
                row(Empty, VerticalTrack, Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(DownTunnel(NAVY), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, Empty)
                row(VerticalTrack, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty)
                row(VerticalTrack, Empty, Empty, Empty, UpRightDownSelfToggleableFork, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, Empty, Empty, DownRightTurn, UpLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, UpRightDownFork, LeftTunnel(NAVY), Empty, Empty)
                row(Empty, Empty, DownRightTurn, UpLeftTurn, Empty, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(DownTunnel(NAVY), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, Empty)
                row(VerticalTrack, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty)
                row(VerticalTrack, Empty, Empty, Empty, UpRightDownSelfToggleableFork, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, Empty, Empty, DownRightTurn, UpLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, UpRightDownFork, LeftTunnel(NAVY), Empty, Empty)
                row(Empty, Empty, Empty, VerticalTrack, Empty, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty)
            }
        )
        val level6_8B = setOf(
            buildBoard {
                row(DownTunnel(BROWN), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, DownTunnel(NAVY), Empty)
                row(Empty, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty, Empty)
                row(DownRightTurn, DownLeftTurn, Empty, Empty, UpRightDownSelfToggleableFork, FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, UpRightTurn, DownRightLeftFork, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty)
                row(Obstacle, Empty, VerticalTrack, Empty, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, DownRightTurn, UpLeftTurn, Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard{
                row(DownTunnel(BROWN), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, DownTunnel(NAVY), Empty)
                row(Empty, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty, Empty)
                row(DownRightTurn, DownLeftTurn, Empty, Empty, UpRightDownSelfToggleableFork, FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, UpRightTurn, DownRightLeftFork, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty)
                row(Obstacle, DownRightTurn, UpLeftTurn, Empty, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, VerticalTrack, Empty, Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard {
                row(DownTunnel(BROWN), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, DownTunnel(NAVY), Empty)
                row(Empty, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty, Empty)
                row(DownRightTurn, HorizontalTrack, DownLeftTurn, Empty, UpRightDownSelfToggleableFork, FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, DownRightTurn, UpRightLeftFork, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty)
                row(Obstacle, VerticalTrack, Empty, Empty, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, VerticalTrack, Empty, Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard {
                row(DownTunnel(BROWN), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, DownTunnel(NAVY), Empty)
                row(Empty, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty, Empty)
                row(DownRightTurn, DownRightLeftFork, DownLeftTurn, Empty, UpRightDownSelfToggleableFork, FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, VerticalTrack, UpRightTurn, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty)
                row(Obstacle, VerticalTrack, Empty, Empty, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, VerticalTrack, Empty, Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard {
                row(DownTunnel(BROWN), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, DownTunnel(NAVY), Empty)
                row(Empty, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty, Empty)
                row(DownRightTurn, DownRightLeftFork, HorizontalTrack, DownLeftTurn, UpRightDownSelfToggleableFork, FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, VerticalTrack, Empty, UpRightTurn, UpLeftTurn, Empty, Empty, Empty)
                row(Obstacle, VerticalTrack, Empty, Empty, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, VerticalTrack, Empty, Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard {
                row(DownTunnel(BROWN), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, DownTunnel(NAVY), Empty)
                row(VerticalTrack, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty, Empty)
                row(VerticalTrack, Empty, Empty, Empty, UpRightDownSelfToggleableFork, FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, Empty, DownRightTurn, DownRightLeftFork, UpLeftTurn, Empty, Empty, Empty)
                row(Obstacle, Empty, VerticalTrack, UpRightTurn, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, DownRightTurn, UpLeftTurn, Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard {
                row(DownTunnel(BROWN), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, DownTunnel(NAVY), Empty)
                row(VerticalTrack, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty, Empty)
                row(VerticalTrack, Empty, Empty, Empty, UpRightDownSelfToggleableFork, FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, Empty, Empty, DownRightTurn, UpLeftTurn, Empty, Empty, Empty)
                row(Obstacle, Empty, Empty, UpRightDownFork, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, DownRightTurn, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard {
                row(DownTunnel(BROWN), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, DownTunnel(NAVY), Empty)
                row(VerticalTrack, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty, Empty)
                row(VerticalTrack, Empty, Empty, Empty, UpRightDownSelfToggleableFork, FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, Empty, DownRightTurn, DownRightLeftFork, UpLeftTurn, Empty, Empty, Empty)
                row(Obstacle, DownRightTurn, UpLeftTurn, UpRightTurn, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, VerticalTrack, Empty, Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard {
                row(DownTunnel(BROWN), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, DownTunnel(NAVY), Empty)
                row(VerticalTrack, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty, Empty)
                row(VerticalTrack, Empty, Empty, Empty, UpRightDownSelfToggleableFork, FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, DownRightTurn, HorizontalTrack, DownRightLeftFork, UpLeftTurn, Empty, Empty, Empty)
                row(Obstacle, VerticalTrack, Empty, UpRightTurn, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, VerticalTrack, Empty, Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard {
                row(DownTunnel(BROWN), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, DownTunnel(NAVY), Empty)
                row(VerticalTrack, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty, Empty)
                row(UpRightDownFork, DownLeftTurn, Empty, Empty, UpRightDownSelfToggleableFork, FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, VerticalTrack, Empty, DownRightTurn, UpLeftTurn, Empty, Empty, Empty)
                row(Obstacle, VerticalTrack, Empty, UpRightTurn, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, VerticalTrack, Empty, Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, UpLeftTurn, Empty, Empty, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard {
                row(DownTunnel(BROWN), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, DownTunnel(NAVY), Empty)
                row(Empty, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty, Empty)
                row(DownRightTurn, DownLeftTurn, Empty, Empty, UpRightDownSelfToggleableFork, FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, UpRightTurn, DownRightLeftFork, HorizontalTrack, UpLeftTurn, Empty, Empty, Empty)
                row(Obstacle, Empty, VerticalTrack, Empty, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, Empty, VerticalTrack, Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, UpLeftTurn, Empty, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard {
                row(DownTunnel(BROWN), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, DownTunnel(NAVY), Empty)
                row(VerticalTrack, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty, Empty)
                row(VerticalTrack, Empty, Empty, Empty, UpRightDownSelfToggleableFork, FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, Empty, Empty, DownRightTurn, UpLeftTurn, Empty, Empty, Empty)
                row(Obstacle, Empty, Empty, UpRightDownFork, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, Empty, DownRightTurn, UpLeftTurn, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, UpLeftTurn, Empty, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard {
                row(DownTunnel(BROWN), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, DownTunnel(NAVY), Empty)
                row(VerticalTrack, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty, Empty)
                row(VerticalTrack, Empty, Empty, Empty, UpRightDownSelfToggleableFork, FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, Empty, DownRightTurn, DownRightLeftFork, UpLeftTurn, Empty, Empty, Empty)
                row(Obstacle, Empty, VerticalTrack, UpRightTurn, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, Empty, VerticalTrack, Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, UpLeftTurn, Empty, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard {
                row(DownTunnel(BROWN), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, DownTunnel(NAVY), Empty)
                row(VerticalTrack, Empty, Empty, Empty, DownRightUpFork, UpLeftTurn, Empty, Empty)
                row(VerticalTrack, Empty, Empty, Empty, UpRightDownSelfToggleableFork, FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, Empty, Empty, DownRightTurn, UpLeftTurn, Empty, Empty, Empty)
                row(Obstacle, Empty, Empty, UpRightDownFork, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, Empty, Empty, VerticalTrack, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, UpLeftTurn, LeftTunnel(NAVY), Empty, Empty, Empty)
            },
            buildBoard {
                row(DownTunnel(BROWN), Empty, Empty, Empty, DownRightToggle(Color.PURPLE), DownLeftTurn, DownTunnel(NAVY), Empty)
                row(VerticalTrack, Empty, Empty, Empty, VerticalTrack, UpRightTurn, UpLeftTurn, Empty)
                row(VerticalTrack, Empty, Empty, Empty, UpRightDownSelfToggleableFork, FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(FixedVerticalTrack, Empty, Empty, DownRightTurn, UpLeftTurn, Empty, Empty, Empty)
                row(Obstacle, Empty, Empty, DownRightUpFork, LeftTunnel(BROWN), Empty, Empty, Empty)
                row(Empty, Empty, Empty, VerticalTrack, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, UpRightLeftFork, LeftTunnel(NAVY), Empty, Empty, Empty)
            }
        )
        val level6_9 = setOf(
            buildBoard {
                row(FixedVerticalTrack, Empty, Empty, Empty, Empty, Empty, Empty)
                row(UpRightTurn, HorizontalToggle(Color.PURPLE), DownLeftTurn, DownLeftRightToggleableFork(PINK), Empty, Empty, Empty)
                row(Empty, Empty, UpRightTurn, DownRightLeftFork, HorizontalBarrier(PINK, false), DownLeftRightSelfToggleableFork, EndingTrack)
                row(DownRightTurn, HorizontalToggle(PINK), DownLeftTurn, UpLeftRightToggleableFork(Color.PURPLE), DownLeftRightFork, UpLeftTurn, Empty)
                row(FixedVerticalTrack, Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, Empty, Empty)
            },
            buildBoard {
                row(FixedVerticalTrack, Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty)
                row(UpRightTurn, HorizontalToggle(Color.PURPLE), HorizontalTrack, DownLeftRightToggleableFork(PINK), UpLeftRightFork, UpLeftTurn, Empty)
                row(Empty, Empty, Empty, DownRightUpFork, HorizontalBarrier(PINK, false), DownLeftRightSelfToggleableFork, EndingTrack)
                row(DownRightTurn, HorizontalToggle(PINK), HorizontalTrack, UpLeftRightToggleableFork(Color.PURPLE), HorizontalTrack, UpLeftTurn, Empty)
                row(FixedVerticalTrack, Empty, Empty, Empty, Empty, Empty, Empty)
            }
        )
        val level6_9A = setOf(
            buildBoard {
                row(FixedVerticalTrack, Empty, DownRightTurn, DownRightLeftToggleableFork(PINK), DownLeftTurn, Empty)
                row(UpRightTurn, HorizontalTrack, UpRightLeftFork, UpLeftTurn, VerticalToggle(PINK), Empty)
                row(Empty, Obstacle, Empty, Obstacle, DownRightUpSelfToggleableFork, EndingTrack)
                row(DownRightTurn, DownLeftTurn, DownRightTurn, DownLeftTurn, VerticalToggle(Color.PURPLE), Empty)
                row(FixedVerticalTrack, UpRightTurn, UpRightLeftFork, UpLeftRightToggleableFork(Color.PURPLE), UpLeftTurn, Empty)
            }
        )
        val level6_9B = setOf(
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftRightFork, DownLeftTurn, Empty)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(Color.PURPLE), VerticalTrack, Empty)
                row(FixedHorizontalTrack, FixedHorizontalTrack, DownRightLeftFork, DownLeftUpSelfToggleableFork, DownRightUpFork, UpLeftTurn, Empty)
                row(Empty, Empty, UpRightTurn, UpLeftTurn, UpRightDownFork, DownLeftRightToggleableFork(Color.PURPLE), EndingTrack)
                row(Empty, Empty, FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), UpRightLeftFork, UpLeftTurn, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(Color.PURPLE), Empty, Empty)
                row(FixedHorizontalTrack, FixedHorizontalTrack, HorizontalTrack, DownLeftUpSelfToggleableFork, VerticalTrack, Empty, Empty)
                row(DownRightTurn, HorizontalTrack, HorizontalTrack, UpLeftTurn, UpRightTurn, DownLeftRightToggleableFork(Color.PURPLE), EndingTrack)
                row(UpRightTurn, HorizontalTrack, FixedHorizontalTrack, HorizontalBarrier(Color.PURPLE, false), HorizontalTrack, UpLeftTurn, Empty)
            }
        )
        val level6_9C = setOf(
            buildBoard {
                row(FixedHorizontalTrack, DownRightLeftFork, DownRightLeftSelfToggleableFork, DownLeftTurn, DownRightTurn, DownLeftTurn)
                row(Empty, UpRightTurn, UpLeftDownFork, UpRightTurn, DownLeftUpFork, VerticalToggle(Color.PURPLE))
                row(FixedHorizontalTrack, HorizontalTrack, UpLeftDownToggleableFork(Color.PURPLE), Empty, UpRightDownSelfToggleableFork, UpLeftTurn)
                row(Empty, Empty, VerticalTrack, DownRightTurn, DownLeftUpFork, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, UpLeftRightSelfToggleableFork, UpRightTurn, UpLeftRightToggleableFork(Color.PURPLE), EndingTrack)
            }
        )
        val level6_9D = setOf(
            buildBoard {
                row(Empty, DownTunnel(BROWN), Empty, Empty, Empty, Empty, Empty, Empty)
                row(Empty, DownRightUpToggleableFork(PINK), FixedDownLeftRightFork, FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, HorizontalToggle(Color.PURPLE), LeftTunnel(BROWN))
                row(Empty, UpRightDownToggleableFork(PINK), FixedUpLeftTurn, Empty, Empty, Empty, Empty, Empty)
                row(Empty, VerticalTrack, Empty, Empty, Empty, Empty, Empty, Empty)
                row(Empty, FixedUpRightDownFork, DownRightLeftFork, HorizontalTrack, DownRightLeftFork, DownRightLeftSelfToggleableFork, FixedHorizontalTrack, EndingTrack)
                row(Empty, DownRightTurn, UpRightLeftFork, HorizontalTrack, UpLeftTurn, VerticalTrack, Empty, Empty)
                row(Empty, DownRightUpToggleableFork(Color.PURPLE), FixedDownLeftTurn, Empty, Empty, VerticalTrack, Empty, Empty)
                row(Empty, UpRightDownToggleableFork(Color.PURPLE), FixedUpLeftRightFork, FixedHorizontalTrack, Empty, UpRightTurn, HorizontalToggle(PINK), LeftTunnel(NAVY))
                row(Empty, UpTunnel(NAVY), Empty, Empty, Empty, Empty, Empty, Empty)
            }
        )
        val level6_10 = setOf(
            buildBoard {
                row(Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, UpLeftRightFork, UpLeftToggle(Color.PURPLE), DownPlatform(1, true), Empty, Empty, Empty)
                row(Empty, UpRightTurn, DownRightLeftFork, HorizontalTrack, HorizontalStop(1), DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, UpLeftDownFork, Empty, Empty, UpRightDownSelfToggleableFork, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(Empty, Empty, UpRightTurn, HorizontalStop(2), HorizontalTrack, UpLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, UpPlatform(2, true), Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, UpLeftRightFork, UpLeftToggle(Color.PURPLE), DownPlatform(1, true), Empty, Empty, Empty)
                row(Empty, VerticalTrack, DownRightTurn, HorizontalTrack, HorizontalStop(1), DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, UpRightLeftFork, UpLeftDownFork, Empty, Empty, UpRightDownSelfToggleableFork, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(Empty, Empty, UpRightTurn, HorizontalStop(2), HorizontalTrack, UpLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, UpPlatform(2, true), Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, DownRightLeftFork, UpLeftRightFork, UpLeftToggle(Color.PURPLE), DownPlatform(1, true), Empty, Empty, Empty)
                row(Empty, VerticalTrack, Empty, DownRightTurn, HorizontalStop(1), DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, UpRightLeftFork, DownRightLeftFork, UpLeftTurn, Empty, UpRightDownSelfToggleableFork, HorizontalBarrier(Color.PURPLE, false), EndingTrack)
                row(Empty, Empty, UpRightTurn, HorizontalStop(2), HorizontalTrack, UpLeftTurn, Empty, Empty)
                row(Empty, Empty, Empty, UpPlatform(2, true), Empty, Empty, Empty, Empty)
            }
        )
        val level6_10A = setOf(
            buildBoard {
                row(Obstacle, DownRightTurn, DownLeftRightFork, DownRightLeftSelfToggleableFork, HorizontalTrack, DownLeftTurn, Empty)
                row(Obstacle, VerticalToggle(Color.PURPLE), VerticalTrack, VerticalBarrier(Color.PURPLE, false), Empty, VerticalStop(2), LeftPlatform(2, true))
                row(Obstacle, FixedVerticalTrack, VerticalTrack, FixedVerticalTrack, Empty, VerticalToggle(Color.PURPLE), Empty)
                row(RightPlatform(2, true), VerticalStop(2), VerticalTrack, VerticalToggle(Color.PURPLE), DownRightTurn, DownLeftUpFork, Empty)
                row(Obstacle, UpRightTurn, UpRightLeftFork, UpRightLeftFork, UpLeftRightFork, UpLeftRightSelfToggleableFork, EndingTrack)
            },
            buildBoard {
                row(Obstacle, DownRightTurn, DownLeftTurn, DownRightLeftSelfToggleableFork, HorizontalTrack, DownLeftTurn, Empty)
                row(Obstacle, VerticalToggle(Color.PURPLE), VerticalTrack, VerticalBarrier(Color.PURPLE, false), Empty, VerticalStop(2), LeftPlatform(2, true))
                row(Obstacle, FixedVerticalTrack, VerticalTrack, FixedVerticalTrack, Empty, VerticalToggle(Color.PURPLE), Empty)
                row(RightPlatform(2, true), VerticalStop(2), VerticalTrack, VerticalToggle(Color.PURPLE), DownRightTurn, DownLeftUpFork, Empty)
                row(Obstacle, UpRightTurn, UpRightLeftFork, HorizontalTrack, UpLeftRightFork, UpLeftRightSelfToggleableFork, EndingTrack)
            },
            buildBoard {
                row(Obstacle, DownRightTurn, HorizontalTrack, DownRightLeftSelfToggleableFork, DownLeftRightFork, DownLeftTurn, Empty)
                row(Obstacle, VerticalToggle(Color.PURPLE), Empty, VerticalBarrier(Color.PURPLE, false), VerticalTrack, VerticalStop(2), LeftPlatform(2, true))
                row(Obstacle, FixedVerticalTrack, Empty, FixedVerticalTrack, VerticalTrack, VerticalToggle(Color.PURPLE), Empty)
                row(RightPlatform(2, true), VerticalStop(2), Empty, VerticalToggle(Color.PURPLE), VerticalTrack, VerticalTrack, Empty)
                row(Obstacle, UpRightTurn, HorizontalTrack, UpRightLeftFork, UpRightLeftFork, UpLeftRightSelfToggleableFork, EndingTrack)
            },
            buildBoard {
                row(Obstacle, DownRightTurn, HorizontalTrack, DownRightLeftSelfToggleableFork, DownRightLeftFork, DownLeftTurn, Empty)
                row(Obstacle, VerticalToggle(Color.PURPLE), Empty, VerticalBarrier(Color.PURPLE, false), VerticalTrack, VerticalStop(2), LeftPlatform(2, true))
                row(Obstacle, FixedVerticalTrack, Empty, FixedVerticalTrack, VerticalTrack, VerticalToggle(Color.PURPLE), Empty)
                row(RightPlatform(2, true), VerticalStop(2), Empty, VerticalToggle(Color.PURPLE), VerticalTrack, VerticalTrack, Empty)
                row(Obstacle, UpRightTurn, HorizontalTrack, UpRightLeftFork, UpLeftRightFork, UpLeftRightSelfToggleableFork, EndingTrack)
            }
        )

        val solutions = mapOf(
            "6-1" to level6_1,
            "6-2" to level6_2,
            "6-2A" to level6_2A,
            "6-3" to level6_3,
            "6-3A" to level6_3A,
            "6-3B" to level6_3B,
            "6-4" to level6_4,
            "6-4A" to level6_4A,
            "6-4B" to level6_4B,
            "6-4C" to level6_4C,
            "6-5" to level6_5,
            "6-5A" to level6_5A,
            "6-6" to level6_6,
            "6-6A" to level6_6A,
            "6-7" to level6_7,
            "6-7A" to level6_7A,
            "6-8" to level6_8,
            "6-8A" to level6_8A,
            "6-8B" to level6_8B,
            "6-9" to level6_9,
            "6-9A" to level6_9A,
            "6-9B" to level6_9B,
            "6-9C" to level6_9C,
            "6-9D" to level6_9D,
            "6-10" to level6_10,
            "6-10A" to level6_10A,
        )
    }

    object World7 {
        val level7_1 = setOf(
            buildBoard {
                row(Empty, Empty, VerticalTrack, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, UpRightLeftFork, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, DownRightTurn, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, UpRightLeftFork, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, UpRightLeftFork, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, DownRightLeftFork, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, VerticalTrack, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, DownRightLeftFork, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, UpRightTurn, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, DownRightLeftFork, FixedHorizontalTrack, EndingTrack)
                row(Empty, Empty, UpLeftTurn, Empty, Empty)
            },
        )
        val level7_2 = setOf(
            buildBoard {
                row(FixedHorizontalTrack, DownLeftTurn, DownRightTurn, DownRightLeftFork, FixedHorizontalTrack, EndingTrack)
                row(Empty, UpRightTurn, UpLeftDownFork, VerticalTrack, Empty, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty)
            },
            buildBoard {
                row(FixedHorizontalTrack, DownLeftTurn, DownRightTurn, DownRightLeftFork, FixedHorizontalTrack, EndingTrack)
                row(Empty, UpRightTurn, UpLeftDownFork, UpRightTurn, Empty, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty)
            },
            buildBoard {
                row(FixedHorizontalTrack, DownLeftTurn, DownRightTurn, DownRightLeftFork, FixedHorizontalTrack, EndingTrack)
                row(Empty, UpRightTurn, UpLeftDownFork, UpLeftTurn, Empty, Empty)
                row(Empty, Empty, FixedVerticalTrack, Empty, Empty, Empty)
            },
        )
        val level7_3 = setOf(
            buildBoard {
                row(Empty, FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, HorizontalToggle(Color.BLUE))
                row(Empty, Empty, Empty, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalTrack, HorizontalBarrier(Color.BLUE, false), EndingTrack)
            },
        )
        val level7_3A = setOf(
            buildBoard {
                row(Empty, DownRightTurn, HorizontalTrack, FixedHorizontalTrack)
                row(Empty, DownRightUpFork, DownLeftTurn, Empty)
                row(HorizontalToggle(Color.BLUE), UpLeftDownFork, UpRightBarrier(Color.BLUE, false), EndingTrack)
                row(DownRightTurn, UpLeftTurn, DownRightTurn, FixedHorizontalTrack)
                row(UpRightTurn, HorizontalTrack, UpLeftRightFork, FixedHorizontalTrack)
            },
            buildBoard {
                row(Empty, DownRightTurn, DownLeftRightFork, FixedHorizontalTrack)
                row(Empty, VerticalTrack, VerticalTrack, Empty)
                row(HorizontalToggle(Color.BLUE), UpLeftDownFork, UpRightBarrier(Color.BLUE, false), EndingTrack)
                row(DownRightTurn, UpLeftTurn, DownRightTurn, FixedHorizontalTrack)
                row(UpRightTurn, HorizontalTrack, UpLeftRightFork, FixedHorizontalTrack)
            },
        )
        val level7_3B = setOf(
            buildBoard {
                row(FixedVerticalTrack, DownRightTurn, DownLeftTurn, Empty, FixedVerticalTrack, Empty)
                row(UpRightTurn, UpLeftTurn, DownRightUpFork, HorizontalTrack, UpLeftTurn, Empty)
                row(Empty, Empty, VerticalBarrier(Color.BLUE, false), Empty, Empty, Empty)
                row(DownRightToggle(Color.BLUE), DownLeftRightFork, DownLeftUpFork, Obstacle, Obstacle, Obstacle)
                row(UpRightTurn, UpLeftTurn, UpRightTurn, FixedHorizontalTrack, HorizontalBarrier(Color.BLUE, true), EndingTrack)
            },
            buildBoard {
                row(FixedVerticalTrack, DownRightTurn, HorizontalTrack, DownLeftTurn, FixedVerticalTrack, Empty)
                row(UpRightTurn, UpLeftTurn, DownRightTurn, UpLeftRightFork, UpLeftTurn, Empty)
                row(Empty, Empty, VerticalBarrier(Color.BLUE, false), Empty, Empty, Empty)
                row(DownRightToggle(Color.BLUE), DownLeftRightFork, DownLeftUpFork, Obstacle, Obstacle, Obstacle)
                row(UpRightTurn, UpLeftTurn, UpRightTurn, FixedHorizontalTrack, HorizontalBarrier(Color.BLUE, true), EndingTrack)
            },
        )
        val level7_4 = setOf(
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, DownLeftUpToggleableFork(LIGHT_BLUE), UpRightTurn, HorizontalTrack, EndingTrack)
                row(Empty, Empty, Empty, UpRightDownFork, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalToggle(LIGHT_BLUE), UpRightTurn, UpLeftTurn, Empty, Empty)
            },
            buildBoard {
                row(Empty, Empty, Empty, DownRightTurn, HorizontalTrack, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, FixedHorizontalTrack, FixedHorizontalTrack, DownLeftUpToggleableFork(LIGHT_BLUE), Empty, UpRightTurn, EndingTrack)
                row(Empty, Empty, Empty, UpRightDownFork, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, HorizontalTrack, HorizontalToggle(LIGHT_BLUE), UpRightTurn, UpLeftTurn, Empty, Empty)
            },
        )
        val level7_4A = setOf(
            buildBoard {
                row(DownRightTurn, HorizontalTrack, DownLeftTurn, Empty, Empty, Empty, Empty)
                row(UpRightTurn, DownLeftRightToggleableFork(LIGHT_BLUE), UpRightLeftFork, HorizontalTrack, HorizontalTrack, FixedHorizontalTrack, EndingTrack)
                row(Empty, FixedVerticalTrack, Empty, VerticalToggle(LIGHT_BLUE), Empty, Empty, Empty)
                row(Empty, FixedVerticalTrack, Empty, VerticalTrack, Empty, Empty, Empty)
                row(Empty, FixedVerticalTrack, Empty, FixedVerticalTrack, Empty, Empty, Empty)
            },
        )
        val level7_4B = setOf(
            buildBoard {
                row(Empty, DownRightTurn, DownLeftRightFork, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, DownLeftUpFork, VerticalTrack, UpRightTurn, FixedHorizontalTrack)
                row(Empty, DownRightUpSelfToggleableFork, UpLeftTurn, Empty, Empty)
                row(Empty, FixedVerticalTrack, Obstacle, Empty, Empty)
                row(Empty, UpRightTurn, HorizontalTrack, FixedHorizontalTrack, EndingTrack)
            },
            buildBoard {
                row(Empty, DownRightTurn, HorizontalTrack, DownLeftTurn, Empty)
                row(FixedHorizontalTrack, DownLeftUpFork, Empty, UpRightDownFork, FixedHorizontalTrack)
                row(Empty, DownRightUpSelfToggleableFork, HorizontalTrack, UpLeftTurn, Empty)
                row(Empty, FixedVerticalTrack, Obstacle, Empty, Empty)
                row(Empty, UpRightTurn, HorizontalTrack, FixedHorizontalTrack, EndingTrack)
            },
            buildBoard {
                row(Empty, DownRightTurn, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, DownLeftUpFork, UpRightDownFork, HorizontalTrack, FixedHorizontalTrack)
                row(Empty, DownRightUpSelfToggleableFork, UpLeftTurn, Empty, Empty)
                row(Empty, FixedVerticalTrack, Obstacle, Empty, Empty)
                row(Empty, UpRightTurn, HorizontalTrack, FixedHorizontalTrack, EndingTrack)
            },
            buildBoard {
                row(Empty, DownRightTurn, DownLeftTurn, Empty, Empty)
                row(FixedHorizontalTrack, DownLeftUpFork, UpRightTurn, DownLeftRightFork, FixedHorizontalTrack)
                row(Empty, DownRightUpSelfToggleableFork, HorizontalTrack, UpLeftTurn, Empty)
                row(Empty, FixedVerticalTrack, Obstacle, Empty, Empty)
                row(Empty, UpRightTurn, HorizontalTrack, FixedHorizontalTrack, EndingTrack)
            },
        )
        val level7_5 = setOf(
            buildBoard {
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, DownRightTurn, HorizontalTrack, HorizontalTrack, FixedHorizontalTrack, EndingTrack)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpLeftRightToggleableFork(LIGHT_BLUE), UpLeftRightFork, HorizontalTrack, DownLeftTurn, DownRightTurn, DownLeftTurn)
                row(Empty, Empty, Empty, Empty, VerticalToggle(LIGHT_BLUE), VerticalTrack, VerticalToggle(ORANGE), FixedVerticalTrack)
                row(FixedHorizontalTrack, FixedDownRightLeftFork, DownLeftRightToggleableFork(ORANGE), HorizontalTrack, UpRightLeftFork, UpLeftRightFork, UpLeftTurn, Empty)
                row(Empty, FixedUpRightTurn, FixedUpLeftTurn, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, DownRightTurn, HorizontalTrack, HorizontalTrack, FixedHorizontalTrack, EndingTrack)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpLeftRightToggleableFork(LIGHT_BLUE), UpLeftDownFork, DownRightTurn, DownLeftTurn, DownRightTurn, DownLeftTurn)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(LIGHT_BLUE), VerticalTrack, VerticalToggle(ORANGE), FixedVerticalTrack)
                row(FixedHorizontalTrack, FixedDownRightLeftFork, DownLeftRightToggleableFork(ORANGE), UpRightLeftFork, UpLeftRightFork, UpLeftTurn, Empty, Empty)
                row(Empty, FixedUpRightTurn, FixedUpLeftTurn, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, DownRightTurn, HorizontalTrack, HorizontalTrack, FixedHorizontalTrack, EndingTrack)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpLeftRightToggleableFork(LIGHT_BLUE), UpLeftDownFork, DownRightTurn, DownRightLeftFork, DownLeftRightFork, DownLeftTurn)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(LIGHT_BLUE), VerticalTrack, VerticalToggle(ORANGE), FixedVerticalTrack)
                row(FixedHorizontalTrack, FixedDownRightLeftFork, DownLeftRightToggleableFork(ORANGE), UpLeftTurn, UpRightTurn, UpLeftTurn, Empty, Empty)
                row(Empty, FixedUpRightTurn, FixedUpLeftTurn, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, Empty, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpLeftRightToggleableFork(LIGHT_BLUE), DownRightLeftFork, DownRightLeftFork, UpLeftRightFork, DownLeftRightFork, DownLeftTurn)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(LIGHT_BLUE), Empty, VerticalToggle(ORANGE), FixedVerticalTrack)
                row(FixedHorizontalTrack, FixedDownRightLeftFork, DownLeftRightToggleableFork(ORANGE), UpLeftTurn, UpRightTurn, DownLeftTurn, VerticalTrack, Empty)
                row(Empty, FixedUpRightTurn, FixedUpLeftTurn, Empty, Empty, UpRightTurn, UpLeftTurn, Empty)
            },
            buildBoard {
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, Empty, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpLeftRightToggleableFork(LIGHT_BLUE), DownRightLeftFork, DownRightLeftFork, UpLeftRightFork, HorizontalTrack, DownLeftTurn)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(LIGHT_BLUE), Empty, VerticalToggle(ORANGE), FixedVerticalTrack)
                row(FixedHorizontalTrack, FixedDownRightLeftFork, DownLeftRightToggleableFork(ORANGE), UpLeftTurn, UpRightTurn, DownLeftTurn, VerticalTrack, Empty)
                row(Empty, FixedUpRightTurn, FixedUpLeftTurn, Empty, Empty, UpRightTurn, UpLeftTurn, Empty)
            },
            buildBoard {
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, Empty, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpLeftRightToggleableFork(LIGHT_BLUE), DownLeftTurn, DownRightTurn, UpLeftRightFork, HorizontalTrack, DownLeftTurn)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(LIGHT_BLUE), Empty, VerticalToggle(ORANGE), FixedVerticalTrack)
                row(FixedHorizontalTrack, FixedDownRightLeftFork, DownLeftRightToggleableFork(ORANGE), DownLeftUpFork,
                    UpRightDownFork, HorizontalTrack, UpLeftTurn, Empty)
                row(Empty, FixedUpRightTurn, FixedUpLeftTurn, UpRightTurn, UpLeftTurn, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, DownRightTurn, HorizontalTrack, HorizontalTrack, FixedHorizontalTrack, EndingTrack)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpLeftRightToggleableFork(LIGHT_BLUE), UpLeftDownFork, DownRightTurn, HorizontalTrack, DownLeftRightFork, DownLeftTurn)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(LIGHT_BLUE), Empty, VerticalToggle(ORANGE), FixedVerticalTrack)
                row(FixedHorizontalTrack, FixedDownRightLeftFork, DownLeftRightToggleableFork(ORANGE), UpLeftTurn, UpRightTurn, HorizontalTrack, UpLeftTurn, Empty)
                row(Empty, FixedUpRightTurn, FixedUpLeftTurn, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, DownRightTurn, HorizontalTrack, HorizontalTrack, FixedHorizontalTrack, EndingTrack)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpLeftRightToggleableFork(LIGHT_BLUE), UpLeftDownFork, DownRightTurn, HorizontalTrack, HorizontalTrack, DownLeftTurn)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(LIGHT_BLUE), Empty, VerticalToggle(ORANGE), FixedVerticalTrack)
                row(FixedHorizontalTrack, FixedDownRightLeftFork, DownLeftRightToggleableFork(ORANGE), UpLeftTurn, UpRightTurn, HorizontalTrack, UpLeftTurn, Empty)
                row(Empty, FixedUpRightTurn, FixedUpLeftTurn, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, Empty, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpLeftRightToggleableFork(LIGHT_BLUE), DownRightLeftFork, DownRightLeftFork, UpLeftRightFork, DownLeftRightFork, DownLeftTurn)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(LIGHT_BLUE), Empty, VerticalToggle(ORANGE), FixedVerticalTrack)
                row(FixedHorizontalTrack, FixedDownRightLeftFork, DownLeftRightToggleableFork(ORANGE), UpLeftTurn, UpRightTurn, HorizontalTrack, UpLeftTurn, Empty)
                row(Empty, FixedUpRightTurn, FixedUpLeftTurn, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, Empty, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpLeftRightToggleableFork(LIGHT_BLUE), HorizontalTrack, DownRightLeftFork, UpLeftRightFork, HorizontalTrack, DownLeftTurn)
                row(Empty, Empty, Empty, Empty, VerticalToggle(LIGHT_BLUE), Empty, VerticalToggle(ORANGE), FixedVerticalTrack)
                row(FixedHorizontalTrack, FixedDownRightLeftFork, DownLeftRightToggleableFork(ORANGE), DownLeftTurn, UpRightDownFork, HorizontalTrack, UpLeftTurn, Empty)
                row(Empty, FixedUpRightTurn, FixedUpLeftTurn, UpRightTurn, UpLeftTurn, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, Empty, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpLeftRightToggleableFork(LIGHT_BLUE), DownRightLeftFork, DownRightLeftFork, UpLeftRightFork, HorizontalTrack, DownLeftTurn)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(LIGHT_BLUE), Empty, VerticalToggle(ORANGE), FixedVerticalTrack)
                row(FixedHorizontalTrack, FixedDownRightLeftFork, DownLeftRightToggleableFork(ORANGE), UpLeftTurn, UpRightTurn, HorizontalTrack, UpLeftTurn, Empty)
                row(Empty, FixedUpRightTurn, FixedUpLeftTurn, Empty, Empty, Empty, Empty, Empty)
            },
            buildBoard {
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, Empty, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpLeftRightToggleableFork(LIGHT_BLUE), HorizontalTrack, DownRightLeftFork, UpLeftRightFork, HorizontalTrack, DownLeftTurn)
                row(Empty, Empty, Empty, Empty, VerticalToggle(LIGHT_BLUE), Empty, VerticalToggle(ORANGE), FixedVerticalTrack)
                row(FixedHorizontalTrack, FixedDownRightLeftFork, DownLeftRightToggleableFork(ORANGE), DownRightLeftFork, UpLeftTurn, DownRightTurn, UpLeftTurn, Empty)
                row(Empty, FixedUpRightTurn, FixedUpLeftTurn, UpRightTurn, HorizontalTrack, UpLeftTurn, Empty, Empty)
            },
            buildBoard {
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, Empty, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpLeftRightToggleableFork(LIGHT_BLUE), HorizontalTrack, DownRightLeftFork, UpLeftRightFork, HorizontalTrack, DownLeftTurn)
                row(Empty, Empty, Empty, Empty, VerticalToggle(LIGHT_BLUE), Empty, VerticalToggle(ORANGE), FixedVerticalTrack)
                row(FixedHorizontalTrack, FixedDownRightLeftFork, DownLeftRightToggleableFork(ORANGE), DownRightLeftFork, UpLeftTurn, Empty, VerticalTrack, Empty)
                row(Empty, FixedUpRightTurn, FixedUpLeftTurn, UpRightTurn, HorizontalTrack, HorizontalTrack, UpLeftTurn, Empty)
            },
            buildBoard {
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, Empty, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpLeftRightToggleableFork(LIGHT_BLUE), DownRightLeftFork, DownRightLeftFork, UpLeftRightFork, DownLeftRightFork, DownLeftTurn)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(LIGHT_BLUE), Empty, VerticalToggle(ORANGE), FixedVerticalTrack)
                row(FixedHorizontalTrack, FixedDownRightLeftFork, DownLeftRightToggleableFork(ORANGE), UpLeftTurn, VerticalTrack, DownRightTurn, UpLeftTurn, Empty)
                row(Empty, FixedUpRightTurn, FixedUpLeftTurn, Empty, UpRightTurn, UpLeftTurn, Empty, Empty)
            },
            buildBoard {
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, Empty, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpLeftRightToggleableFork(LIGHT_BLUE), DownRightLeftFork, DownRightLeftFork, UpLeftRightFork, HorizontalTrack, DownLeftTurn)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(LIGHT_BLUE), Empty, VerticalToggle(ORANGE), FixedVerticalTrack)
                row(FixedHorizontalTrack, FixedDownRightLeftFork, DownLeftRightToggleableFork(ORANGE), UpLeftTurn, VerticalTrack, DownRightTurn, UpLeftTurn, Empty)
                row(Empty, FixedUpRightTurn, FixedUpLeftTurn, Empty, UpRightTurn, UpLeftTurn, Empty, Empty)
            },
            buildBoard {
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, Empty, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpLeftRightToggleableFork(LIGHT_BLUE), DownRightLeftFork, DownRightLeftFork, UpLeftRightFork, DownLeftRightFork, DownLeftTurn)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(LIGHT_BLUE), Empty, VerticalToggle(ORANGE), FixedVerticalTrack)
                row(FixedHorizontalTrack, FixedDownRightLeftFork, DownLeftRightToggleableFork(ORANGE), UpLeftTurn, VerticalTrack, Empty, VerticalTrack, Empty)
                row(Empty, FixedUpRightTurn, FixedUpLeftTurn, Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, Empty)
            },
            buildBoard {
                row(Empty, FixedDownRightTurn, FixedDownLeftTurn, Empty, Empty, DownRightTurn, FixedHorizontalTrack, EndingTrack)
                row(FixedHorizontalTrack, FixedUpRightLeftFork, UpLeftRightToggleableFork(LIGHT_BLUE), DownRightLeftFork, DownRightLeftFork, UpLeftRightFork, HorizontalTrack, DownLeftTurn)
                row(Empty, Empty, Empty, VerticalTrack, VerticalToggle(LIGHT_BLUE), Empty, VerticalToggle(ORANGE), FixedVerticalTrack)
                row(FixedHorizontalTrack, FixedDownRightLeftFork, DownLeftRightToggleableFork(ORANGE), UpLeftTurn, VerticalTrack, Empty, VerticalTrack, Empty)
                row(Empty, FixedUpRightTurn, FixedUpLeftTurn, Empty, UpRightTurn, HorizontalTrack, UpLeftTurn, Empty)
            },
        )
//        val level7_5A = setOf(
//            buildBoard {
//                row(Empty, Empty, Empty, Empty, Empty, Empty, Empty, Empty)
//                row(Empty, FixedDownRightTurn, UpRightLeftToggleableFork(LIGHT_BLUE), FixedHorizontalTrack, FixedDownRightLeftFork, FixedDownLeftTurn, Empty, Empty)
//                row(Empty, FixedVerticalTrack, DownRightTurn, HorizontalTrack, UpLeftDownFork, DownRightUpToggleableFork(LIGHT_BLUE), DownLeftTurn, Empty)
//                row(Empty, FixedVerticalTrack, VerticalTrack, FixedHorizontalTrack, DownLeftUpFork, FixedVerticalTrack, UpRightTurn, Empty)
//                row(Empty, UpLeftDownToggleableFork(LIGHT_BLUE), UpRightTurn, HorizontalTrack, UpLeftTurn, FixedDownLeftUpFork, UpRightTurn, EndingTrack)
//                row(Empty, FixedUpRightTurn, FixedUpLeftRightFork, FixedHorizontalTrack, DownLeftRightToggleableFork(LIGHT_BLUE), FixedUpLeftTurn, Empty, Empty)
//                row(Empty, Empty, Empty, DownRightTurn, DownLeftTurn, DownRightTurn, DownLeftTurn, Empty)
//                row(Empty, Empty, FixedHorizontalTrack, UpLeftTurn, UpRightTurn, UpLeftRightFork, HorizontalToggle(LIGHT_BLUE), Empty)
//            },
//        )

        val solutions = mapOf(
            "7-1" to level7_1,
            "7-2" to level7_2,
            "7-3" to level7_3,
            "7-3A" to level7_3A,
            "7-3B" to level7_3B,
            "7-4" to level7_4,
            "7-4A" to level7_4A,
            "7-4B" to level7_4B,
            "7-5" to level7_5,
//            "7-5A" to level7_5A,
        )
    }

    val solutions = World1.solutions +
            World2.solutions +
            World3.solutions +
            World4.solutions +
            World5.solutions +
            World6.solutions +
            World7.solutions
}