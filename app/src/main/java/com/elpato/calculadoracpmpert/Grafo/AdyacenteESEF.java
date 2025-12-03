package com.elpato.calculadoracpmpert.Grafo;

import static com.elpato.calculadoracpmpert.CPM.CPMDatosKt.letraActividad;

public class AdyacenteESEF implements Comparable<AdyacenteESEF> {
    private int ES;
    private int indiceActividad;
    private int duracion;
    private int EF;
    public AdyacenteESEF(int indiceActivity){
        this.indiceActividad = indiceActivity;
    }
    public AdyacenteESEF(int es, int index, int dur, int ef) {
        this.ES = es;
        this.indiceActividad = index;
        this.duracion = dur;
        this.EF = ef;
    }
    public int getES() {
        return ES;
    }
    public void setES(int es) {
        this.ES = es;
    }

    public int getIndiceActividad() {
        return indiceActividad;
    }
    public void setIndiceActividad(int index) {
        this.indiceActividad = index;
    }

    public int getDuracion() {
        return duracion;
    }
    public void setDuracion(int dur) {
        this.duracion = dur;
    }

    public int getEF() {
        return EF;
    }
    public void setEF(int ef) {
        this.EF = ef;
    }
    @Override
    public int compareTo(AdyacenteESEF otraActividad) {
        return Integer.compare(this.indiceActividad, otraActividad.indiceActividad);
    }

    @Override
    public String toString() {
        return "Actividad: " + letraActividad(indiceActividad) + ", Duración: " + duracion;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 67 * hash + this.indiceActividad;
        return hash;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null) {
            return false;
        }
        if (getClass() != otro.getClass()) {
            return false;
        }
        AdyacenteESEF other
                = (AdyacenteESEF) otro;
        return this.indiceActividad
                == other.indiceActividad;

    }
}
