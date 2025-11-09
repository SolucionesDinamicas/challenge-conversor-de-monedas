package com.soluciones.dinamicas.conversor.monedas.modulos;

import com.soluciones.dinamicas.conversor.monedas.conversor.ConversorMonedas;
import com.soluciones.dinamicas.conversor.monedas.conversor.ObjetoGson;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class MenuConversor {
   private String base_code; //moneda base
   private String target_code; //moneda a convertir
   private double cantidad;
   private int opcion;
   private List<String> codigosMonedas = Arrays.asList(
            // 🌎 América del Sur y EE. UU.
            "USD", // Estados Unidos 0
            "ARS", // Argentina 1
            "BOB", // Bolivia 2
            "BRL", // Brasil 3
            "CLP", // Chile 4
            "COP", // Colombia 5
            "ECU", // Ecuador (usa USD, pero se incluye como referencia) 6
            "GYD", // Guyana 7
            "PYG", // Paraguay 8
            "PEN", // Perú 9
            "SRD", // Surinam 10
            "UYU", // Uruguay 11
            "VES" // Venezuela 12
   );
    Scanner lector = new Scanner(System.in);
    ConversorMonedas conversorMonedas = new ConversorMonedas();
    ObjetoGson objetoGson = new ObjetoGson();


   public void menu(){

//       for (String moneda : codigosMonedas) {
//           System.out.println(moneda);
       System.out.println("*****!Bienvenid(@) a su conversor de monedas*****");
       while (opcion != 9)
       {
           System.out.println("""
                       ***Conversiones***
                   1) Dolar --> Peso Colombiano
                   2) Peso Colombiano --> Dolar
                   3) Dolar --> Peso argentino
                   4) Peso argentino --> Dolar
                   5) Dolar --> Real brasileño
                   6) Real brasileño --> Dolar
                   7) Dolar --> Bolívar soberano
                   8) Bolívar soberano --> Dolar
                   9) !Salir¡                   
                   """);
          opcion = lector.nextInt();
           System.out.println("Opción elegida: " + opcion);
            //Enviar codigoBase, codigoObjetivo
          switch (opcion){
              case 1: //Dolar --> Peso Colombiano
                  System.out.println("Ingrese cantidad a convertir: ");
                  cantidad = lector.nextDouble();

                  System.out.println("La tasa de conversión es :" +
                          cantidad * objetoGson.tasaConversion( conversorMonedas.responderConsulta(
                          codigosMonedas.get(0),codigosMonedas.get(5))));
                  break;

              case 2: //Peso Colombiano --> Dolar

                  System.out.println(

                  System.out.println("La tasa de conversión es :" + objetoGson.tasaConversion( conversorMonedas.responderConsulta(
                          codigosMonedas.get(5),codigosMonedas.get(0))));
                  break;
              case 3:
              case 4:
              case 5:
              case 6:
              case 7:
              case 8:
              case 9:
                  opcion = 9;
                  break;
          }

       }


       }
   }


