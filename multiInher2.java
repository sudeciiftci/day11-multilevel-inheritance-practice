class EnergySource {
    private String sourceName;
    private double basePower;

    public EnergySource(String sourceName, double basePower) {
        this.sourceName = sourceName;
        this.basePower = basePower;
    }

    double calculateBaseEnergy(int hours) {
        return this.basePower * hours;
    }

    void showSource() {
        System.out.println("Source: " + this.sourceName);
    }

    double getBasePower() {
        return basePower;
    }
}

class RenewableEnergy extends EnergySource {

    private double efficiency;

    public RenewableEnergy(String sourceName, double basePower, double efficiency) {
        super(sourceName, basePower);
        this.efficiency = efficiency;
    }

    double calculateEffectiveEnergy(int hours) {
        return super.getBasePower() * hours * efficiency;
    }

    double getEfficiency() {
        return efficiency;
    }

    void showEfficiency() {
        System.out.println("Efficiency: " + this.efficiency);
    }
}

class SolarPlant extends RenewableEnergy {

    private int sunlightHours;

    public SolarPlant(String sourceName, double basePower, double efficiency, int sunlightHours) {
        super(sourceName, basePower, efficiency);
        this.sunlightHours = sunlightHours;
    }

    double calculateDailyProduction() {
        return super.getBasePower() * sunlightHours * super.getEfficiency();
    }

    void compareWithBase(int hours) {
        double baseEnergy = calculateBaseEnergy(hours);
        double solarEnergy = calculateDailyProduction();

        if (baseEnergy > solarEnergy) {
            System.out.println("Base energy is higher.");
        } else {
            System.out.println("Solar production is higher.");
        }
    }
}

public class multiInher2 {
    public static void main(String[] args) {

        SolarPlant solarPlant = new SolarPlant("Solar Panel", 10, 0.8, 6);

        solarPlant.showSource();
        solarPlant.showEfficiency();

        System.out.println("Base Energy: " + solarPlant.calculateBaseEnergy(6));
        System.out.println("Effective Energy: " + solarPlant.calculateEffectiveEnergy(6));
        System.out.println("Daily Production: " + solarPlant.calculateDailyProduction());

        solarPlant.compareWithBase(6);
    }
}