import java.util.Scanner;
	public class GradedTaskActivity3
{
		public static void main(String [] args)
	{
		Scanner console = new Scanner(System.in);
		int SECRET;
		double RATE;

		SECRET=11;
		RATE=12.50;
		
		int num1;
		int num2;
		int newNum;
		String name;
		double hoursWorked;
		double wages;

		num1=32;
		num2=15;
		
		System.out.println("The value of variable num1 is: " + num1);
		System.out.println("The value of variable num2 is: " + num2);

		newNum = 2 * (num1) + num2;
		System.out.println("The value of newNum is: ");
		newNum = newNum + SECRET;
		System.out.println("The updated value of variable newNum is: ");
		
		System.out.println("Enter your last name: ");
		name = console.next();
		
		System.out.println("Enter hoursWorked (0-70)");
		hoursWorked = console.nextDouble();

		wages = RATE * hoursWorked;

		System.out.println("Name: " + name);
		System.out.println("Pay Rate: $ " + RATE);
		System.out.println("hoursWorked: " + hoursWorked);
		System.out.println("Salary: $ " + wages);
	}
}
