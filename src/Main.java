import com.exceptions.AgeLimitException;
import com.exceptions.MyException;
import com.exceptions.NotWorkEngineException;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.TreeMap;

public class Main {

    public static void main(String[] args) {
        System.out.println("====================NullPointerEx====================");
        doFirst();

        System.out.println("====================IndexOutOfBounds====================");
        doSecond();

        System.out.println("====================Свой Exception====================");
        doThird();

        System.err.println("====================Свой RuntimeException====================");
        doFourth();

        System.err.println("====================JDK Exception catch====================");
        doFifth();

        System.err.println("====================Random Exception====================");
        doSixth();
    }

    public static void doFirst() {
        String name = null;
        try {
            System.out.println(name.toLowerCase());
        } catch (NullPointerException e) {
            System.out.println("Строка пустая");
        }
    }

    public static void doSecond() {
        int[] nums = new int[5];
        try {
            nums[nums.length] = 10;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Выход за рамки массива");
        }
    }

    public static void doThird() {
        try {
            checkAge();
        } catch (AgeLimitException e) {
            e.printStackTrace();
        }
    }

    public static void checkAge() throws AgeLimitException {
        throw new AgeLimitException();
    }

    public static void doFourth() {
        Car car = new Car();
        try {
            car.go();
        } catch (NotWorkEngineException e) {
            e.printStackTrace();
        }
    }

    public static void doFifth() {
        try {
            try {
                throw new IOException();
            } catch (IOException e) {
                throw new MyException(e);
            }
        }catch (MyException e) {
            e.printStackTrace();
        }
    }

    public static void doSixth() {
        try {
            throwRandEx();
        } catch (ArrayIndexOutOfBoundsException | ArithmeticException | NullPointerException e) {
            e.printStackTrace();
        }
    }

    public static void throwRandEx() throws ArrayIndexOutOfBoundsException, ArithmeticException, NullPointerException {
        int randNum = (int) (Math.random() * 3);
        if (randNum == 0) {
            throw new ArrayIndexOutOfBoundsException();
        } else if (randNum == 1) {
            throw new ArithmeticException();
        }
        throw new NullPointerException();
    }
}
