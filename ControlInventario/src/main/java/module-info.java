module cl.inventario.controlinventario {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens cl.inventario.controlinventario to javafx.fxml;
    exports cl.inventario.controlinventario;
}