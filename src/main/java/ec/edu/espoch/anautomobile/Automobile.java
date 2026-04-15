package ec.edu.espoch.anautomobile;

import ec.edu.espoch.anautomobile.Enum.CarType;
import ec.edu.espoch.anautomobile.Enum.Color;
import ec.edu.espoch.anautomobile.Enum.FuelType;

public class Automobile {
    private String Brand;
    private String Model;
    private String Engine;
    private FuelType FuelType;
    private CarType CarType;
    private int NumberDoors;
    private int SeatingCapacity;
    private float MaximumSpeed;
    private Color Color;
    private float CurrentSpeed;

    public Automobile() {
    }

    public Automobile(String Brand, String Model, String Engine, FuelType FuelType, CarType CarType, 
        int NumberDoors, int SeatingCapacity, float MaximumSpeed, Color Color, float CurrentSpeed) {
        
        this.Brand = Brand;
        this.Model = Model;
        this.Engine = Engine;
        this.FuelType = FuelType;
        this.CarType = CarType;
        this.NumberDoors = NumberDoors;
        this.SeatingCapacity = SeatingCapacity;
        this.MaximumSpeed = MaximumSpeed;
        this.Color = Color;
        this.CurrentSpeed = CurrentSpeed;
    }

    public String getBrand() {
        return Brand;
    }

    public void setBrand(String Brand) {
        this.Brand = Brand;
    }

    public String getModel() {
        return Model;
    }

    public void setModel(String Model) {
        this.Model = Model;
    }

    public String getEngine() {
        return Engine;
    }

    public void setEngine(String Engine) {
        this.Engine = Engine;
    }

    public FuelType getFuelType() {
        return FuelType;
    }

    public void setFuelType(FuelType FuelType) {
        this.FuelType = FuelType;
    }

    public CarType getCarType() {
        return CarType;
    }

    public void setCarType(CarType CarType) {
        this.CarType = CarType;
    }

    public int getNumberDoors() {
        return NumberDoors;
    }

    public void setNumberDoors(int NumberDoors) {
        this.NumberDoors = NumberDoors;
    }

    public int getSeatingCapacity() {
        return SeatingCapacity;
    }

    public void setSeatingCapacity(int SeatingCapacity) {
        this.SeatingCapacity = SeatingCapacity;
    }

    public float getMaximumSpeed() {
        return MaximumSpeed;
    }

    public void setMaximumSpeed(float MaximumSpeed) {
        this.MaximumSpeed = MaximumSpeed;
    }

    public Color getColor() {
        return Color;
    }

    public void setColor(Color Color) {
        this.Color = Color;
    }

    public float getCurrentSpeed() {
        return CurrentSpeed;
    }

    public void setCurrentSpeed(int CurrentSpeed) {
        
    }
    
}
