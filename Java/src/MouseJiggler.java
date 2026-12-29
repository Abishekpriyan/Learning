import java.awt.AWTException;
import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.Robot;

public class MouseJiggler {

    public static void main(String[] args) {
        try {
            Robot robot = new Robot();

            while (true) {
                // Get current mouse position
                Point currentPos = MouseInfo.getPointerInfo().getLocation();
                int x = currentPos.x;
                int y = currentPos.y;

                // Move left by 1 pixel
                robot.mouseMove(x - 1, y);
                Thread.sleep(500); // wait 500ms

                // Move right by 1 pixel (back to original + 1)
                robot.mouseMove(x, y);
                Thread.sleep(500); // wait 500ms
            }

        } catch (AWTException e) {
            System.err.println("Robot class failed to initialize: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("Thread was interrupted: " + e.getMessage());
        }
    }
}