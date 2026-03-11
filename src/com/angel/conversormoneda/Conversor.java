package com.angel.conversormoneda;

import com.angel.conversormoneda.ApiCliente;

import java.io.IOException;
import java.util.Scanner;

public class Conversor {

    public static void eleccionUserMenu() throws IOException, InterruptedException {

        Scanner lectura = new Scanner(System.in);

        int opcion = 0;

        while (opcion != 9) {

            System.out.println("********************************");
            System.out.println("Sea bienvenido/a al Conversor de Moneda");
            System.out.println("1) USD -> COP");
            System.out.println("2) COP -> USD");
            System.out.println("3) USD -> EUR");
            System.out.println("4) EUR -> USD");
            System.out.println("5) USD -> MXN");
            System.out.println("6) MXN -> USD");
            System.out.println("7) USD -> BRL");
            System.out.println("8) BRL -> USD");
            System.out.println("9) Salir");
            System.out.println("Elija una opción válida");
            System.out.println("********************************");

            opcion = lectura.nextInt();

            if (opcion == 9) {
                break;
            }

            System.out.println("Ingrese el valor a convertir:");
            double cantidad = lectura.nextDouble();

            String base = "";
            String destino = "";

            switch (opcion) {

                case 1:
                    base = "USD";
                    destino = "COP";
                    break;

                case 2:
                    base = "COP";
                    destino = "USD";
                    break;

                case 3:
                    base = "USD";
                    destino = "EUR";
                    break;

                case 4:
                    base = "EUR";
                    destino = "USD";
                    break;

                case 5:
                    base = "USD";
                    destino = "MXN";
                    break;

                case 6:
                    base = "MXN";
                    destino = "USD";
                    break;

                case 7:
                    base = "USD";
                    destino = "BRL";
                    break;
                case 8:
                    base = "BRL";
                    destino = "USD";
                    break;

                default:
                    System.out.println("Opción inválida");
                    continue;
            }

            double tasa = ApiCliente.obtenerTasa(base, destino);

            double resultado = cantidad * tasa;

            System.out.println("Resultado: " + resultado + " " + destino);
        }

        lectura.close();
    }
}