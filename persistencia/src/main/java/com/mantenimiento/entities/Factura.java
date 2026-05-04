package com.mantenimiento.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_factura")
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_fac")
    private Integer idFac;

    @Column(name = "numero_factura", nullable = false, length = 20)
    private String numeroFactura;

    @Column(name = "total_fac", nullable = false)
    private Double total;

    // Relación OneToOne: Una factura pertenece a un solo mantenimiento
    @OneToOne
    @JoinColumn(name = "id_man", referencedColumnName = "id_man", unique = true)
    private Mantenimiento mantenimiento;

    // Constructor vacío requerido por JPA
    public Factura() {
    }

    // Constructor con parámetros para facilitar la inserción en el Main
    public Factura(String numeroFactura, Double total, Mantenimiento mantenimiento) {
        this.numeroFactura = numeroFactura;
        this.total = total;
        this.mantenimiento = mantenimiento;
    }

    // Getters y Setters
    public Integer getIdFac() {
        return idFac;
    }

    public void setIdFac(Integer idFac) {
        this.idFac = idFac;
    }

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public Mantenimiento getMantenimiento() {
        return mantenimiento;
    }

    public void setMantenimiento(Mantenimiento mantenimiento) {
        this.mantenimiento = mantenimiento;
    }
}