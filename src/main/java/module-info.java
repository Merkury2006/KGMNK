module vsu.cs.kgtasklect1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires jdk.compiler;


    opens vsu.cs.kgtasklect1 to javafx.fxml;
    exports vsu.cs.kgtasklect1;
}