package com.mantenimiento.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tb_proveedor")
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prov")
    private Integer idProv;

    @Column(name = "ruc_prov", nullable = false, length = 13, unique = true)
    private String ruc;

    @Column(name = "nombre_prov", nullable = false, length = 100)
    private String nombre;

    @Column(name = "direccion_prov")
    private String direccion;

    // Relación Uno a Muchos: Un proveedor puede realizar varios mantenimientos
    // mappedBy indica que el campo "proveedor" en la clase Mantenimiento es el que manda
    @OneToMany(mappedBy = "proveedor", cascade = CascadeType.ALL)
    private List<Mantenimiento> mantenimientos = new ArrayList<>();

    // Constructor vacío (obligatorio para JPA)
    public Proveedor() {
    }

    // Constructor para insertar datos rápidamente en el Main
    public Proveedor(String ruc, String nombre) {
        this.ruc = ruc;
        this.nombre = nombre;
    }

    // Getters y Setters
    public Integer getIdProv() {
        return idProv;
    }

    public void setIdProv(Integer idProv) {
        this.idProv = idProv;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public List<Mantenimiento> getMantenimientos() {
        return mantenimientos;
    }

    public void setMantenimientos(List<Mantenimiento> mantenimientos) {
        this.mantenimientos = mantenimientos;
    }
}