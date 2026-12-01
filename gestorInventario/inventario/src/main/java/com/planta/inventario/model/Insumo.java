package com.planta.inventario.model;

import jakarta.persistence.*;

@Entity
@Table(name = "insumos")
public class Insumo {

    @Id
    @Column(length = 20)
    private String skuSap;

    @Column(nullable = false)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoInsumo tipo;

    @Column(nullable = false)
    private int stockActual;

    @Column(nullable = false)
    private int stockMinimo;

    public Insumo() {}

    public Insumo(String skuSap, String descripcion, TipoInsumo tipo, int stockActual, int stockMinimo) {
        this.skuSap = skuSap;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
    }

    public void registrarIngreso(int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("La cantidad debe ser mayor a 0.");
        this.stockActual += cantidad;
    }

    public void registrarSalida(int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("La cantidad debe ser mayor a 0.");
        if (cantidad > this.stockActual) {
            throw new IllegalStateException("Stock insuficiente para SKU " + skuSap + " (Disponible: " + stockActual + " UN)");
        }
        this.stockActual -= cantidad;
    }

    public String getSkuSap() { return skuSap; }
    public void setSkuSap(String skuSap) { this.skuSap = skuSap; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public TipoInsumo getTipo() { return tipo; }
    public void setTipo(TipoInsumo tipo) { this.tipo = tipo; }
    public int getStockActual() { return stockActual; }
    public void setStockActual(int stockActual) { this.stockActual = stockActual; }
    public int getStockMinimo() { return stockMinimo; }
    public void setStockMinimo(int stockMinimo) { this.stockMinimo = stockMinimo; }
}