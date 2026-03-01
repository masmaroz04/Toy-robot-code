# Toy Robot App

Toy Robot App is a Java console application that simulates a robot moving on a `5x5` tabletop.

The application reads commands from standard input and ignores all commands until it receives a valid `PLACE` command.

## Project Structure

- `src/Main.java` application entry point
- `src/ToyRobotApp.java` command parsing and command handling
- `src/Robot.java` robot movement, rotation, and reporting logic
- `src/Table.java` tabletop boundary validation
- `src/constant/ConstantToyRobotApp.java` table size and command constants

## Supported Commands

- `PLACE X,Y,F`
- `MOVE`
- `LEFT`
- `RIGHT`
- `REPORT`

Supported facing directions:

- `NORTH`
- `EAST`
- `SOUTH`
- `WEST`

## Compile

From the project root, run:

```powershell
javac -d out\manual src\constant\ConstantToyRobotApp.java src\*.java
```

## Run

Run interactively:

```powershell
java -cp out\manual Main
```

## Example Inputs

Example 1:

```text
PLACE 0,0,NORTH
MOVE
REPORT
```

Expected output:

```text
0,1,NORTH
```

Example 2:

```text
PLACE 0,0,NORTH
LEFT
REPORT
```

Expected output:

```text
0,0,WEST
```

Example 3:

```text
PLACE 1,2,EAST
MOVE
MOVE
LEFT
MOVE
REPORT
```

Expected output:

```text
3,3,NORTH
```
