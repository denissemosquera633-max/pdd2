package com.mantenimiento.entities;

import com.mantenimiento.entities.*;
import jakarta.persistence.*;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        // Asegúrate de que este nombre coincida con el de tu persistence.xml
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ControlMantenimiento_PU");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            // --- REGISTRO 1: Soporte de Redes ---
            Proveedor prov1 = new Proveedor("1792345678001", "NetConnect Ecuador S.A.");
            em.persist(prov1);

            Mantenimiento mant1 = new Mantenimiento(new Date(), "Cambio de cableado estructurado - Piso 2", prov1);
            em.persist(mant1);

            Factura fac1 = new Factura("001-005-0000456", 285.50, mant1);
            em.persist(fac1);
            // --- REGISTRO 2: Mantenimiento de Hardware ---
            Proveedor prov2 = new Proveedor("1791112223001", "Soporte Técnico Pichincha");
            em.persist(prov2);

            Mantenimiento mant2 = new Mantenimiento(new Date(), "Limpieza y pasta térmica en 10 Laptops Dell", prov2);
            em.persist(mant2);

            Factura fac2 = new Factura("002-001-0000890", 120.00, mant2);
            em.persist(fac2);

            // --- REGISTRO 3: Aire Acondicionado (Data Center) ---
            // Reutilizamos el proveedor 1 para demostrar la relación 1 a muchos
            Mantenimiento mant3 = new Mantenimiento(new Date(), "Revisión UPS y climatización", prov1);
            em.persist(mant3);

            Factura fac3 = new Factura("001-005-0000457", 450.00, mant3);
            em.persist(fac3);

            em.getTransaction().commit();
            System.out.println(">>> ¡Éxito! Se han persistido 2 proveedores, 3 mantenimientos y 3 facturas.");

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}