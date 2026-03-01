public class Robot {
    private Position position;
    private Direction direction;

    public Robot() {
    }

    public boolean isPlaced() {
        return position != null && direction != null;
    }

    public void place(Position position, Direction direction) {
        this.position = position;
        this.direction = direction;
    }

    public void rotateLeft() {
        direction = direction.left();
    }

    public void rotateRight() {
        direction = direction.right();
    }

    public Position nextPosition() {
        int x = position.getX();
        int y = position.getY();

        return switch (direction) {
            case NORTH -> new Position(x, y + 1);
            case EAST -> new Position(x + 1, y);
            case SOUTH -> new Position(x, y - 1);
            case WEST -> new Position(x - 1, y);
        };
    }

    public void moveTo(Position nextPosition) {
        position = nextPosition;
    }

    public String report() {
        return position.getX() + "," + position.getY() + "," + direction;
    }

    public Position getPosition() {
        return position;
    }

    public Direction getDirection() {
        return direction;
    }
}
