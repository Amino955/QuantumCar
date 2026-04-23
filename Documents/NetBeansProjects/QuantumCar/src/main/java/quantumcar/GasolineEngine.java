package quantumcar;
public class GasolineEngine implements Engine {

    private int speed = 0;

    @Override
    public void increase() {
        speed++;
    }

    @Override
    public void decrease() {
        if (speed > 0) {
            speed--;
        }
    }

    @Override
    public void updateSpeed(int carSpeed) {
        System.out.println("Gas engine running at car speed: " + carSpeed);
    }
}
