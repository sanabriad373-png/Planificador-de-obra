/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author bonil
 */
public abstract class PlantillaBase implements Calculables {
    //atributos 
    private String descripcion;
    private double largo;
    private double ancho;
    private double costoUnitario;

    //constructor
    public PlantillaBase(String descripcion, double largo, double ancho, double costoUnitario) {
        setDescripcion(descripcion);
        setLargo(largo);
        setAncho(ancho);
        setCostoUnitario(costoUnitario);
    }//end construcotor

    
    //SET Y GET
    public void setLargo(double largo) {
        validarValor(largo, "largo");
        this.largo = largo;
    }
    
    public double getLargo(){ 
        return largo; 
    }

    public void setAncho(double ancho) {
        validarValor(ancho, "ancho/alto");
        this.ancho = ancho;
    }
    
    public double getAncho(){ 
        return ancho; 
    }

    public void setCostoUnitario(double costoUnitario) {
        validarValor(costoUnitario, "costo unitario");
        this.costoUnitario = costoUnitario;
    }
    
    public double getCostoUnitario(){ 
        return costoUnitario; 
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            //uso de throw lanza el problema hacia la ventana, pero no decide que hacer con el prolema aqui mismo. 
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
        }
        this.descripcion = descripcion.trim();
    }
    
     public String getDescripcion(){ 
         return descripcion; 
     }
    
    //metodos
     protected void validarValor(double valor, String nombre) {
        if (valor <= 0) {
            //uso de throw lanza el problema hacia la ventana, pero no decide que hacer con el prolema aqui mismo. 
            throw new IllegalArgumentException("El campo " + nombre + " debe ser mayor que cero.");
        }
    }//end validarValor

    @Override
    public abstract double CalcularMetros();

    @Override
    public abstract String getUnidad();

    @Override
    public double CalcularCostos() {
        return CalcularMetros() * costoUnitario;
    }

    @Override
    public String toString() {
        return String.format("%s | %.2f %s | L %.2f",
                descripcion, CalcularMetros(), getUnidad(), CalcularCostos());
    }
    
}//end class
