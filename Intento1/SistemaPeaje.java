package Intento1;

public class SistemaPeaje {
    public static void main(String[] args) {

        Peaje peaje1 = new Peaje("peaje de Quito Ollacoto","Ollacoto");
        System.out.println(peaje1.getNombre());
        peaje1.setNombre("Peaje de guachi");
        System.out.println(peaje1.getNombre());

        System.out.println(peaje1.getCanton());

        System.out.println(peaje1.getCanton());
        
         // agregacion de vehiculos
        peaje1.añadirVehiculo(new Carro("IBA-1554"));
        peaje1.añadirVehiculo(new Carro("MDF-2342"));
        peaje1.añadirVehiculo(new Carro("PBE-1694"));
        peaje1.añadirVehiculo(new Carro("LDC-2334"));
        peaje1.añadirVehiculo(new Moto("JL984D"));
        peaje1.añadirVehiculo(new Moto("ZL544D"));
        peaje1.añadirVehiculo(new Moto("YL134A"));
        peaje1.añadirVehiculo(new Camion("MBF-2525",5));
        peaje1.añadirVehiculo(new Camion("PBF-1240",3));
        peaje1.añadirVehiculo(new Camion("PBA-7742",6));
        peaje1.añadirVehiculo(new Camion("IBF-9545",8));
        peaje1.añadirVehiculo(new Camion("TBD-1098",4));

        // metodo calcularPeaje de la clase Peaje
        System.out.println(peaje1.calcularPeaje(new Camion("OEI-8676",9)));
        System.out.println(" ");
        System.out.println(" Metodo imprimir de la clase Peaje ");
        System.out.println(" ");
        //metodo imprimir de la clase Peaje
        peaje1.imprimir();

        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Ejecucion del metodo imprimir de las subclases de vehiculo - > Carro, Moto, Camion");
        System.out.println(" ");
        // ejecucion del metodo imprimir de las subclases de vehiculo - > Carro, Moto, Camion
        Carro impresioncarro = new Carro("IBE-1773");
        impresioncarro.imprimir();
        Moto impresionmoto = new Moto("PDF-1203");
        impresionmoto.imprimir();
        Camion impresionCamion = new Camion("LBA-9124",2);
        impresionCamion.imprimir();

    }



}

