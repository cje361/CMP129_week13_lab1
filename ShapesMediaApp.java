import java.io.File;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Glow;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class ShapesMediaApp extends Application {
    @Override
    public void start(Stage stage) {
    Circle circle = new Circle(50, Color.ORANGE);   
    Rectangle rectangle = new Rectangle(140, 90, Color.CORNFLOWERBLUE);
    Polygon triangle = new Polygon(60.0, 0.0, 120.0, 100.0, 0.0, 100.0);
    triangle.setFill(Color.MEDIUMSEAGREEN);
    
    Glow glow = new Glow();
    DropShadow shadow = new DropShadow();
    circle.setEffect(glow);
    rectangle.setEffect(shadow);

    Button glowbutton = new Button("Toggle Glow");
    glowbutton.setOnAction(event -> {
        if (circle.getEffect() == null) {
            circle.setEffect(glow);
        } else {
            circle.setEffect(null);
        }
    });

    Button shadowButton = new Button("Toggle Shadow");
        shadowButton.setOnAction(event -> {
            if (rectangle.getEffect() == null) {
                rectangle.setEffect(shadow);
            } else {
                rectangle.setEffect(null);
            }
        });

    Slider sizeSlider = new Slider(20, 80, 50);
    sizeSlider.valueProperty().addListener((obs, oldValue, newValue) ->
    circle.setRadius(newValue.doubleValue()));

    


    Scene scene = new Scene(root, 600, 400);
    stage.setTitle("Shapes and Media");
    stage.setScene(scene);
    stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}