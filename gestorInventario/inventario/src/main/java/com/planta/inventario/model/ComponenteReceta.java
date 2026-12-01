package com.planta.inventario.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "componentes_receta")
public class ComponenteReceta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "sku_pt")
    @JsonIgnore
    private ProductoTerminado producto;

    @ManyToOne(optional = false)
    @JoinColumn(name = "sku_sap")
    private Insumo insumo;

    @Column(nullable = false)
    private int cantidadPorCaja;

    public ComponenteReceta() {}

    public ComponenteReceta(ProductoTerminado producto, Insumo insumo, int cantidadPorCaja) {
        this.producto = producto;
        this.insumo = insumo;
        this.cantidadPorCaja = cantidadPorCaja;
    }

    public Long getId() { return id; }
    public Insumo getInsumo() { return insumo; }
    public int getCantidadPorCaja() { return cantidadPorCaja; }
}