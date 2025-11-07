/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.carro;

import ec.edu.espoch.carro.enumeracion.Color;
import ec.edu.espoch.carro.enumeracion.TipoAutomovil;
import ec.edu.espoch.carro.enumeracion.TipoCombustible;

public class Carro {
    public static void main(String[] args){
        Automovil auto1 = new Automovil("Toyota", 2025, 125, TipoCombustible.GASOLINA, TipoAutomovil.COMPACTO, 0, 0, 0, Color.VIOLETA, 0);
        auto1.mostrarDatos();
        auto1.setVelocidadActual(100);
        System.out.println("La velocidad actual es: "+auto1.getVelocidadActual());
        auto1.acelerar(20);
        System.out.println("Velocidad actual acelerado= " + auto1.getVelocidadActual());
        auto1.desacelerar(50);
        System.out.println("Velocidad actual desacelerado= " + auto1.getVelocidadActual());
        auto1.frenar();
        //System.out.println("Velocidad actual = " + auto1.getVelocidadActual());
        //auto1.desacelerar(20);.
    }   
}