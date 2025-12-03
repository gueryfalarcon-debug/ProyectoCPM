package com.elpato.calculadoracpmpert.Grafo;


public class Actividad implements Comparable<Actividad>{
    private String actividad;
    private int duracion;

    public Actividad(String actividad) {
        this.actividad = actividad;
    }

    public Actividad(String actividad, int duracion) {
        this.actividad = actividad;
        this.duracion = duracion;
    }

    public String getActividad() {
        return actividad;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setActividad(String actividad) {
        this.actividad = actividad;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    @Override
    public int compareTo(Actividad acti) {
        String estaActividad = this.actividad;
        String laOtraActividad = acti.actividad;
        return estaActividad.compareTo(laOtraActividad);
    }


    @Override
    public String toString() {
        return "Actividad: " + actividad + ", Duración: " + duracion;
    }
}
