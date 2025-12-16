module com.example.iceslidefx {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.masanz.da.prog.isf to javafx.fxml;
    exports edu.masanz.da.prog.isf;
}