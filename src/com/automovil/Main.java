/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.automovil;
/**
 *
 * @author Bianca Parra
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Clase automovil=== \n");
         //Crear un auto de tipo AutoMovil
        AutoMovil auto1=new AutoMovil("Subaru","WRX", "wrx 2024", 50);
         //Llamar a sus metodos
        auto1.apagarAutoMovil();
        auto1.establecerMarcha();
        auto1.mostrarVelocidad();
        auto1.apagarAutoMovil();
        System.out.println(auto1);
        
        System.out.println("\n================================================================\n");
        
        System.out.println("=== Clase HondaCivic ===\n");
        //Crear un auto de tipo HondaCivic
        AutoMovil autoHondaCivic= new HondaCivic("Honda","Civic","cvc123",70,45,false);
        //Llamar a sus metodos
        autoHondaCivic.toString();
        autoHondaCivic.mostrarVelocidad();
        autoHondaCivic.establecerMarcha();
        System.out.println(autoHondaCivic);   
    }
}
