package com.planta.inventario.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "productos_terminados")
public class ProductoTerminado {

    @Id
    @Column(length = 20)
    private String skuPt;

    @Column(nullable = false)
    private String nombre;

    @OneToMany(mappedBy = "producto", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<ComponenteReceta> componentes = new ArrayList<>();

    public ProductoTerminado() {}

    public ProductoTerminado(String skuPt, String nombre) {
        this.skuPt = skuPt;
        this.nombre = nombre;
    }

    public void agregarComponente(Insumo insumo, int cantidadPorCaja) {
        this.componentes.add(new ComponenteReceta(this, insumo, cantidadPorCaja));
    }

    public String getSkuPt() { return skuPt; }
    public String getNombre() { return nombre; }
    public List<ComponenteReceta> getComponentes() { return componentes; }
}