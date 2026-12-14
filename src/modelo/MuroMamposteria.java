
package modelo;

/**
 *
 * @author bonil
 */
public class MuroMamposteria extends PlantillaBase{
    
private double espesor = 0.15;

    
    //Constructor 
public MuroMamposteria(double largo, double ancho, double costoUnitario){
        super ("Muro de mamposteria", largo, ancho, costoUnitario);               
    }//end constructor MuroMamposteria

public double getEspesor() {
    return espesor;
}

public void setEspesor(double espesor) {
    if (espesor <= 0) {
        throw new IllegalArgumentException("El espesor debe ser mayor que cero.");
    }
    this.espesor = espesor;
}
   
//GET de apollo se creo para no tener que crear una nueva variable en el padre y reestructurar todo
public double getAlto(){
    return getAncho();
}

//metodos sobreescritos
@Override
public double CalcularMetros(){
return getLargo()* getAlto();
}

@Override
public String getUnidad(){
    return "m²";
}

}//end class Muro Mamposteria
