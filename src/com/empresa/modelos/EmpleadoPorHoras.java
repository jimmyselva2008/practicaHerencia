package com.empresa.modelos;

public class EmpleadoPorHoras extends Empleado {

    private int horasTrabajadas;
    private double pagoPorHora;

    // Constructor vacío
    public EmpleadoPorHoras() {
        super();
    }

    // Constructor con parámetros
    public EmpleadoPorHoras(String nombre, int horasTrabajadas, double pagoPorHora) {
        super(nombre, 0);
        this.horasTrabajadas = horasTrabajadas;
        this.pagoPorHora = pagoPorHora;
    }

    // Getters y setters
    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getPagoPorHora() {
        return pagoPorHora;
    }

    public void setPagoPorHora(double pagoPorHora) {
        this.pagoPorHora = pagoPorHora;
    }

    @Override
    public double calcularSalario() {
        return horasTrabajadas * pagoPorHora;
    }

    @Override
    public String toString() {
        return "EmpleadoPorHoras{" +
                "nombre='" + getNombre() + '\'' +
                ", horas=" + horasTrabajadas +
                ", pagoPorHora=" + pagoPorHora +
                ", salario=" + calcularSalario() +
                '}';
    }
}