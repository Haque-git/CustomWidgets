module com.widgets.customwidgets {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.widgets.customwidgets to javafx.fxml;
    exports com.widgets.customwidgets;
}