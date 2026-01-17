import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Login {

    public void showLogin(VBox root, Stage stage, Menu menuInstance){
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

        Label title = new Label("User Login");
        title.getStyleClass().add("title-label");


        TextField userField = new TextField();
        userField.setPromptText("Username");
        userField.getStyleClass().add("text-field");

        PasswordField passField = new PasswordField();
        passField.setPromptText("Password");
        passField.getStyleClass().add("password-field");


        Button loginBtn = new Button("Login");
        loginBtn.getStyleClass().add("primary-btn");


        Button backBtn = new Button("Back");
        backBtn.getStyleClass().add("secondary-btn");

        loginBtn.setOnAction(e->{
            try(Connection conn = Connectiondb.getConnection()){
                if(conn == null){
                    new Alert(Alert.AlertType.ERROR, "Database connection failed").showAndWait();
                    return;
                }

                String sql = "SELECT * FROM users WHERE username=? AND password=?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1,userField.getText());
                stmt.setString(2,passField.getText());

                ResultSet rs = stmt.executeQuery();

                if(rs.next()){
                    String username = rs.getString("username");
                    String role = rs.getString("role");
                    Menu.setLoggedInUser(username, role);
                        new Alert(Alert.AlertType.INFORMATION,
                                "Welcome" + username + "(" + role + ")!").showAndWait();
                        menuInstance.updateMenuView();
                } else{
                    new Alert(Alert.AlertType.ERROR, "Invalid").showAndWait();
                }

            }catch(Exception ex){

            }
        });

        backBtn.setOnAction(e-> menuInstance.updateMenuView());

        root.getChildren().addAll(
                logoView,
                title,
                userField,
                passField,
                loginBtn,
                backBtn
        );

        root.setPadding(new Insets(20));
        root.setStyle("-fx-alignment:center");

    }
}
