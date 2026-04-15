package ec.edu.espoch.anautomobile;

import ec.edu.espoch.anautomobile.Enum.CarType;
import ec.edu.espoch.anautomobile.Enum.Color;
import ec.edu.espoch.anautomobile.Enum.FuelType;


public class AnAutomobile {

    public static void main(String[] args) {
        
        Automobile[] automobile;
        automobile = new Automobile[2];
        
        automobile[0] = new Automobile ("Toyota", "Hilux", "Motor Gasolina", FuelType.GASOLINE, CarType.COMPACT, 4, 99, 70, Color.BLACK, 100);
        automobile[1] = new Automobile ("Izusu", "Dmax", "Motor Diesel", FuelType.DIESEL, CarType.CITYCAR, 4, 100, 80, Color.BLACK, 100);
        
        
        for (int i = 0; i < automobile.length; i++) {
            System.out.println(" Automobile "+ (i+1));
            automobile[i].Imprimir();
        }
    
        
    }
}
