/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.automovil;

/**
 *
 * @author Bianca Parra
 */

public class AutoMovil {
    //Definir los atributos
    private String marca;
    private String modelo;
    private String matricula;
    private int velocidad;
    
    //Constructor de la clase AutoMovil
   public AutoMovil(String marcaAuto, String modeloAuto, String matriculaAuto, int velocidadAuto){
      System.out.println("Este es el constructor de la clase AutoMovil");
       this.marca= marcaAuto;
       this.modelo= modeloAuto;
       this.matricula=matriculaAuto;
       this.velocidad= velocidadAuto;
   }
  //Hacer los gettes y settes de cada atributo
    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }


    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    //Metodo para encender el automovil
    public void encenderAutoMovil(){
        System.out.println("El automovil esta encendido");
    }
    //Metodo para apagar el automovil
    public void apagarAutoMovil(){
        System.out.println("El automovil esta apagado");
    }
    //Metodo para establecer la marcha del automovil
    public void establecerMarcha(){
        System.out.println("El automovil esta en R");
    }
    //Metodo para mostrar la velocidad a la que va el automovil
    public void mostrarVelocidad(){
        System.out.println("La velocidad del automovil es de "+velocidad + "km/h");
    }
 //Funcion para mostrar los datos del automovil
    public String toString(){
       
        return "Marca: " +marca+" | "+"Modelo: "+ modelo+" | "+"Matricula: " +matricula+ " | "+ "Velocidad: "+velocidad;
    }
}

