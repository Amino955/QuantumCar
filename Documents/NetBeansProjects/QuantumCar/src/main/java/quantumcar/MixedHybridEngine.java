package quantumcar;
public class MixedHybridEngine implements Engine {

    private GasolineEngine gasEngine = new GasolineEngine();
    private ElectronicEngine electricEngine = new ElectronicEngine();

    @Override
    public void increase() {
        // not used
    }

    @Override
    public void decrease() {
        // not used
    }

    @Override
    public void updateSpeed(int carSpeed) {
        if (carSpeed < 50) {
            System.out.println("Hybrid using Electric Engine");
            electricEngine.updateSpeed(carSpeed);
        } else {
            System.out.println("Hybrid using Gas Engine");
            gasEngine.updateSpeed(carSpeed);
        }
    }
}
