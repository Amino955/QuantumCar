package quantumcar;

public class Car {

    private Engine engine;
    private int speed = 0;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void start() {
        speed = 0;
        System.out.println("Car started");
        engine.updateSpeed(speed);
    }

    public void stop() {
        speed = 0;
        System.out.println("Car stopped");
        engine.updateSpeed(speed);
    }

    public void accelerate() {
        if (speed < 200) {
            speed += 20;
            System.out.println("Car speed: " + speed);
            engine.updateSpeed(speed);
        } else {
            System.out.println("Max speed reached");
        }
    }

    public void brake() {
        if (speed > 0) {
            speed -= 20;
            System.out.println("Car speed: " + speed);
            engine.updateSpeed(speed);
        }
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
        System.out.println("Engine changed successfully");
    }
}
