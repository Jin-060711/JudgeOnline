import java.util.Scanner;
public class Main{
	public static void  main(String[] args){
		Scanner sc = new Scanner(System.in);
		menu();
		int opt = sc.nextInt();
		
		switch(opt){
			case 1:
				System.out.println("Enter distance (km):");
				double distance = sc.nextDouble();
				System.out.println("Enter consumption(litres/100 km):");
				double consumption = sc.nextDouble();
				double fuel = TravelCost.calculateFuel(distance, consumption);
				System.out.printf("Fuel consumption is: %.2f",fuel);
				break;
			case 2:
				System.out.println("Enter Liters:");
				double liters = sc.nextDouble();
				System.out.println("Enter the Price per Liters");
				double pricePerLiter = sc.nextDouble();
				double fuelCost = TravelCost.calculateFuelCost(liters, pricePerLiter);
				System.out.printf("Fuel cost is: %.2f",fuelCost);;
				break;
			case 3:
				System.out.println("Enter tolls:");
				double tolls = sc.nextDouble();
				double totalCost = TravelCost.calculateTotalCost(fuelCost, tolls);
				System.out.printf("Fuel consumption is: %.2f" ,totalCost);
				break;
			case 4:
				System.out.println("Enter people");
				int people = sc.nextInt();
				double costPerPerson = TravelCost.calculateCostPerPerson(totalCost, people);
				System.out.printf("Fuel consumption is: %.2f" ,costPerPerson);
				break;
			case 0:
				break;
			default:
				break;
		}
	} 
	public static void menu(){
		System.out.println("TRAVEL COST CALCULATOR");
		System.out.println("1. Calculate fuel consumption");
		System.out.println("2. Calculate fuel cost");
		System.out.println("3. Calculate total trip cost");
		System.out.println("4. Calculate cost per person");
		System.out.println("0. Quit");
		System.out.println("Choose an option:");
	}
}