package com.planta.inventario.model;

public enum TipoInsumo {
    BOTELLA("Botella"),
    TAPA("Tapa"),
    CAJA("Caja"),
    DIVISOR("Divisor"),
    ETIQUETA_FRONTAL("Etiqueta Frontal"),
    ETIQUETA_REVERSA("Etiqueta Reversa"),
    ETIQUETA_COLLERIN("Etiqueta Collerín");

    private final String etiqueta;
    TipoInsumo(String etiqueta) { this.etiqueta = etiqueta; }
    public String getEtiqueta() { return etiqueta; }
}