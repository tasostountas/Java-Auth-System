import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterAdmin extends Application {

    @Override

    public void start(Stage stage){
        Image logo = null;
        try{
            logo = new Image(getClass().getResourceAsStream("/assets/logo.png"));
            stage.getIcons().add(logo);
        }catch (Exception e){
            System.out.println("Logo no found");
        }

        ImageView logoView = new ImageView(logo);
        logoView.setFitWidth(100);
        logoView.setPreserveRatio(true);

        Label title = new Label("Admin Registration");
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
        Button clearBtn = new Button("Clear");

        registerBtn.getStyleClass().add("primary-btn");
        clearBtn.getStyleClass().add("secondary-btn");

        registerBtn.setOnAction(e -> {

            try(Connection conn = Connectiondb.getConnection()){

                String sql = "INSERT INTO users (username,password,full_name, email, phone, role) VALUES (?,?,?,?,?,?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, userField.getText());
                stmt.setString(2, passField.getText());
                stmt.setString(3, fullNameField.getText());
                stmt.setString(4, emailField.getText());
                stmt.setString(5, phoneField.getText());
                stmt.setString(6, "admin");

                stmt.executeUpdate();
                new Alert(Alert.AlertType.INFORMATION,"Admin registered succesfully").showAndWait();

                userField.clear();
                passField.clear();
                fullNameField.clear();
                emailField.clear();
                phoneField.clear();


            }catch(Exception ex){
                new Alert(Alert.AlertType.ERROR, "Error: " + ex.getMessage()).showAndWait();
            }
        });


        clearBtn.setOnAction(e-> {
            userField.clear();
            passField.clear();
            fullNameField.clear();
            emailField.clear();
            phoneField.clear();
        });

        VBox root = new VBox(10,
                logoView,
                title,
                userField,
                passField,
                fullNameField,
                emailField,
                phoneField,
                registerBtn,
                clearBtn
        );

        root.setPadding(new Insets(20));
        root.setStyle("fx-alignment:center");

        Scene scene = new Scene(root,500,500);

        try{
            scene.getStylesheets().add(getClass().getResource("/assets/css/style.css").toExternalForm());
        }catch(Exception e){
            System.out.println("CSS not found");
        }

        stage.setTitle("Register Admin");
        stage.setScene(scene);
        stage.show();

        }

    public  static  void main(String[] args){
        launch(args);
    }

}
