import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class Menu extends Application {

    private static String currentUserRole = null;
    private static String currentUsername = null;

    private VBox root;
    private Stage mainStage;

    @Override
    public void start(Stage stage){
        this.mainStage = stage;
        this.root = new VBox(15);
        root.setStyle("-fx-padding:20; -fx-alignment:center;");

        //Φορτωση το session αν υπαρχει
        String[] session = SessionManager.loadSession();
        if(session !=null) {
            currentUsername = session[0];
            currentUserRole = session[1];
            System.out.println("Session loader for " + currentUsername + "(" + currentUserRole + ")");
        }

        updateMenuView();

        Scene scene = new Scene(root,500,500);
        scene.getStylesheets().add(getClass().getResource("/assets/css/style.css").toExternalForm());
        stage.setTitle("Java Project System");

        try{
            Image logo = new Image(getClass().getResourceAsStream("/assets/logo.png"));
            stage.getIcons().add(logo);
        }catch (Exception e){
            System.out.println("Logo not found");
        }

        stage.setScene(scene);
        stage.show();

    }

    public void updateMenuView(){
        root.getChildren().clear();

        Image logo = null;

        try{
            logo = new Image(getClass().getResourceAsStream("/assets/logo.png"));
        }catch (Exception e){
            System.out.println("Logo not found");
        }

        ImageView logoView = new ImageView(logo);
        logoView.setFitWidth(100);
        logoView.setPreserveRatio(true);

        Label title = new Label("Main Menu");
        title.getStyleClass().add("title-label");

        if(currentUserRole == null){
            Button loginBtn = new Button("Login");
            Button registerBtn = new Button("Register");

            loginBtn.getStyleClass().add("primary-btn");
            registerBtn.getStyleClass().add("secondary-btn");

            loginBtn.setOnAction(e-> new Login().showLogin(root, mainStage, this));
            registerBtn.setOnAction(e-> new Register().showRegister(root, mainStage, this));

            root.getChildren().addAll(logoView,title,loginBtn,registerBtn);
        }else{
            Label welcomeLabel = new Label("Welcome, " + currentUsername + " (" + currentUserRole + ")");
            welcomeLabel.getStyleClass().add("welcome-label");

            Button dashboardBtn = new Button("Open Dashboard");
            dashboardBtn.getStyleClass().add("primary-btn");

            Button logoutBtn = new Button("Logout");
            logoutBtn.getStyleClass().add("secondary-btn");

            dashboardBtn.setOnAction(e->{
                if(currentUserRole.equalsIgnoreCase("admin")){
                    new AdminDashboard().showAdminDashboard(root,mainStage,this);
                }else{
                    new CustomerDashboard().showCustomerDashboard(root,mainStage,this);
                }
            });

            logoutBtn.setOnAction(e->{
                currentUserRole = null;
                currentUsername = null;
                SessionManager.clearSession();
                new Alert(Alert.AlertType.INFORMATION, "You have logged out successfully").showAndWait();
                updateMenuView();
            });

            root.getChildren().addAll(logoView, title, welcomeLabel, dashboardBtn, logoutBtn);
        }
    }

    public static void setLoggedInUser(String username, String role){
        currentUsername = username;
        currentUserRole = role;
        SessionManager.saveSession(username,role);
    }
    public static void main(String[] args){
        launch(args);
    }
}
