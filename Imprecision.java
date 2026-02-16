/**
 * This program illustrates imprecision when
 * using large numbers.
 * @author Jon Cesena
 * @since 2/8/2026
 * @version v1.1
 */

public class Imprecision
{
    public static void main(String[] args)
    {
       double x;
       double y, z;
       x = 12345.6789e200;
       y = 1/x;
       z = x*y;
       System.out.println("The value of x is: " + x);
       System.out.println("The value of y is: " + y);
       System.out.println("The value of z (x*y) is: " + z);
       System.out.println("The value of 1 - z is: " + (1 - z));
    }
}