package com.soluciones.dinamicas.conversor.monedas.modulos;

public class ResultadoConsulta {

    private String resultado;
    private String horaUltimaActualizacionUnix;//time_last_update_utc
    private String horaProximaActualizacion;//time_next_update_utc
    private String codigoBase;//base_code
    private String codigoObjetivo;//target_code
    private double tasaConversion;//tasa_de_conversión

    public double getTasaConversion() {
        return tasaConversion;
    }

    public ResultadoConsulta(String resultado, String horaUltimaActualizacionUnix,
                             String horaProximaActualizacion, String codigoBase,
                             String codigoObjetivo, double tasaConversion) {
        this.resultado = resultado;
        this.horaUltimaActualizacionUnix = horaUltimaActualizacionUnix;
        this.horaProximaActualizacion = horaProximaActualizacion;
        this.codigoBase = codigoBase;
        this.codigoObjetivo = codigoObjetivo;
        this.tasaConversion = tasaConversion;
    }

    //Constructor con clase record
    public ResultadoConsulta(ResultadoConsultaApi resultadoConsultaApi){
        this.resultado = resultadoConsultaApi.result();
        this.horaUltimaActualizacionUnix = resultadoConsultaApi.time_last_update_utc();
        this.horaProximaActualizacion = resultadoConsultaApi.time_next_update_utc();
        this.codigoBase = resultadoConsultaApi.base_code();
        this.codigoObjetivo = resultadoConsultaApi.target_code();
        this.tasaConversion = resultadoConsultaApi.conversion_rate();
    }

    @Override
    public String toString() {
        return "(resultado='" + resultado +
                ", Hora actualización=" + horaUltimaActualizacionUnix +
                ", Hora proxima actualización=" + horaProximaActualizacion +
                ", Código base=" + codigoBase +
                ", Codigo conversión=" + codigoObjetivo +
                ", Tasa conversión=" + tasaConversion +
                ")";
    }
}
