import java.util.*;
public class GradedTaskActivity2
{
	public static void main(String [] args)
	{
		Scanner console = new Scanner(System.in);
		int length;
		System.out.println("Enter the length: ");
		length = console.nextInt();
		System.out.println();

		int width;
		System.out.println("Enter the width: ");
		width = console.nextInt();
		System.out.println();

		int area;
		area = length * width;				
		System.out.println("Area = " + area);

		int perimeter;
		perimeter = 2 * (length + width);
		System.out.println("Perimeter = " + perimeter);
	}
}