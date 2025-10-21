package dk.easv.exercise431.controller;

import dk.easv.exercise431.bll.DateProcessorResponsible;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ValidationApplicationController {
    @FXML private TextField txtNameInput, txtAgeInput;
    @FXML private Label lblValidationOutputText;

    public DateProcessorResponsible processor = new DateProcessorResponsible();
    
    @FXML
    private void onValidateButtonClick(ActionEvent actionEvent) {
            String name = txtNameInput.getText();
            String ageText = txtAgeInput.getText();

            String result = processor.processData(name, ageText);
            lblValidationOutputText.setText(result);
    }

    @FXML
    private void onClearButtonClick(ActionEvent actionEvent) {
        txtNameInput.clear();
        txtAgeInput.clear();
        lblValidationOutputText.setText("");
    }
}

