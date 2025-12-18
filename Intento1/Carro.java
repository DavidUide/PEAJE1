package Intento1;

public class Carro extends Vehiculo {
    //un programa debe tener atributos,constructor y  metodo

    private static int valorPeaje = 2;

    //entonces como el diagrama del canvas indica un signo negativo se sobre entiende que es privado

    //constructor
    public Carro(String placa) {
        super(placa);
    }
//OBTIENE EL PRECIO DEL VALOR DEL PEAJE
    public static int getValorPeaje() {
        return valorPeaje;
    }
//PERMITE PONER EL VALOR DEL PEAJE
    private static void setValorPeaje(int valorPeaje) {
        Carro.valorPeaje = valorPeaje;
    }
//METODO IMPRIMIR
    public void imprimir() {
        System.out.println("Este es un Carro y el valor del peaje es de $" + " " + Carro.valorPeaje);
    }
//CALCULA LA TARIFA TOTAL DEL PEAJE
    @Override
    public int calcularTarifa() {
        return Carro.getValorPeaje();
    }



}
