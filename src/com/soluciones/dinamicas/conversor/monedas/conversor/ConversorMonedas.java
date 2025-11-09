package com.soluciones.dinamicas.conversor.monedas.conversor;


import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConversorMonedas {
    private String json;
    private static final String API_KEY = "caa805a178e89d3b983fd4c6";
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/";



    //    Método para la establecer la conexión con la API
    public String responderConsulta(String codigoBase, String codigoObjetivo) {
        String direccion = API_URL + API_KEY + "/pair/" + codigoBase + "/" + codigoObjetivo;
        //Conexión
        System.out.println(direccion);
        try {
            HttpClient client = HttpClient.newHttpClient();//Nosotros somos el cliente que hace la solicitud

            HttpRequest request = HttpRequest.newBuilder()//Requerimiento al servidor
                    .uri(URI.create(direccion))
                    .build(); //Patron de diseño llamado builder forma de construir algo

            //Obtenemos la respuesta
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            //Levamos la salida json a un String
            json = response.body();

           } catch (NumberFormatException e) {
            System.out.println("Ocurrio un error: ");
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error en la URI, verifique la dirección.");
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        return json; //Retornamos un string del json

    }

}
