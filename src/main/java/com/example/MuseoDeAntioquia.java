package com.example;

public class MuseoDeAntioquia implements EspacioCultural {

    @Override
    public void mostrarHorario() {
        System.out.println("Horario: 10:00 AM - 5:30 PM");
    }

    @Override
    public String obtenerRequisitosEntrada() {
        return "Documento original y boleta pagada";
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad: Observando obras de Fernando Botero...");
    }
}