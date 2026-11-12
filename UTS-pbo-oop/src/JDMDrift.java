public class JDMDrift extends JDMCar {
    private int steeringAngle;
    private String differentialType;

    public JDMDrift(String brand, String model, int year, Engine engine, int steeringAngle, String differentialType) {
        super(brand, model, year, engine);
        this.steeringAngle = steeringAngle;
        this.differentialType = differentialType;
    }

    public void initiateDrift() {
        System.out.println(getBrand() + " " + getModel() + " dirancang untuk melakukan teknik drift dengan sudut kemudi " + steeringAngle + " derajat");
    }

    public void displayJDMDriftInfo() {
        System.out.println("Type              : " + getCarType());
        System.out.println("Brand             : " + getBrand());
        System.out.println("Model             : " + getModel());
        System.out.println("Tahun             : " + getYear());
        System.out.println("Steering Angle    : " + steeringAngle + "°");
        System.out.println("Differential      : " + differentialType);
    }

    @Override
    public String getCarType() {
        return "JDM Drift";
    }
}