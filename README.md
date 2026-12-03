# Solver for the game Railbound by Afterburn

It can solve all levels in worlds 1-6. The remaining levels are in progress.

The solver supports World 7 trolley rules on custom boards. To define a trolley, use `Car(number, position, isTrolley = true)` with an ID distinct from the other vehicles on the board. Only numbered carriages must couple to the locomotive.

There's a simple UI written in Jetpack Compose for Desktop to visualize the solutions.

<img width="1388" alt="Screenshot 2025-03-01 at 17 54 38" src="https://github.com/user-attachments/assets/996a6a9a-3287-4c99-ba44-b64913509828" />
