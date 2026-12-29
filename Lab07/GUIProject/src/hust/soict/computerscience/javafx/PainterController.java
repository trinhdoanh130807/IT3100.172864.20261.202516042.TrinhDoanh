package hust.soict.computerscience.javafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class PainterController {

    @FXML
    private Pane drawingAreaPane;

    @FXML
    private RadioButton rbPen;

    @FXML
    private RadioButton rbEraser;

    @FXML
    private ToggleGroup toolToggleGroup;

    @FXML
    public void initialize() {
        Rectangle clip = new Rectangle();
        clip.widthProperty().bind(drawingAreaPane.widthProperty());
        clip.heightProperty().bind(drawingAreaPane.heightProperty());
        drawingAreaPane.setClip(clip);
    }

    @FXML
    void clearButtonPressed(ActionEvent event) {
        drawingAreaPane.getChildren().clear();
    }

    @FXML
    void drawingAreaMouseDragged(MouseEvent event) {
        if (rbEraser.isSelected()) {
            Circle eraserCircle = new Circle(event.getX(), event.getY(), 10, Color.WHITE);
            drawingAreaPane.getChildren().add(eraserCircle);
        } else {
            Circle newCircle = new Circle(event.getX(), event.getY(), 4, Color.BLACK);
            drawingAreaPane.getChildren().add(newCircle);
        }
    }
}
