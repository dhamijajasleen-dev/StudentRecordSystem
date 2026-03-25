import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    private StudentManager manager = new StudentManager();

    @Override
    public void start(Stage primaryStage) {
        showLoginScreen(primaryStage);
    }

    private void showLoginScreen(Stage primaryStage) {
        Label titleLabel = new Label("Student Record System Login");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter username");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");

        Label messageLabel = new Label();

        Button loginButton = new Button("Login");

        loginButton.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String password = passwordField.getText().trim();

            if (username.equals("admin") && password.equals("admin123")) {
                openDashboard(primaryStage, "Admin");
            } else if (username.equals("user") && password.equals("user123")) {
                openDashboard(primaryStage, "User");
            } else {
                messageLabel.setText("Invalid username or password");
            }
        });

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(
                titleLabel,
                usernameField,
                passwordField,
                loginButton,
                messageLabel);

        Scene scene = new Scene(layout, 350, 250);
        primaryStage.setTitle("Student Record System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void openDashboard(Stage stage, String role) {
        Label welcomeLabel = new Label("Welcome " + role);

        Button addStudentBtn = new Button("Add Student");
        Button viewStudentsBtn = new Button("View Students");
        Button searchStudentBtn = new Button("Search Student");
        Button updateStudentBtn = new Button("Update Student");
        Button deleteStudentBtn = new Button("Delete Student");
        Button logoutBtn = new Button("Logout");

        addStudentBtn.setOnAction(e -> openAddStudentScreen(stage, role));
        viewStudentsBtn.setOnAction(e -> openViewStudentsScreen(stage, role));
        searchStudentBtn.setOnAction(e -> openSearchStudentScreen(stage, role));
        updateStudentBtn.setOnAction(e -> openUpdateStudentScreen(stage, role));
        deleteStudentBtn.setOnAction(e -> openDeleteStudentScreen(stage, role));
        logoutBtn.setOnAction(e -> showLoginScreen(stage));

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));

        if (role.equalsIgnoreCase("Admin")) {
            layout.getChildren().addAll(
                    welcomeLabel,
                    addStudentBtn,
                    viewStudentsBtn,
                    searchStudentBtn,
                    updateStudentBtn,
                    deleteStudentBtn,
                    logoutBtn);
        } else {
            layout.getChildren().addAll(
                    welcomeLabel,
                    viewStudentsBtn,
                    searchStudentBtn,
                    logoutBtn);
        }

        Scene scene = new Scene(layout, 400, 400);
        stage.setScene(scene);
    }

    private void openAddStudentScreen(Stage stage, String role) {
        Label titleLabel = new Label("Add Student");

        TextField idField = new TextField();
        idField.setPromptText("Student ID");

        TextField nameField = new TextField();
        nameField.setPromptText("Full Name");

        TextField courseField = new TextField();
        courseField.setPromptText("Course");

        TextField unitsField = new TextField();
        unitsField.setPromptText("Units Enrolled");

        TextField statusField = new TextField();
        statusField.setPromptText("Status");

        TextField wamField = new TextField();
        wamField.setPromptText("WAM");

        Label messageLabel = new Label();

        Button saveButton = new Button("Save Student");
        Button backButton = new Button("Back");

        saveButton.setOnAction(e -> {
            try {
                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                String course = courseField.getText().trim();
                String units = unitsField.getText().trim();
                String status = statusField.getText().trim();
                String wamText = wamField.getText().trim();

                if (id.isEmpty() || name.isEmpty() || course.isEmpty() || units.isEmpty() || status.isEmpty()
                        || wamText.isEmpty()) {
                    messageLabel.setText("Please fill in all fields.");
                    return;
                }

                if (manager.findStudentById(id) != null) {
                    messageLabel.setText("Student ID already exists.");
                    return;
                }

                double wam = Double.parseDouble(wamText);

                Student student = new Student(id, name, course, units, status, wam);
                manager.addStudent(student);

                messageLabel.setText("Student saved successfully!");

                idField.clear();
                nameField.clear();
                courseField.clear();
                unitsField.clear();
                statusField.clear();
                wamField.clear();

            } catch (NumberFormatException ex) {
                messageLabel.setText("WAM must be a number.");
            } catch (Exception ex) {
                messageLabel.setText("Error saving student.");
            }
        });

        backButton.setOnAction(e -> openDashboard(stage, role));

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(
                titleLabel,
                idField,
                nameField,
                courseField,
                unitsField,
                statusField,
                wamField,
                saveButton,
                backButton,
                messageLabel);

        Scene scene = new Scene(layout, 400, 450);
        stage.setScene(scene);
    }

    private void openViewStudentsScreen(Stage stage, String role) {
        Label titleLabel = new Label("Student Records");

        TextArea studentsArea = new TextArea();
        studentsArea.setEditable(false);
        studentsArea.setPrefHeight(250);

        StringBuilder builder = new StringBuilder();

        if (manager.getAllStudents().isEmpty()) {
            builder.append("No student records found.");
        } else {
            for (Student s : manager.getAllStudents()) {
                builder.append("ID: ").append(s.getStudentId()).append("\n");
                builder.append("Name: ").append(s.getFullName()).append("\n");
                builder.append("Course: ").append(s.getCourse()).append("\n");
                builder.append("Units Enrolled: ").append(s.getUnitsEnrolled()).append("\n");
                builder.append("Status: ").append(s.getStatus()).append("\n");
                builder.append("WAM: ").append(s.getWam()).append("\n");
                builder.append("----------------------------\n");
            }
        }

        studentsArea.setText(builder.toString());

        Button backButton = new Button("Back");
        backButton.setOnAction(e -> openDashboard(stage, role));

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(titleLabel, studentsArea, backButton);

        Scene scene = new Scene(layout, 450, 400);
        stage.setScene(scene);
    }

    private void openSearchStudentScreen(Stage stage, String role) {
        Label titleLabel = new Label("Search Student by ID");

        TextField idField = new TextField();
        idField.setPromptText("Enter Student ID");

        TextArea resultArea = new TextArea();
        resultArea.setEditable(false);
        resultArea.setPrefHeight(200);

        Button searchButton = new Button("Search");
        Button backButton = new Button("Back");

        searchButton.setOnAction(e -> {
            String id = idField.getText().trim();
            Student s = manager.findStudentById(id);

            if (s != null) {
                resultArea.setText(
                        "ID: " + s.getStudentId() + "\n" +
                                "Name: " + s.getFullName() + "\n" +
                                "Course: " + s.getCourse() + "\n" +
                                "Units Enrolled: " + s.getUnitsEnrolled() + "\n" +
                                "Status: " + s.getStatus() + "\n" +
                                "WAM: " + s.getWam());
            } else {
                resultArea.setText("Student not found.");
            }
        });

        backButton.setOnAction(e -> openDashboard(stage, role));

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(titleLabel, idField, searchButton, resultArea, backButton);

        Scene scene = new Scene(layout, 400, 350);
        stage.setScene(scene);
    }

    private void openUpdateStudentScreen(Stage stage, String role) {
        Label titleLabel = new Label("Update Student");

        TextField idField = new TextField();
        idField.setPromptText("Enter Student ID");

        TextField nameField = new TextField();
        nameField.setPromptText("New Full Name");

        TextField courseField = new TextField();
        courseField.setPromptText("New Course");

        TextField unitsField = new TextField();
        unitsField.setPromptText("New Units Enrolled");

        TextField statusField = new TextField();
        statusField.setPromptText("New Status");

        TextField wamField = new TextField();
        wamField.setPromptText("New WAM");

        Label messageLabel = new Label();

        Button updateButton = new Button("Update Student");
        Button backButton = new Button("Back");

        updateButton.setOnAction(e -> {
            try {
                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                String course = courseField.getText().trim();
                String units = unitsField.getText().trim();
                String status = statusField.getText().trim();
                String wamText = wamField.getText().trim();

                if (id.isEmpty() || name.isEmpty() || course.isEmpty() || units.isEmpty() || status.isEmpty()
                        || wamText.isEmpty()) {
                    messageLabel.setText("Please fill in all fields.");
                    return;
                }

                double wam = Double.parseDouble(wamText);

                if (manager.updateStudent(id, name, course, units, status, wam)) {
                    messageLabel.setText("Student updated successfully.");
                } else {
                    messageLabel.setText("Student not found.");
                }

            } catch (NumberFormatException ex) {
                messageLabel.setText("WAM must be a number.");
            } catch (Exception ex) {
                messageLabel.setText("Error updating student.");
            }
        });

        backButton.setOnAction(e -> openDashboard(stage, role));

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(
                titleLabel,
                idField,
                nameField,
                courseField,
                unitsField,
                statusField,
                wamField,
                updateButton,
                backButton,
                messageLabel);

        Scene scene = new Scene(layout, 400, 450);
        stage.setScene(scene);
    }

    private void openDeleteStudentScreen(Stage stage, String role) {
        Label titleLabel = new Label("Delete Student by ID");

        TextField idField = new TextField();
        idField.setPromptText("Enter Student ID");

        Label messageLabel = new Label();

        Button deleteButton = new Button("Delete");
        Button backButton = new Button("Back");

        deleteButton.setOnAction(e -> {
            String id = idField.getText().trim();

            if (manager.deleteStudent(id)) {
                messageLabel.setText("Student deleted successfully.");
            } else {
                messageLabel.setText("Student not found.");
            }
        });

        backButton.setOnAction(e -> openDashboard(stage, role));

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(titleLabel, idField, deleteButton, backButton, messageLabel);

        Scene scene = new Scene(layout, 400, 250);
        stage.setScene(scene);
    }

    public static void main(String[] args) {
        launch(args);
    }
}