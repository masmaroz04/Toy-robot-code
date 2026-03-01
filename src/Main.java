import java.util.Scanner;

import static constant.ConstantToyRobotApp.TABLE_HEIGHT;
import static constant.ConstantToyRobotApp.TABLE_WIDTH;

public class Main {

    public static void main(String[] args) {
        // Create table size (5*5)
        Table table = new Table(TABLE_WIDTH, TABLE_HEIGHT);
        // Create Robot
        Robot robot = new Robot();
        // App toy robot
        ToyRobotApp app = new ToyRobotApp(table, robot);

        try (Scanner scanner = new Scanner(System.in)) {
            while (scanner.hasNextLine()) {
                app.handleLine(scanner.nextLine());
            }
        }
    }
}
