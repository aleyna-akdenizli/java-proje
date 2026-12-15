package javaders;

import java.util.Scanner;

public class EmployeDriver {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Name: ");
		String name = scanner.nextLine();

		System.out.print("Salary: ");
		double salary = scanner.nextDouble();

		System.out.print("Work Hours: ");
		double workHours = scanner.nextDouble();

		System.out.print("Hire Year: ");
		double hireYear = scanner.nextDouble();

		scanner.close();

		Employe employes = new Employe(name, salary, workHours, hireYear);

		double taxAmount = employes.tax(0);
		double bonusAmount = employes.bonus(0);
		double raiseAmount = employes.raiseSalary(0);

		double salaryWithTaxAndBonus = employes.salary - taxAmount + bonusAmount;
		double totalSalaryWithRaise = employes.salary + raiseAmount;

		System.out.println(employes);
		System.out.println("Salary with tax and bonus: " + salaryWithTaxAndBonus);
		System.out.println("Total Salary with the raise of salary: " + totalSalaryWithRaise);
	}
}