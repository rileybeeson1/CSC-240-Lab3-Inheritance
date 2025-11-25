package lab3;

import java.util.Scanner;

public class CommissionCalculator {
	private Auto auto;
	private Home home;
	private Life life;

	public CommissionCalculator() {
		this.auto = new Auto();
		this.home = new Home();
		this.life = new Life();
	}
	
	public void Run() {
		Scanner scan = new Scanner(System.in);
		boolean quit = false;
	
		while (!quit) {
			System.out.println("-----------------------------");
			System.out.println("Welcome to Parkland Insurance");
			System.out.println("-----------------------------");
			System.out.println("Enter any of the following:");
			System.out.println("    1) Enter auto insurance policy information");
			System.out.println("    2) Enter home insurance policy information");
			System.out.println("    3) Enter life insurance policy information");
			System.out.println("    4) Compute commission and print auto policy");
			System.out.println("    5) Compute commission and print home policy");
			System.out.println("    6) Compute commission and print life policy");
			System.out.println("    7) Quit");
			String input = scan.nextLine().trim();
			int choice = Integer.parseInt(input);
			switch (choice) {
				case 1:
					enterAutoInfo(scan);
					break;
				case 2:
					enterHomeInfo(scan);
					break;
				case 3:
					enterLifeInfo(scan);
					break;
				case 4:
					auto.computeCommission();
					System.out.println();
					System.out.println(auto);
					break;
				case 5:
					home.computeCommission();
					System.out.println();
					System.out.println(home);
					break;
				case 6:
					life.computeCommission();
					System.out.println();
					System.out.println(life);
					break;
				case 7:
					quit = true;
					break;
				default:
					System.out.println("\nPlease enter a number from 1 to 7.\n");
			}
		}
		scan.close();
	}
	
	private void enterAutoInfo(Scanner scan) {
		System.out.print("Enter first name of insured: ");
		String fn = scan.nextLine().trim();
		System.out.print("Enter last name of insured: ");
        String ln = scan.nextLine().trim();
        System.out.print("Enter make of vehicle: ");
        String make = scan.nextLine().trim();
        System.out.print("Enter model of vehicle: ");
        String model = scan.nextLine().trim();
        System.out.print("Enter amount of liability: $");
        double liability = parseMoney(scan.nextLine().trim());
        System.out.print("Enter amount of collision: $");
        double collision = parseMoney(scan.nextLine().trim());
        System.out.println();
        
        auto.setFirstName(fn);
        auto.setLastName(ln);
        auto.setMake(make);
        auto.setModel(model);
        auto.setLiability(liability);
        auto.setCollision(collision);
	}
	
	private void enterHomeInfo(Scanner scan) {
        System.out.print("Enter first name of insured: ");
        String fn = scan.nextLine().trim();
        System.out.print("Enter last name of insured: ");
        String ln = scan.nextLine().trim();
        System.out.print("Enter house square footage: ");
        int footage = Integer.parseInt(scan.nextLine().trim());
        System.out.print("Enter amount of dwelling: $");
        double dwelling = parseMoney(scan.nextLine().trim());
        System.out.print("Enter amount of contents: $");
        double contents = parseMoney(scan.nextLine().trim());
        System.out.print("Enter amount of liability: $");
        double liability = parseMoney(scan.nextLine().trim());
        System.out.println();

        home.setFirstName(fn);
        home.setLastName(ln);
        home.setFootage(footage);
        home.setDwelling(dwelling);
        home.setContents(contents);
        home.setLiability(liability);
    }
	
	private void enterLifeInfo(Scanner scan) {
        System.out.print("Enter first name of insured: ");
        String fn = scan.nextLine().trim();
        System.out.print("Enter last name of insured: ");
        String ln = scan.nextLine().trim();
        System.out.print("Enter age of insured: ");
        int age = Integer.parseInt(scan.nextLine().trim());
        System.out.print("Enter amount of term: $");
        double term = parseMoney(scan.nextLine().trim());
        System.out.println();

        life.setFirstName(fn);
        life.setLastName(ln);
        life.setAge(age);
        life.setTerm(term);
    }
	
	private double parseMoney(String s) {
        String cleaned = s.replaceAll("[$,]", "");
        return Double.parseDouble(cleaned);
    }

}
