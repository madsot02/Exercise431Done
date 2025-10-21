module dk.easv.exercise431 {
    requires javafx.controls;
    requires javafx.fxml;


    opens dk.easv.exercise431 to javafx.fxml;
    exports dk.easv.exercise431;
    exports dk.easv.exercise431.controller;
    opens dk.easv.exercise431.controller to javafx.fxml;
    exports dk.easv.exercise431.bll;
    opens dk.easv.exercise431.bll to javafx.fxml;
}