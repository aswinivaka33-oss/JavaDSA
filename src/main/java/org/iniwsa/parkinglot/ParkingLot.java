package org.iniwsa.parkinglot;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private static ParkingLot parkingLotInstance=null;
    private List<ParkingSlot> parkingSlots=new ArrayList<>();
    private boolean isAvailable;

    private ParkingLot(){
    }
    public static ParkingLot getInstance(){
        if (parkingLotInstance==null){
            parkingLotInstance=new ParkingLot();
        }
        return parkingLotInstance;
    }

    public List<ParkingSlot> getParkingSlots() {
        return parkingSlots;
    }

    public void setParkingSlots(List<ParkingSlot> parkingSlots) {
        this.parkingSlots = parkingSlots;
    }
}
