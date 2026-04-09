package Problem4;

class CarInstrument {
    private FuelGauge fuelGauge;
    private Odometer odometer;
    private int MILE_PER_GARLON = 24;

    public CarInstrument(FuelGauge fuelGauge, Odometer odometer) {
        this.fuelGauge = fuelGauge;
        this.odometer = odometer;
    }

    public void simulation(int times) {
        // đổ đầy bình
        System.out.println("Full fuel");
        for (int i = 0; i < 15; i++) {
            fuelGauge.puttiingFuel();   
            System.out.println(fuelGauge);
        }
        System.out.println();
        // chạy cứ mỗi 24 km thì giảm 1 fuel
        for (int i = 0; i < times; i++) {
            odometer.incresementMileage();
            int tempmile = odometer.getMileage();
            System.out.println(odometer);
            if (tempmile % MILE_PER_GARLON == 0) {
                fuelGauge.burningFuel();
                System.out.println("Burning "+ fuelGauge);
            }
        }

    }
}