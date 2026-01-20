package baitaptulam.ui;

import baitaptulam.model.Organization;
import baitaptulam.repository.OrganizationRepository;
import baitaptulam.service.OrganizationService;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class OrganizationForm extends Application {

    @Override
    public void start(Stage stage) {

        TextField txtName = new TextField();
        TextField txtAddress = new TextField();
        TextField txtPhone = new TextField();
        TextField txtEmail = new TextField();

        Label lblError = new Label();
        lblError.setStyle("-fx-text-fill: red");

        Button btnSave = new Button("Save");
        Button btnBack = new Button("Back");
        Button btnDirector = new Button("Director");
        btnDirector.setDisable(true);

        OrganizationService service =
                new OrganizationService(new OrganizationRepository());

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(new Label("Organisation Name *"), 0, 0);
        grid.add(txtName, 1, 0);

        grid.add(new Label("Address Line 1 *"), 0, 1);
        grid.add(txtAddress, 1, 1);

        grid.add(new Label("Phone Number *"), 0, 2);
        grid.add(txtPhone, 1, 2);

        grid.add(new Label("Email"), 0, 3);
        grid.add(txtEmail, 1, 3);

        btnSave.setOnAction(e -> {
            try {
                lblError.setText("");
                Organization org = new Organization(
                        txtName.getText(),
                        txtAddress.getText(),
                        txtPhone.getText(),
                        txtEmail.getText()
                );
                service.saveOrganization(org);
                lblError.setStyle("-fx-text-fill: green");
                lblError.setText("Save successfully");
                btnDirector.setDisable(false);
            } catch (Exception ex) {
                lblError.setStyle("-fx-text-fill: red");
                lblError.setText(ex.getMessage());
            }
        });

        btnBack.setOnAction(e -> {
            stage.close();   
        });

        VBox root = new VBox(10, grid, lblError,
                new VBox(5, btnSave, btnDirector, btnBack));
        root.setPadding(new Insets(15));

        stage.setTitle("Organisation Details");
        stage.setScene(new Scene(root, 500, 300));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
