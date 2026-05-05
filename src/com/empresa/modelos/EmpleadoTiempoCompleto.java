package com.empresa.modelos;

public class EmpleadoTiempoCompleto extends Empleado {

    // Constructor vacío
    public EmpleadoTiempoCompleto() {
        super();
    }

    // Constructor con parámetros
    public EmpleadoTiempoCompleto(String nombre, double salario) {
        super(nombre, salario);
    }

    @Override
    public double calcularSalario() {
        return getSalario();
    }

    @Override
    public String toString() {
        return "EmpleadoTiempoCompleto{" +
                "nombre='" + getNombre() + '\'' +
                ", salario=" + getSalario() +
                '}';
    }
}