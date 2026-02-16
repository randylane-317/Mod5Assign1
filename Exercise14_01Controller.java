import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.File;
import java.net.URL;

public class Exercise14_01Controller {
    @FXML
    private ImageView flag1View;
    @FXML
    private ImageView flag2View;
    @FXML
    private ImageView flag6View;
    @FXML
    private ImageView flag7View;

    @FXML
    private void initialize() {
        flag1View.setImage(loadImage("Images/flag1.gif"));
        flag2View.setImage(loadImage("Images/flag2.gif"));
        flag6View.setImage(loadImage("Images/flag6.gif"));
        flag7View.setImage(loadImage("Images/flag7.gif"));
    }

    private Image loadImage(String path) {
        URL resource = getClass().getResource("/" + path);
        if (resource != null) {
            return new Image(resource.toExternalForm());
        }

        File localFile = new File(path);
        if (localFile.exists()) {
            return new Image(localFile.toURI().toString());
        }

        throw new IllegalArgumentException("Missing image: " + path);
    }
}
