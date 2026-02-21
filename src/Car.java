import com.exceptions.NotWorkEngineException;

public class Car {
    private boolean doesEngineWork;
    public Car() {
        this.doesEngineWork = false;
    }
    public void go() {
        if (!doesEngineWork) {
            throw new NotWorkEngineException("Машина не заведена");
        }
        System.out.println("Машина начала движение");
    }

}
