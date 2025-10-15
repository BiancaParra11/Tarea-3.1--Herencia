/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.automovil;

/**
 *
 * @author Bianca Parra
 */
//Crear la clase hija HondaCivic
public class HondaCivic extends AutoMovil{
    //Establecer los atributos de ela clase hija
    private int kilometraje;
    private boolean esHibrido;
    //Constructor de la clase HondaCivic
    public HondaCivic(String marca, String modelo, String matricula, int velocidad, int cantKilometraje, boolean esHibridoHonda){
        //Llamar al constructor de la clase madre
        super(marca,modelo,matricula, velocidad );
        System.out.println("Constructor de la clase HondaCivic");
        this.esHibrido=esHibridoHonda;
        this.kilometraje=cantKilometraje;
    }
    //Sobreescribir el metodo establecerMarcha
    @Override
    public void establecerMarcha(){
        System.out.println("El Honda Civic esta en P ");
    }
    //Sobreescribir el metodo mostrarVelocidad
    @Override
    public void mostrarVelocidad(){
        System.out.println("La velocidad del Honda Civic es de: "+getVelocidad() +"km/h");
    }
    //Sobreescribir la funcion para mostrar la informacion del Honda Civic
    @Override
    public String toString(){
    return "Marca: " +getMarca()+" | "+"Modelo:  "+ getModelo()+" | "+"Matricula: " +getMatricula()+ " | "+ "Velocidad: "+getVelocidad()+ " | "+ "Kilometraje: " +kilometraje+" | "+"Es hibrido: "+ esHibrido; 
    }
}
