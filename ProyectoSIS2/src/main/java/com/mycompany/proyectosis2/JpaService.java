package com.mycompany.proyectosis2;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;
import java.util.List;
import java.util.Scanner;

import pojos.Contribuyente;

public class JpaService {

    public static void ejecutarConsulta() {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ProyectoSISPU");
        EntityManager em = emf.createEntityManager();
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el NIF: ");
        String nifBusqueda = sc.nextLine();

        Query query = em.createQuery("FROM Contribuyente c WHERE c.nifnie = :p1");
        query.setParameter("p1", nifBusqueda);

        List<Contribuyente> lista = query.getResultList();

        if (lista.isEmpty()) {
            System.out.println("No se ha encontrado el contribuyente.");
        } else {
            Contribuyente c = lista.get(0);
            System.out.println("\nDATOS DEL CONTRIBUYENTE");
            System.out.println("Nombre: " + c.getNombre());
            System.out.println("Apellidos: " + c.getApellido1() + " " + c.getApellido2());
            System.out.println("Dirección: " + c.getDireccion());
            System.out.println("NIF: " + c.getNifnie());
        }

        em.close();
        emf.close();
    }
}
