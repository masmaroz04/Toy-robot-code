public class Table {
    private int width;
    private int height;

    public Table(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public boolean isValid(Position position) {
        return position != null
                && position.getX() >= 0
                && position.getX() < width
                && position.getY() >= 0
                && position.getY() < height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }
}
