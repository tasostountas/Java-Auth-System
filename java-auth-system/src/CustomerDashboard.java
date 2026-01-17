import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CustomerDashboard {

    public void showCustomerDashboard(VBox root, Stage stage, Menu menuInstance) {

        root.getChildren().clear();

        Image logo = null;
        try{
            logo = new Image(getClass().getResourceAsStream("/assets/logo.png"));
        }catch (Exception e){
            System.out.println("Logo no found");
        }


        ImageView logoView = new ImageView(logo);
        logoView.setFitWidth(100);
        logoView.setPreserveRatio(true);

        Label title = new Label("Customer Dashboard");
        title.getStyleClass().add("title-label");

        Button reportsBtn = new Button("View Reports");
        reportsBtn.getStyleClass().add("primary-btn");

        Button backBtn = new Button("Back to Menu");
        backBtn.getStyleClass().add("secondary-btn");

        reportsBtn.setOnAction(e->new Alert(Alert.AlertType.INFORMATION, "Coming Soon!").showAndWait());
        backBtn.setOnAction(e-> menuInstance.updateMenuView());

        root.getChildren().addAll(logoView,title,reportsBtn,backBtn);
        root.setPadding(new Insets(20));
        root.setStyle("fx-alignment:center");
    }
}
