public class TravelCost{
	public double calculateFuel(double distance, double consumption){
		return (distance * consumption) / 100;
	}
	public double calculateFuelCost(double litres, double pricePerLiter){
		return litres * pricePerLiter;
	}
	public double calculateTotalCost(double fuelCost, double tolls){
		return fuelCost + tolls;
	}
	public double calculateCostPerPerson(double totalCost, int people){
		return totalCost/people;
	}
}