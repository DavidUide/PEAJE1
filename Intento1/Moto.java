package Intento1;
// moto va a heredar de Vehiculo
public class Moto extends Vehiculo {

    private static int valorPeaje =1; // creo la variable que almacenara el valor que debe pagar  la moto

    public Moto (String placa){ // le envio con super el valor de la placa al constructor de Moto
                                // que despues se lo pasa al constructor de vehiculo
        super(placa);
    }

//OBTIENE EL VALOR DEL PEAJE PARA LAS MOTOS
    public static int getValorPeaje(){
        return valorPeaje;
    }
    private static void setValorPeaje(int nuevoValor){
       Moto.valorPeaje = nuevoValor;
    }

    //poner metodo imprimir

    public void imprimir(){
        System.out.println("Esta es una moto y el su valor del peaje es de $"+ " " + valorPeaje);
    }

//REALIZA EL CALCULO PARA TENER EL PRECIO DEL PEAJE
    @Override
    public int calcularTarifa() {
        return getValorPeaje();
    }
}


