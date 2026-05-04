package com.mantenimiento.entities;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "tb_mantenimiento")
public class Mantenimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_man")
    private Integer idMan;

    @Temporal(TemporalType.DATE)
    @Column(name = "fecha_man", nullable = false)
    private Date fecha;

    @Column(name = "descripcion_man", nullable = false, length = 255)
    private String descripcion;

    // Relación Muchos a Uno: Varios mantenimientos pueden ser realizados por un mismo proveedor
    @ManyToOne
    @JoinColumn(name = "id_prov", nullable = false)
    private Proveedor proveedor;

    // Relación Uno a Uno: Un mantenimiento genera una única factura
    @OneToOne(mappedBy = "mantenimiento", cascade = CascadeType.ALL)
    private Factura factura;

    // Constructor vacío (obligatorio para JPA)
    public Mantenimiento() {
    }

    // Constructor para facilitar la creación de registros en el Main
    public Mantenimiento(Date fecha, String descripcion, Proveedor proveedor) {
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.proveedor = proveedor;
    }

    // Getters y Setters
    public Integer getIdMan() {
        return idMan;
    }

    public void setIdMan(Integer idMan) {
        this.idMan = idMan;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public Factura getFactura() {
        return factura;
    }

    public void setFactura(Factura factura) {
        this.factura = factura;
    }
}