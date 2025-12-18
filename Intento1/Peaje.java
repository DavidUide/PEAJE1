package Intento1;

import java.util.ArrayList;

public class Peaje {
  // creamos las variables de la clase peaje
    private String nombre;
    private String canton;
    private int totalPeaje = 0;
    private int totalCamiones = 0;
    private int totalMotos = 0;
    private int totalCarros = 0;

// creo un arraylist que sera donde se guarden todos los vehiculos creados
    ArrayList<Vehiculo> listavehiculospeaje = new ArrayList<>();

    // creamos el constructor de la clase peaje
    public Peaje (String nombre, String canton){
        this.nombre=nombre;
        this.canton=canton;
    }
    // creo el metodo getNombre que en el uml entendi que era de tipo return
    public String getNombre(){
    return   nombre;
    }

    // creo el setter de Nombre que no necesita return por que lo que hace es igualar el parametro que se le pasa a la
    // variable nombre

    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    // creo el getter de Canton para que devuelva el dato que este en la variable canton por un return
    public String getCanton(){
        return canton;
    }
    // setcanton es privada entonces no se la puede mover desde Sistema peaje
    private void setCanton(String nombre){
        this.canton = nombre;
    }
// esto hace que cuando se use el metodo anadir vehiculo, se guarde en el arraylist listavehiculos
    public void añadirVehiculo(Vehiculo vehiculo){
        listavehiculospeaje.addLast(vehiculo);
    }
    // este metodo hace dos cosas, llama a la funcion contador de vehiculos que recorre todo el arraylist y da un conteo
    // de todas las instancias de Carro Camion y moto para una vez teniendo esos datos, hacer un nuevo recorrido
    // con for each en el que imprime los datos de todo el array con un formato en el que obtiene la clase
    // si es Carro por ejemplo Carro , obtiene la placa y Calcula la tarifa y al ultimo totalpeaje se suma y se iguala a
    // a la tarifa de cada vehiculo que esta en el arrayList

  public void pruebaimpresion() {
      contadordevehiculos();
      for (Vehiculo vehiculotemporal : listavehiculospeaje) {
          System.out.println(vehiculotemporal.getClass().getSimpleName() + " " + vehiculotemporal.getPlaca() + "   tarifa = $" + vehiculotemporal.calcularTarifa());
          totalPeaje += vehiculotemporal.calcularTarifa();
      }
  }

//CALCULA EL VALOR DEL PEAJE DE UN VEHICULO LLAMANDO AL METODO CALCULAR TARIFA
//ADEMAS SE APLICA POLIMORFISMO Y SE AGREGA UNA VALIDACION CON !=NULL POR SI SE INTENTARA LLAMAR A UN OBJETO NULO
//ASEGURANDO DE ESA MANERA QUE SI SE LLEGARA A INCLUIR UN VALOR NO VALIDO EL RESULTADO SIMEPRE INICIE DESDE 0
    public int calcularPeaje(Vehiculo vehiculo){
        int resultado = 0;
        String nombreenstring = vehiculo.getClass().getSimpleName();
        if(vehiculo != null){
            resultado = vehiculo.calcularTarifa();
        }
        return resultado;
    }
//CUENTA TODOS LOS VEHICULOS QUE PASARON POR EL PEAJE INICIALIZADO DESDE 0 Y SE ALMACENA EN 3 VARABLES DISTINTAS
//SE UNA UN BUCLE FoR PARA RECORRERLA LISTA DE VEHICULOS E INTERNAMENTE SE SUMA SI FUE INGRESADA A TAL VARIABLE CON UN +=1
    public void contadordevehiculos() {
        totalCarros = 0;
        totalMotos = 0;
        totalCamiones = 0;
        for (Vehiculo objetotemporal : listavehiculospeaje) {
            String nombreClase = objetotemporal.getClass().getSimpleName();
            if (nombreClase.equals("Carro")) {
                totalCarros += 1;
            } else if (nombreClase.equals("Moto")) {
                totalMotos += 1;
            } else {
                totalCamiones += 1;

            }
        }
    }
//EL METODO IMPRIMIR LLAMA A EL METODO PRUEBA DE IMPRESION EL CUAL RECORRE EL ARRAY DE LISTA DE
// VEHICULOS PARA QUE IMPRIMIR HAGA LA LLAMDAA LA PRUEBA DE IMPRESION
//Y TAMBIEN SE OCUPA EL COMTADOR DE VEHICILOS A MODO DE UN CONTEO EN FUNCION DE LOS VEHICULOS LISTADOS
//Y FINALMENTE SE AGREGA LOS PRINTS PARA AGREGARLOS EN MAIN
    public void imprimir(){
        totalPeaje = 0;
        pruebaimpresion();
        contadordevehiculos();
        System.out.println("EL TOTAL DE CARROS ES DE " + totalCarros);
        System.out.println("EL TOTAL DE MOTOS ES DE " + totalMotos);
        System.out.println("EL TOTAL DE CAMIONES ES DE " + totalCamiones);
        System.out.println("valor total de recaudacion del peaje es " +  totalPeaje);
    }


}
