/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Usuario
 */
public class LosaEntrepiso extends PlantillaBase {
  //atributos  
  private double espesor;
    
  //constructor heredado
    public LosaEntrepiso(String descripcion, double largo, double ancho, double costoUnitario, double espesor) { 
        super("Losa de entrepiso", largo, ancho, costoUnitario);
        setEspesor(espesor); 
    } //FIN DEL CONSTRUCTOR
    
    //GET Y SET
    public double getEspesor() { 
        return espesor; 
    }
    public void setEspesor(double espesor) { 
        validarValor(espesor, "Espesor"); 
        this.espesor = espesor; 
    } 
    @Override 
    public double CalcularMetros() { 
        return getLargo() * getAncho() * espesor;
    } 
    @Override 
    public String getUnidad() { 
        return "m³"; 
    } 
}

