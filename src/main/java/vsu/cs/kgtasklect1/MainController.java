package vsu.cs.kgtasklect1;

import javafx.fxml.FXML;
import javafx.geometry.Point2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.Pane;


public class MainController {
    @FXML
    private Canvas canvas;

    @FXML
    private Pane canvasContainer;

    private final MainService service;

    public MainController(MainService mainService) {
        service = mainService;
    }

    @FXML
    private void initialize() {
        canvas.widthProperty().bind(canvasContainer.widthProperty());
        canvas.heightProperty().bind(canvasContainer.heightProperty());

        service.setCanvas(canvas);
        canvas.setOnMouseClicked(event ->  service.handleMouseClick(new Point2D(event.getX(), event.getY())));
    }
}
