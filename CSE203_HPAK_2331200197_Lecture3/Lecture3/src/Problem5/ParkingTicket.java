package Problem5;

public class ParkingTicket {
    private ParkedCar parkedCar;
    private ParkingMeter parkingMeter;
    private PoliceOfficer policeOfficer;
    private FinePaidStatus isFinePaid;

    public ParkingTicket(ParkedCar parkedCar, ParkingMeter parkingMeter, PoliceOfficer policeOfficer) {
        this.parkedCar = parkedCar;
        this.parkingMeter = parkingMeter;
        this.policeOfficer = policeOfficer;
        this.isFinePaid = FinePaidStatus.UNPAIDED;
    }

    public ParkedCar getParkedCar() {
        return parkedCar;
    }

    public ParkingMeter getParkingMeter() {
        return parkingMeter;
    }

    public PoliceOfficer getPoliceOfficer() {
        return policeOfficer;
    }
    public FinePaidStatus getIsFinePaid() {
        return isFinePaid;
    }

    public void setParkedCar(ParkedCar parkedCar) {
        this.parkedCar = parkedCar;
    }

    public void setParkingMeter(ParkingMeter parkingMeter) {
        this.parkingMeter = parkingMeter;
    }

    public void setPoliceOfficer(PoliceOfficer policeOfficer) {
        this.policeOfficer = policeOfficer;
    }

    public void setIsFinePaid(FinePaidStatus isFinePaid) {
        this.isFinePaid = isFinePaid;
    }

    public int calculateFine() {
        int fine = 0;
        int extraMinutes = parkedCar.getMinutesParked() - parkingMeter.getPurchasedTime();
        if (extraMinutes > 0) {
            fine += 25; // initial fine for first hour or part 
            if (extraMinutes > 60) {
                int additionalHours = (int) Math.ceil((extraMinutes - 60) / 60.0);  // additional fine for each additional hour or part 
                fine += additionalHours * 10;
            }
        }
        return fine;
    }
}

