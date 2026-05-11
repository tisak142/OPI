package Beans;

import java.util.ResourceBundle;
import java.text.MessageFormat;

public class Main {
    public static void main(String[] args) {
        ResourceBundle messages = ResourceBundle.getBundle("Beans.messages");

        System.out.println(messages.getString("app.title"));
        System.out.println(messages.getString("app.version"));

        // Demo: check if point hits the area
        Point point = new Point(1.0, 1.0, 2.0);
        boolean hit = AreaCheckerBean.isHit(point);
        String resultKey = hit ? "result.hit" : "result.miss";
        String result = messages.getString(resultKey);
        String message = MessageFormat.format(
            messages.getString(hit ? "point.hit" : "point.miss"),
            point.getX(), point.getY(), point.getR()
        );
        System.out.println(message);
    }
}
