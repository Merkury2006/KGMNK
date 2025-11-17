package vsu.cs.kgtasklect1;

import javafx.geometry.Point2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

import java.util.ArrayList;
import java.util.List;

public class MainService {
    private final List<Point2D> listPoints;
    private Canvas canvas;
    private GraphicsContext graphicsContext;

    public MainService() {
        this.listPoints = new ArrayList<>();
    }

    public void setCanvas(Canvas canvas) {
        this.canvas = canvas;
        this.graphicsContext = canvas.getGraphicsContext2D();
    }

    public void handleMouseClick(Point2D point) {
        listPoints.add(point);
        redrawAll();
    }

    private void redrawAll() {
        graphicsContext.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        for (Point2D point: listPoints) {
            graphicsContext.fillOval(point.getX(), point.getY(), 2, 2);
        }
       drawLine();
    }

    private void drawLine() {
        if (listPoints.size() < 2) {
            return;
        }

        Vector2d vectorKandB = Gradient.getVectorOfKandB(listPoints);
        double k = vectorKandB.getX();
        double b = vectorKandB.getY();

        double x1 = 0;
        double y1 = canvas.getHeight() - (k * x1 + b);
        double x2 = canvas.getWidth() - 1;
        double y2 = canvas.getHeight() - (k * x2 + b);

        graphicsContext.strokeLine(x1, y1, x2, y2);
    }
}
