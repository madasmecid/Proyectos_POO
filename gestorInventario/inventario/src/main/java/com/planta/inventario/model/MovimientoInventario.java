package com.planta.inventario.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "movimientos")
public class MovimientoInventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "sku_sap")
    private Insumo insumo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoMovimiento tipoMovimiento;

    @Column(nullable = false)
    private int cantidad;

    @Column(nullable = false)
    private LocalDate fecha;

    private String numeroFactura;
    private String ordenCompra;
    private String motivo;

    public MovimientoInventario() {}

    public static MovimientoInventario crearIngreso(Insumo insumo, int cantidad, String factura, String oc, LocalDate fecha) {
        MovimientoInventario m = new MovimientoInventario();
        m.insumo = insumo;
        m.tipoMovimiento = TipoMovimiento.INGRESO;
        m.cantidad = cantidad;
        m.numeroFactura = factura;
        m.ordenCompra = oc;
        m.fecha = fecha != null ? fecha : LocalDate.now();
        m.motivo = "Recepción Bodega";
        return m;
    }

    public static MovimientoInventario crearSalida(Insumo insumo, int cantidad, String motivo, LocalDate fecha) {
        MovimientoInventario m = new MovimientoInventario();
        m.insumo = insumo;
        m.tipoMovimiento = TipoMovimiento.SALIDA;
        m.cantidad = cantidad;
        m.motivo = (motivo == null || motivo.isBlank()) ? "Producción" : motivo;
        m.fecha = fecha != null ? fecha : LocalDate.now();
        return m;
    }

    public Long getId() { return id; }
    public Insumo getInsumo() { return insumo; }
    public TipoMovimiento getTipoMovimiento() { return tipoMovimiento; }
    public int getCantidad() { return cantidad; }
    public LocalDate getFecha() { return fecha; }
    public String getNumeroFactura() { return numeroFactura; }
    public String getOrdenCompra() { return ordenCompra; }
    public String getMotivo() { return motivo; }
}