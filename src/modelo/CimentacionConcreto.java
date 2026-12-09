/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author bonil
 */
public class CimentacionConcreto extends PlantillaBase{
    //atributos
    private double profundidad;
    
    //constructor heredado
    public CimentacionConcreto(String descripcion, double largo, double ancho, double costoUnitario, double profundiad){
        super ("Cimentacion de concreto", largo, ancho, costoUnitario);
        setProfundidad(profundiad);                
    }//end constructor CimentacionConcreto
    
    //GET Y SET

    public double getProfundidad() {
        return profundidad;
    }

    //se heredo el metodo que valida el valor correcto al atributo y reporta el error si es necesario.
    public void setProfundidad(double profundidad) {
        validarValor(profundidad, "Profundidad");  
        this.profundidad = profundidad;
    }
    
    //metodos sobreescritos
    
    //Metodo heredado de la clase padre, pero editado para que este se comporte de una manera unica
    @Override
    public double CalcularMetros(){
        return getAncho()* getLargo()* profundidad;
    }
    
    @Override
    public String getUnidad(){
    return "m³";
    }
    
    
    
}//end clas
