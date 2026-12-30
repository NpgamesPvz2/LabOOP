package hust.soict.it1.javafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.control.RadioButton;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;

public class PainterController {

    @FXML
    private Pane drawingAreaPane;
    @FXML
    private RadioButton penButton;
    @FXML
    private RadioButton eraserButton;

    @FXML
    void clearButtonPressed(ActionEvent event) {
    	drawingAreaPane.getChildren().clear();
    }

    @FXML
    void drawingAreaMouseDragged(MouseEvent event) {
    	Circle newCircle = null;
    	if (penButton.isSelected()==true) {
    		newCircle = new Circle(event.getX(),event.getY(),4,Color.BLACK);
    	}
    	else if (eraserButton.isSelected()==true){
    		newCircle = new Circle(event.getX(),event.getY(),4,Color.WHITE);
    	}
    	if (newCircle!=null) {
    		newCircle.setMouseTransparent(true);
    		drawingAreaPane.getChildren().add(newCircle);
    	}
    }

}
