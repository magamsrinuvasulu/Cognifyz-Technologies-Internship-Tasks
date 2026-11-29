
import java.util.*;
public class TemperatureConverter {
	public static void main(String[] arsg) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Temperature:");
		double temp=sc.nextDouble();
		double fahrenheit=(temp*1.8)/32;
		System.out.println("Celsius:"+temp);
		System.out.println("Fahrenheit"+fahrenheit);
	}
}
