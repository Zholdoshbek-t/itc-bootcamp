package classwork.exceptions;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Main {

    static String service() throws FileNotFoundException {
        return repository();
    }

    static String repository() throws FileNotFoundException {
        return readFile();
    }

    static String readFile() throws FileNotFoundException {
        FileReader reader = new FileReader("data.txt");
        return "data";
//        try {
//            FileReader reader = new FileReader("data.txt");
//            return "data";
//        } catch (FileNotFoundException e) {
//            System.out.println(e.getMessage());
//        }
//        return "Read failed";
    }

    public static void main(String[] args) throws FileNotFoundException {
//        System.out.println(10 / 0);

//        String data = service();

//        int number = getNumber();
//        System.out.println(number);

        Exception exception = null;
        Error error = null;
        try {
//            int result = 10 / 0;
            String text = "text";
//            System.out.println(text.length());
        } catch (NullPointerException | ArithmeticException | IllegalStateException e) { // Multi-catch
            System.out.println("Ошибка данных");
            System.out.println(e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException");
        } catch (Exception e) {
            System.out.println("Exception caught");
        } catch (Error e) {
            System.out.println("Error caught");
        } catch (Throwable e) {
            System.out.println("Throwable caught");
        } finally {
//            System.out.println("Final message");
        }
    }
//    public static void main(String[] args) {
//        int a = 10;
//        int b = 0;
//        try {
//            int result = a / b;
//            System.out.println(result);
//        } catch (ArithmeticException arithmeticExceptionObject) {
//            System.out.println(arithmeticExceptionObject.getMessage());
//            System.out.println(arithmeticExceptionObject.getClass().getName());
//            System.out.println("Нельзя делить на ноль");
//        }
//        System.out.println("Программа продолжает работу");
//    }

    static int getNumber() {
        try {
            return 10;
        } finally {
            return 20;
        }
    }
}
