import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminDashboard {

    private ListView<String> usersList = new ListView<>();
    private String selectedUsername = null;

    public void showAdminDashboard(VBox root, Stage stage, Menu menuInstance) {

        root.getChildren().clear();

        ImageView logoView = loadLogo();

        Label title = new Label("Admin Dashboard");
        title.getStyleClass().add("title-label");

        Label usersTitle = new Label("Registered Users");

        loadUsers();

        usersList.setPrefHeight(300);
        usersList.setPlaceholder(new Label("No users found"));

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");

        TextField fullNameField = new TextField();
        fullNameField.setPromptText("Full Name");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone");

        ComboBox<String> roleBox = new ComboBox<>();
        roleBox.getItems().addAll("admin", "customer");
        roleBox.setPromptText("Role");

        Button updateBtn = new Button("Update User");
        Button deleteBtn = new Button("Delete User");
        Button backBtn = new Button("Back to Menu");

        updateBtn.setDisable(true);
        deleteBtn.setDisable(true);

        updateBtn.getStyleClass().add("primary-btn");
        deleteBtn.getStyleClass().add("danger-btn");
        backBtn.getStyleClass().add("secondary-btn");

        // -------- Load selected user --------
        usersList.setOnMouseClicked(e -> {
            selectedUsername = usersList.getSelectionModel().getSelectedItem();
            if (selectedUsername != null) {
                loadUserDetails(selectedUsername,
                        usernameField,
                        fullNameField,
                        emailField,
                        phoneField,
                        roleBox
                );
                updateBtn.setDisable(false);
                deleteBtn.setDisable(false);
            }
        });

        updateBtn.setOnAction(e ->
                updateUser(
                        selectedUsername,
                        usernameField.getText(),
                        fullNameField.getText(),
                        emailField.getText(),
                        phoneField.getText(),
                        roleBox.getValue()
                )
        );

        deleteBtn.setOnAction(e -> {
            Alert confirm = new Alert(
                    Alert.AlertType.CONFIRMATION,
                    "Delete user " + selectedUsername + "?",
                    ButtonType.YES,
                    ButtonType.NO
            );
            confirm.showAndWait();
            if (confirm.getResult() == ButtonType.YES) {
                deleteUser(selectedUsername);
                loadUsers();
                clearFields(usernameField, fullNameField, emailField, phoneField, roleBox);
                updateBtn.setDisable(true);
                deleteBtn.setDisable(true);
            }
        });

        backBtn.setOnAction(e -> menuInstance.updateMenuView());

        root.getChildren().addAll(
                logoView,
                title,
                usersTitle,
                usersList,
                usernameField,
                fullNameField,
                emailField,
                phoneField,
                roleBox,
                updateBtn,
                deleteBtn,
                backBtn
        );

        root.setPadding(new Insets(20));
        root.setStyle("-fx-alignment:center");
    }

    // ---------------- HELPERS ----------------

    private ImageView loadLogo() {
        ImageView logoView = new ImageView();
        try {
            Image logo = new Image(getClass().getResourceAsStream("/assets/logo.png"));
            logoView.setImage(logo);
            logoView.setFitWidth(100);
            logoView.setPreserveRatio(true);
        } catch (Exception e) {
            System.out.println("Logo not found");
        }
        return logoView;
    }

    private void loadUsers() {
        usersList.getItems().clear();
        try (Connection conn = Connectiondb.getConnection()) {
            ResultSet rs = conn.prepareStatement(
                    "SELECT username FROM users ORDER BY username"
            ).executeQuery();
            while (rs.next()) {
                usersList.getItems().add(rs.getString("username"));
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
        }
    }

    private void loadUserDetails(String username,
                                 TextField user,
                                 TextField full,
                                 TextField email,
                                 TextField phone,
                                 ComboBox<String> role) {

        try (Connection conn = Connectiondb.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(
                    "SELECT * FROM users WHERE username=?"
            );
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                user.setText(rs.getString("username"));
                full.setText(rs.getString("full_name"));
                email.setText(rs.getString("email"));
                phone.setText(rs.getString("phone"));
                role.setValue(rs.getString("role"));
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
        }
    }

    private void updateUser(String oldUsername,
                            String newUsername,
                            String fullName,
                            String email,
                            String phone,
                            String role) {

        try (Connection conn = Connectiondb.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(
                    "UPDATE users SET username=?, full_name=?, email=?, phone=?, role=? WHERE username=?"
            );
            stmt.setString(1, newUsername);
            stmt.setString(2, fullName);
            stmt.setString(3, email);
            stmt.setString(4, phone);
            stmt.setString(5, role);
            stmt.setString(6, oldUsername);

            stmt.executeUpdate();
            loadUsers();
            new Alert(Alert.AlertType.INFORMATION, "User updated").showAndWait();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
        }
    }

    private void deleteUser(String username) {
        try (Connection conn = Connectiondb.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(
                    "DELETE FROM users WHERE username=?"
            );
            stmt.setString(1, username);
            stmt.executeUpdate();
            new Alert(Alert.AlertType.INFORMATION, "User deleted").showAndWait();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
        }
    }

    private void clearFields(TextField u, TextField f, TextField e, TextField p, ComboBox<String> r) {
        u.clear();
        f.clear();
        e.clear();
        p.clear();
        r.setValue(null);
    }
}
