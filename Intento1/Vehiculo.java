package Intento1;
//SE CREA UNA CLASE ABSTRACTA PARA QUE SIRVA COMO BASE PARA LOS OTROS TIPOS DE VEHICULOS
//COMO EL CARRO, LA MOTO Y EL CAMIÓN
public abstract class Vehiculo {    //  ponerle privado al terminar
    private String Placa;
//CONSTRUCTOR DE LA CLASE PUBLICA VEHICULO
    public Vehiculo(String Placa){
        this.Placa = Placa;
//OBTIENE LA PLACA DEL VEHICULO, se necesita para peaje en el metodo pruebaimpresion
    }
    public String getPlaca(){
        return Placa;
    }
//CON UN METODO ABSTRACTO SE CALCULA LA TARIFA A MODO DE ENTERO
    public abstract int calcularTarifa();
}

