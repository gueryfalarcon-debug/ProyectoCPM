package com.elpato.calculadoracpmpert.Grafo;

import static com.elpato.calculadoracpmpert.CPM.CPMDatosKt.letraActividad;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GrafoESEF {
    private List<Actividad> actividades;
    private List<List<AdyacenteESEF>> adyacentes;

    private List<Integer> ES = new ArrayList<>();
    private List<Integer> EF = new ArrayList<>();

    private List<Integer> LS = new ArrayList<>();
    private List<Integer> LF = new ArrayList<>();

    public GrafoESEF(){
        actividades = new ArrayList<>();
        adyacentes = new ArrayList<>();
    }

    public GrafoESEF(GrafoESEF otro) {
        this.actividades = new ArrayList<>();
        for (Actividad act : otro.actividades) {
            this.actividades.add(new Actividad(act.getActividad(), act.getDuracion()));
        }

        this.adyacentes = new ArrayList<>();
        for (List<AdyacenteESEF> lista : otro.adyacentes) {
            List<AdyacenteESEF> copiaLista = new ArrayList<>();
            for (AdyacenteESEF ady : lista) {
                copiaLista.add(new AdyacenteESEF(
                        ady.getES(),
                        ady.getIndiceActividad(),
                        ady.getDuracion(),
                        ady.getEF()
                ));
            }
            this.adyacentes.add(copiaLista);
        }

        // copiar listas de tiempos
        this.ES = new ArrayList<>(otro.ES);
        this.EF = new ArrayList<>(otro.EF);
        this.LS = new ArrayList<>(otro.LS);
        this.LF = new ArrayList<>(otro.LF);
    }

    public GrafoESEF(List<String> acti, List<String> dur){
        this();
        for(int i = 0; i < acti.size(); i++){
            this.insertarActividad(acti.get(i), dur.get(i));
        }
    }

    public int getPosicionActividad(Actividad unaActividad){
        for (int i = 0; i < actividades.size(); i++){
            Actividad actividadEnTurno = actividades.get(i);
            if (actividadEnTurno.compareTo(unaActividad) == 0){
                return i;
            }
        }
        return -1;
    }

    public void validarActividad (Actividad unaActividad){
        int posActividad = this.getPosicionActividad(unaActividad);
        if (posActividad==-1){
            throw new IllegalArgumentException("El vertice "+ unaActividad +" no existe en el grafo");
        }
    }

    public int cantidadActividades(){
        return actividades.size();
    }

    public int StrToInt(String str){
        return Integer.parseInt(str);
    }

    public void insertarActividad(String actividad, String duracion){
        int dur = this.StrToInt(duracion);
        Actividad acti = new Actividad(actividad, dur);
        int posActividad = this.getPosicionActividad(acti);
        if (posActividad != -1) {
            throw new IllegalArgumentException("El vertice " + acti + " ya existe en el grafo");
        }
        actividades.add(acti);
        adyacentes.add(new ArrayList<>());

        // inicializar listas de tiempos con 0
        ES.add(0);
        EF.add(0);
        LS.add(0);
        LF.add(0);
    }

    public boolean existeAdyacencia(Actividad actividadOrigen, Actividad actividadDestino){
        this.validarActividad(actividadOrigen);
        this.validarActividad(actividadDestino);
        int posActividadOrigen = this.getPosicionActividad(actividadOrigen);
        int posActividadDestino = this.getPosicionActividad(actividadDestino);
        List <AdyacenteESEF> adyacentesDelOrigen = adyacentes.get(posActividadOrigen);
        AdyacenteESEF adyacenciaDestino = new AdyacenteESEF(posActividadDestino);
        return adyacentesDelOrigen.contains(adyacenciaDestino);
    }

    public Actividad getActividadPorPosicion(int posActividad){
        if(posActividad < 0 || posActividad >= (actividades.size())){
            throw new IllegalArgumentException("La posicion "+posActividad+" no es valida en su grafo");
        }
        return actividades.get(posActividad);
    }

    public int getDuracionPorPosicion(int posActividad){
        if(posActividad < 0 || posActividad >= (actividades.size())){
            throw new IllegalArgumentException("La posicion "+posActividad+" no es valida en su grafo");
        }
        return actividades.get(posActividad).getDuracion();
    }

    public String getPredecesoresPorPosicion(int posActividad) {
        if(posActividad < 0 || posActividad >= (actividades.size())){
            throw new IllegalArgumentException("La posicion "+posActividad+" no es valida en su grafo");
        }
        String predecesores = "";
        // aquí adyacentes almacena lista de sucesores del nodo i
        for (int i = 0; i < adyacentes.size(); i++) {
            for (AdyacenteESEF ady : adyacentes.get(i)) {
                if (ady.getIndiceActividad() == posActividad) {
                    predecesores = predecesores + " " + letraActividad(i) + " ";
                }
            }
        }
        return predecesores;
    }

    public int getPosicionPorLetra(String letra){
        for (int i = 0; i < actividades.size(); i++){
            Actividad actividadEnTurno = actividades.get(i);
            if (actividadEnTurno.getActividad().equals(letra)){
                return i;
            }
        }
        return -1;
    }

    public void insertarPredecesor(Actividad actividadOrigen, Actividad actividadDestino){
        if(this.existeAdyacencia(actividadOrigen, actividadDestino)) {
            throw new IllegalArgumentException("La arista ya existe en su grafo");
        }
        int posActividadOrigen = this.getPosicionActividad(actividadOrigen);
        int posActividadDestino = this.getPosicionActividad(actividadDestino);
        List <AdyacenteESEF> adyacenciasOrigen = this.adyacentes.get(posActividadOrigen);
        adyacenciasOrigen.add(new AdyacenteESEF(0,
                posActividadDestino, actividadDestino.getDuracion(), 0));
        Collections.sort(adyacenciasOrigen);
    }

    public Iterable<Actividad> getAdyacentesDeLaActividad(Actividad unaActividad){
        this.validarActividad(unaActividad);
        int posActividad = this.getPosicionActividad(unaActividad);
        List<AdyacenteESEF> adyacencias = this.adyacentes.get(posActividad);
        List<Actividad> listaDeActividadesAdyacentes = new ArrayList<>();
        for (AdyacenteESEF posDelAdyacente : adyacencias){
            listaDeActividadesAdyacentes.add(actividades.get(posDelAdyacente.getIndiceActividad()));
        }
        return listaDeActividadesAdyacentes;
    }

    public Iterable<AdyacenteESEF> getAdyacentesESEFDeLaActividad(Actividad unaActividad) {
        this.validarActividad(unaActividad);
        int posActividad = this.getPosicionActividad(unaActividad);
        return adyacentes.get(posActividad);
    }

    public int getDuracion(Actividad unaActividad) {
        this.validarActividad(unaActividad);
        int posActividad = this.getPosicionActividad(unaActividad);
        return actividades.get(posActividad).getDuracion();
    }
    public List<Integer> getPredecesores(int indice) {
        List<Integer> lista = new ArrayList<>();
        for (int i = 0; i < adyacentes.size(); i++) {
            for (AdyacenteESEF ady : adyacentes.get(i)) {
                if (ady.getIndiceActividad() == indice) {
                    lista.add(i);
                }
            }
        }
        return lista;
    }

    public List<Integer> getSucesores(int indice) {
        List<Integer> lista = new ArrayList<>();
        for (AdyacenteESEF ady : adyacentes.get(indice)) {
            lista.add(ady.getIndiceActividad());
        }
        return lista;
    }
    public void calcularESEF() {
        List<Integer> orden = topologico();

        for (int i : orden) {
            List<Integer> predecesores = getPredecesores(i);

            int maxEF = 0;
            for (int pre : predecesores) {
                maxEF = Math.max(maxEF, EF.get(pre));
            }

            ES.set(i, maxEF);
            EF.set(i, ES.get(i) + actividades.get(i).getDuracion());
        }
    }

    public void calcularLSLF() {
        List<Integer> orden = topologico();
        Collections.reverse(orden);

        int ultimo = orden.get(0);
        LF.set(ultimo, EF.get(ultimo));
        LS.set(ultimo, LF.get(ultimo) - actividades.get(ultimo).getDuracion());

        for (int i : orden) {
            List<Integer> sucesores = getSucesores(i);

            if (sucesores.isEmpty()) {
                LF.set(i, EF.get(i));
            } else {
                int minLS = Integer.MAX_VALUE;
                for (int suc : sucesores) {
                    minLS = Math.min(minLS, LS.get(suc));
                }
                LF.set(i, minLS);
            }

            LS.set(i, LF.get(i) - actividades.get(i).getDuracion());
        }
    }

    public List<Integer> calcularES() {
        calcularESEF();
        return new ArrayList<>(ES);
    }

    public List<Integer> calcularEF() {
        calcularESEF();
        return new ArrayList<>(EF);
    }

    public List<Integer> calcularLS() {
        calcularLSLF();
        return new ArrayList<>(LS);
    }

    public List<Integer> calcularLF() {
        calcularLSLF();
        return new ArrayList<>(LF);
    }

    public List<Integer> calcularHolguras() {
        calcularESEF();
        calcularLSLF();
        List<Integer> holg = new ArrayList<>();
        for (int i = 0; i < cantidadActividades(); i++) {
            holg.add(LS.get(i) - ES.get(i));
        }
        return holg;
    }
    public List<Integer> EF(){
        calcularESEF();
        return new ArrayList<>(EF);
    }

    public List<Integer> topologico() {
        int n = cantidadActividades();
        int[] grado = new int[n];
        for (int i = 0; i < n; i++) {
            for (AdyacenteESEF ady : adyacentes.get(i)) {
                grado[ady.getIndiceActividad()]++;
            }
        }
        List<Integer> orden = new ArrayList<>();
        List<Integer> cola = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (grado[i] == 0) cola.add(i);
        }
        while (!cola.isEmpty()) {
            int u = cola.remove(0);
            orden.add(u);
            for (AdyacenteESEF ady : adyacentes.get(u)) {
                grado[ady.getIndiceActividad()]--;
                if (grado[ady.getIndiceActividad()] == 0) {
                    cola.add(ady.getIndiceActividad());
                }
            }
        }
        return orden;
    }

}
