package hw.hw_sanjar2;

public class PrimitiveTypes {
    public static void main(String[] args) {
        byte    var1 = 128-1;
        short   var2 = 32768-1;
        int     var3 = 2_147_483_647;
        long    var4 = 9_223_372_036_854_775_807L;

        float   var5 =     1234.5678f;
        double  var6 = 12345678.9012345;

        char    var7 = 65;
        boolean var8 = false;

        // надо byte var1 = 128 - 1; short var2 = 32768 - 1;
        // то есть без дополнительных пробелов

        System.out.printf("""
            var1 = %d
            var2 = %d
            var3 = %d
            var4 = %d
            var5 = %f
            var6 = %f
            var7 = %c
            var8 = %B
        """, var1, var2, var3, var4, var5, var6, var7, var8);
        // текст выводится вправо, надо на один Tab левее
    }
}