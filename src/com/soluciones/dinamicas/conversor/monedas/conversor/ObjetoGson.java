package com.soluciones.dinamicas.conversor.monedas.conversor;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.soluciones.dinamicas.conversor.monedas.modulos.ResultadoConsulta;
import com.soluciones.dinamicas.conversor.monedas.modulos.ResultadoConsultaApi;

public class ObjetoGson {
    Gson gson = new GsonBuilder()
            .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
            .setPrettyPrinting()//Mejora la visualización de la salida del JSON
            .create();

    public ResultadoConsulta crearObjetoJson(String json) {
        ResultadoConsultaApi resultadoConsultaApi = gson.fromJson(json, ResultadoConsultaApi.class);
        return new ResultadoConsulta(resultadoConsultaApi); // Retornamos el Objeto
    }

    public double tasaConversion(String json) {
        ResultadoConsultaApi resultadoConsultaApi = gson.fromJson(json, ResultadoConsultaApi.class);
         ResultadoConsulta resultadoConsulta = new ResultadoConsulta (resultadoConsultaApi);
        return resultadoConsulta.getTasaConversion(); //Retornamos el valor de conversión
    }



}
