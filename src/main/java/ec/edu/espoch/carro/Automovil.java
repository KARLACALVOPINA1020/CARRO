/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.carro;

import ec.edu.espoch.carro.enumeracion.Color;
import ec.edu.espoch.carro.enumeracion.TipoAutomovil;
import ec.edu.espoch.carro.enumeracion.TipoCombustible;

/**
 *
 * @author HP
 */
public class Automovil {
    
    public String marca;
    public int modelo;
    public double motor;
    public TipoCombustible tipoCombustible;
    public TipoAutomovil tipoAutomovil;
    public int numeroPuertas;
    public int cantidadAsientos;
    public double velocidadMaxima;
    public Color color;
    public double velocidadActual;

    public Automovil(String marca, int modelo, double motor, TipoCombustible tipoCombustible, TipoAutomovil tipoAutomovil, int numeroPuertas, int cantidadAsientos, double velocidadMaxima, Color color, double velocidadActual) {
        this.marca = marca;
        this.modelo = modelo;
        this.motor = motor;
        this.tipoCombustible = tipoCombustible;
        this.tipoAutomovil = tipoAutomovil;
        this.numeroPuertas = numeroPuertas;
        this.cantidadAsientos = cantidadAsientos;
        this.velocidadMaxima = velocidadMaxima;
        this.color = color;
        this.velocidadActual = velocidadActual;
    }


    //Automovil(String toyota, int i, int i0, TipoCombustible tipoCombustible, TipoAutomovil tipoAutomovil, int i1, int i2, int i3, Color color, int i4) {
       // throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    //}

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getModelo() {
        return modelo;
    }

    public void setModelo(int modelo) {
        this.modelo = modelo;
    }

    public double getMotor() {
        return motor;
    }

    public void setMotor(double motor) {
        this.motor = motor;
    }

    public TipoCombustible getTipoCombustible() {
        return tipoCombustible;
    }

    public void setTipoCombustible(TipoCombustible tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }

    public TipoAutomovil getTipoAutomovil() {
        return tipoAutomovil;
    }

    public void setTipoAutomovil(TipoAutomovil tipoAutomovil) {
        this.tipoAutomovil = tipoAutomovil;
    }

    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    public void setNumeroPuertas(int numeroPuertas) {
        this.numeroPuertas = numeroPuertas;
    }

    public int getCantidadAsientos() {
        return cantidadAsientos;
    }

    public void setCantidadAsientos(int cantidadAsientos) {
        this.cantidadAsientos = cantidadAsientos;
    }

    public double getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public void setVelocidadMaxima(double velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public double getVelocidadActual() {
        return velocidadActual;
    }

    public void setVelocidadActual(double velocidadActual) {
        this.velocidadActual = velocidadActual;
    }
    
        
    public void acelerar( double incremento) {
     if (velocidadActual + incremento > velocidadMaxima){
         System.out.println("No puede acelerar mas alla de la velocidad maxima.");
     }else {
         velocidadActual += incremento;
     }
     System.out.println("velocidad actual:"+ velocidadActual + "km/h");
 }
    public void desacelerar( double decremento) {
     if (velocidadActual - decremento < 0) {
         System.out.println("No puede desacelerar por debajo de 0.");
     } else {
         velocidadActual -= decremento;
     }
     System.out.println("Velocidad actual: " + velocidadActual + " km/h");
     
 }
    public void frenar(){
     velocidadActual = 0;
     System.out.println("El auto ha frenado. velocidad actual: "+ velocidadActual + "km/h");
 }
    public double calcularTiempo(double distancia) {
    if (velocidadActual <= 0) {
        System.out.println("La velocidad debe ser mayor que 0 km/h para calcular el tiempo");
        return 0;
    }
    double tiempo = distancia / velocidadActual;
    System.out.println("Tiempo estimado para recorrer " + distancia + " km: " + tiempo + " horas");
    return tiempo;
}
    public void mostrarDatos(){
     System.out.println(" DATOS DEL AUTOMÓVIL ");
     System.out.println("Marca:" + marca);
     System.out.println("Motor:" + motor + "L");
     System.out.println("Tipo de Combustible:" + tipoCombustible);
     System.out.println("Tipo de Automóvil:" + tipoAutomovil);
     System.out.println("Número de Puertas:" + numeroPuertas);
     System.out.println("Cantidad de Asientos:" + cantidadAsientos);
     System.out.println("Velocidad Máxima:" + velocidadMaxima + "km/h");
     System.out.println("Color:" + color);
     System.out.println("Velocidad Actual:" + velocidadActual + "km/h");
 }
 }
