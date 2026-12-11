
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {

            // ========================== REGULAR CAR ==========================
            // ==================== MOBIL JDM ====================
            Engine engine1 = new Engine("Inline-6", 2.6, 280);
            JDMCar jdm = new JDMCar("Nissan", "Skyline GT-R R34", 2002, engine1);
            Modification turbo = new Modification("Twin Turbo Upgrade", jdm, 150000000);

            // ==================== MUSCLE CAR ====================
            Engine engine2 = new Engine("V8", 5.0, 450);
            MuscleCar muscle = new MuscleCar("Ford", "Mustang GT", 2024, engine2);
            Modification supercharger = new Modification("Supercharger Upgrade", muscle);

            // ==================== EUROPEAN CAR ====================
            Engine engine3 = new Engine("Inline-6", 3.0, 473);
            EuropeanCar european = new EuropeanCar("BMW", "M3", 2024, engine3);
            Modification bodyKit = new Modification("Carbon Fiber Body Kit", european);

            // ========================== RACING CAR ==========================
            // ==================== MUSCLE NASCAR ====================
            Engine engineNASCAR = new Engine("V8 NASCAR Spec", 5.8, 750);
            MuscleNASCAR nascarCar = new MuscleNASCAR("Ford", "Mustang NASCAR", 2023, engineNASCAR, 5, true);
            Modification nascarMod = new Modification("Roll Cage Professional", nascarCar, 25000000);

            // ==================== JDM DRIFT ====================
            Engine engineDrift = new Engine("2JZ-GTE Tuned", 3.0, 600);
            JDMDrift driftCar = new JDMDrift("Nissan", "Silvia S15", 2002, engineDrift, 55, "2-Way LSD");
            Modification driftMod = new Modification("Hydraulic Handbrake", driftCar);

            // ==================== EUROPEAN RALLY ====================
            Engine engineRally = new Engine("Turbo Inline-4", 1.6, 300);
            EuropeanRally rallyCar = new EuropeanRally("Skoda", "Fabia RS", 2023, engineRally, "Gravel Suspension", true);
            Modification rallyMod = new Modification("Rally mud flaps", rallyCar);

            // IMPLEMENTASI LIST
            List<Car> carList = new ArrayList<>();
            carList.add(jdm);
            carList.add(muscle);
            carList.add(european);
            carList.add(nascarCar);
            carList.add(driftCar);
            carList.add(rallyCar);

            List<Modification> modificationList = new ArrayList<>();
            modificationList.add(turbo);
            modificationList.add(supercharger);
            modificationList.add(bodyKit);
            modificationList.add(nascarMod);
            modificationList.add(driftMod);

            System.out.println("=========================================================================================");
            System.out.println("|                           MENAMPILKAN INFORMASI SEMUA MOBIL                           |");
            System.out.println("=========================================================================================");

            for (Car mobil : carList) {
                System.out.println("\n======================= " + mobil.getCarType() + " =======================");
                mobil.tampilkanInfo();
            }

            System.out.println("\n\n=========================================================================================");
            System.out.println("|                           MENAMPILKAN INFORMASI MODIFIKASI                            |");
            System.out.println("=========================================================================================");

            for (Modification modification : modificationList) {
                System.out.println("\n======================= " + modification.getModificationName() + " =======================");
                modification.tampilkanInfo();
            }

            System.out.println("\n\n=========================================================================================");
            System.out.println("|                                INFORMASI MOBIL RACING                                 |");
            System.out.println("=========================================================================================");

            System.out.println("\n======================= INFO MUSCLE NASCAR =======================");
            nascarCar.displayMuscleNascarInfo();
            nascarCar.tuneForOvalTrack();

            System.out.println("\n======================= INFO JDM DRIFT =======================");
            driftCar.displayJDMDriftInfo();
            driftCar.initiateDrift();

            System.out.println("\n======================= INFO EUROPEAN RALLY =======================");
            rallyCar.displayEuropeanRallyInfo();
            rallyCar.switchDriveMode("Tanah Berkerikil (Gravel)");

            System.out.println("\n====================");
            System.out.println("Total Modifikasi: " + Modification.getTotalModification());

        } catch (IllegalArgumentException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());

        } catch (NullPointerException e) {
            System.out.println("Data tidak boleh kosong.");
        }
    }
}