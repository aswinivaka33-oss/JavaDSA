package org.iniwsa.parkinglot;

public class VehicleFactory {
    private Vehicle vehicle;

    public Vehicle getVehicle() {
        return vehicle;
    }

    public VehicleFactory(String veh){
        if (veh.equalsIgnoreCase("Car")){
            this.vehicle=new Car();
        } else if (veh.equalsIgnoreCase("Truck")) {
            this.vehicle = new Truck();
        }
        this.vehicle=new Bike();
    }

}
