package hw.hw_sanjar2;

public class CastingLab {
    public static void main(String[] args) {
        int intVal1 = 9;
        double fltVal1 = intVal1;       // fltVal1 = 9.0

        double fltVal2 = 9.81;
        int intVal2 = (int) fltVal2;    // intVal2 = 9

        int intVal3 = 130;
        byte bytVal3 = (byte) intVal3;  //  bytVal3 = -126

        System.out.println(fltVal1);
        System.out.println(intVal2);
        System.out.println(bytVal3);
    }
}