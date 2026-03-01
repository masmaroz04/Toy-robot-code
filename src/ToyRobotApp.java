import static constant.ConstantToyRobotApp.*;

public class ToyRobotApp {

    private Table table;
    private Robot robot;


    public ToyRobotApp(Table table, Robot robot) {
        this.table = table;
        this.robot = robot;
    }

    public void handleLine(String input) {
        if (input == null) {
            return;
        }

        // Check place command
        String upper = input.toUpperCase();
        if (isPlaceCommand(upper)) {
            placeRobot(upper);
        }

        if (!robot.isPlaced()) {
            return;
        }

        switch (upper) {
            case MOVE -> moveRobot();
            case LEFT -> robot.rotateLeft();
            case RIGHT -> robot.rotateRight();
            case REPORT -> System.out.println(robot.report());
            default -> {
                // Ignore unknown commands.
            }
        }
    }

    private boolean isPlaceCommand(String line) {
        return line.startsWith(PLACE_PREFIX);
    }

    private void placeRobot(String line) {

        int firstSpaceIndex = line.indexOf(' ');
        if (firstSpaceIndex < 0) {
            return;
        }

        String[] parts = line.substring(firstSpaceIndex + 1).trim().split(",");
        if (parts.length != 3) {
            return;
        }

        Integer x = parseInt(parts[0].trim());
        Integer y = parseInt(parts[1].trim());
        Direction direction = parseDirection(parts[2].trim());

        if (x == null || y == null || direction == null) {
            return;
        }

        Position position = new Position(x, y);
        if (table.isValid(position)) {
            robot.place(position, direction);
        }


    }

    private void moveRobot() {
        Position nextPosition = robot.nextPosition();
        if (table.isValid(nextPosition)) {
            robot.moveTo(nextPosition);
        }
    }

    private Integer parseInt(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Direction parseDirection(String value) {
        try {
            return Direction.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

}
