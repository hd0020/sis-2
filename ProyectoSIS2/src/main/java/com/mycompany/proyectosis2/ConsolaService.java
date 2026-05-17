package com.mycompany.proyectosis2;

import com.mycompany.proyectosis2.modelo.PeriodoImpositivo;
import java.util.Scanner;

public class ConsolaService {

    private final Scanner scanner;

    public ConsolaService() {
        this.scanner = new Scanner(System.in);
    }

    public PeriodoImpositivo pedirPeriodoImpositivo() {
        while (true) {
            System.out.print("Introduce el trimestre y año para generar los recibos. Ejemplo 1T 2026: ");
            String entrada = scanner.nextLine();

            try {
                return PeriodoImpositivo.parsear(entrada);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}