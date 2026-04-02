package vehicle;

public class GasStation {
    //차가 뭔질 받아서 refuel
    public void refuel(Vehicle vehicle) {
        vehicle.setFuel(  vehicle.getMaxFuel() -  vehicle.getRemainingFuel() );
    }
}
