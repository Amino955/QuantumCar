package quantumcar;

public class CarFactory {

    public static Car createCar(String type) {

        if (type.equalsIgnoreCase("gas")) {
            return new Car(new GasolineEngine());
        } else if (type.equalsIgnoreCase("electric")) {
            return new Car(new ElectronicEngine());
        } else if (type.equalsIgnoreCase("hybrid")) {
            return new Car(new MixedHybridEngine());
        } else {
            System.out.println("Unknown type, defaulting to gas engine");
            return new Car(new GasolineEngine());
        }
    }
}
