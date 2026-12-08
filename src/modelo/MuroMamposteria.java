
package modelo;

/**
 *
 * @author bonil
 */
public class MuroMamposteria extends PlantillaBase{
    
    //Constructor 
public MuroMamposteria(double largo, double ancho, double costoUnitario){
        super ("Muro de mamposteria", largo, ancho, costoUnitario);               
    }//end constructor MuroMamposteria
   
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
