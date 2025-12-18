package Intento1;
//HERENCIA DE LA CLASE ABSTRACTA VEHICULO
public class Camion extends Vehiculo {
    //ATRUBUTOS
    private static int valorPeajeEje = 1;
    int numeroEjes;


//CONSTRUCTOR DE CAMION
    public Camion (String placa,int numeroEjes){
        super(placa);
        this.numeroEjes = numeroEjes;

    }
//ENVIO AL CONSTRUCTOR DEL VALOR DE PEAJE CON EL NUEVO VALOR
    public static int getValorPeajeEje(){
        return valorPeajeEje;
    }
    private static void setValorPeajeEje(int nuevoValor){
        Camion.valorPeajeEje = nuevoValor;
    }
//CREAMOS UN METODO IMPRIMIR PARA POSTERIORMENTE INSTANCIARLO EN SISTEMA PEAJE
    public void imprimir (){
        System.out.println("Este vehiculo es un Camion que tiene " + numeroEjes+ " ejes, el valor por numero de ejes es $ " + valorPeajeEje);
    }

//CALCULA LA TARIFA TOTAL DEL PEAJE MULTIPLICANDO EL VALOR POR EL NUMERO DE EJES
    @Override
    public int calcularTarifa() {
        return getValorPeajeEje() * this.numeroEjes;
    }
}

