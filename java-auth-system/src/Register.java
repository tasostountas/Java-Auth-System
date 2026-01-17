import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Register {


    public void showRegister(VBox root, Stage stage, Menu menuInstance){
        root.getChildren().clear();

        Image logo = null;
        try {
            logo = new Image(getClass().getResourceAsStream("/assets/logo.png"));
        } catch (Exception e){
            System.out.println("Logo not found");
        }

        ImageView logoView = new ImageView(logo);
        logoView.setFitWidth(100);
        logoView.setPreserveRatio(true);

        Label title = new Label("Customer Registration");
        title.getStyleClass().add("title-label");

        TextField userField = new TextField();
        userField.setPromptText("username");

        PasswordField passField = new PasswordField();
        passField.setPromptText("Password");

        TextField fullNameField = new TextField();
        fullNameField.setPromptText("Full Name");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        TextField phoneField = new TextField();
        phoneField.setPromptText("phone");

        Button registerBtn = new Button("Register");
        Button backBtn = new Button("Back");

        registerBtn.getStyleClass().add("primary-btn");
        backBtn.getStyleClass().add("secondary-btn");

        registerBtn.setOnAction(e -> {
            try(Connection conn = Connectiondb.getConnection()){

                String sql = "INSERT INTO users (username,password,full_name, email, phone, role) VALUES (?,?,?,?,?,?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, userField.getText());
                stmt.setString(2, passField.getText());
                stmt.setString(3, fullNameField.getText());
                stmt.setString(4, emailField.getText());
                stmt.setString(5, phoneField.getText());
                stmt.setString(6, "customer");
                stmt.executeUpdate();

                Menu.setLoggedInUser(userField.getText(), "customer");
                new Alert(Alert.AlertType.INFORMATION, "Registration succesful!").showAndWait();
                menuInstance.updateMenuView();

            }catch(Exception ex){
                new Alert(Alert.AlertType.ERROR, "Error: " + ex.getMessage()).showAndWait();
            }
        });

        backBtn.setOnAction(e-> menuInstance.updateMenuView());

        root.getChildren().addAll(
                logoView, title,
                userField, passField, fullNameField, emailField, phoneField,
                registerBtn, backBtn
        );

        root.setPadding(new Insets(20));
        root.setStyle("-fx-alignment: center;");


    }


}