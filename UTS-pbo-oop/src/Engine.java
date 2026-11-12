public class Engine {

    // ENCAPSULATION
    private String engineType;
    private double displacement;
    private int horsepower;

    // CONSTRUCTOR
    public Engine(String engineType, double displacement, int horsepower) {
        setEngineType(engineType);
        setDisplacement(displacement);
        setHorsepower(horsepower);
    }

    // Getter untuk mengambil nilai atribut yang private.
    public String getEngineType() { return engineType; }

    public double getDisplacement() { return displacement; }

    public int getHorsepower() {
        return horsepower;
    }

    // Setter sekaligus validasi data.
    private void setEngineType(String engineType) {
        if (engineType == null || engineType.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Jenis mesin tidak boleh kosong."
            );
        }
        this.engineType = engineType.trim();
    }

    private void setDisplacement(double displacement) {
        if (displacement <= 0 || Double.isNaN(displacement)
                || Double.isInfinite(displacement)) {
            throw new IllegalArgumentException(
                    "Kapasitas mesin harus lebih dari 0."
            );
        }
        this.displacement = displacement;
    }

    private void setHorsepower(int horsepower) {
        if (horsepower <= 0) {
            throw new IllegalArgumentException(
                    "Horsepower harus lebih dari 0."
            );
        }
        this.horsepower = horsepower;
    }
}
