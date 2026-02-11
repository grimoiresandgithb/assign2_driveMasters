package problemDomain;

public abstract class Vehicle implements Rentable {
	
	// shared attributes
	private long carID;
	private String vehicleType;
	private String subtype;
	private int speed;
	private double fuel;
	private int seats;
	private int year;
	private String driveTrain;
	private int price;
	private int quantity; // needed for availability
	
	// constructor
	public Vehicle(long carID, String vehicleType, String subtype, int speed, double fuel,
					int seats, int year, String driveTrain, int price, int quantity) {
		this.carID = carID;
		this.vehicleType = vehicleType;
		this.subtype = subtype;
		this.speed = speed;
		this.fuel = fuel;
		this.seats = seats;
		this.year = year;
		this.driveTrain = driveTrain;
		this.price = price;
		this.quantity = quantity;
	}
	
	// getters
	
	public long getCarID() { return carID;}
	public String getVehicleType() { return vehicleType; }
	public String getSubtype() { return subtype; }
	public int getSpeed() { return speed; }
	public double getFuel() { return fuel; }
	public int getSeats() { return seats; }
	public String getDriveTrain() { return driveTrain; }
	public int getPrice() { return price; }
	public int getQuantity() { return quantity; }
	
	// setters
	public void setCarID(long carID) { this.carID = carID; }
	public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }
	public void setSubtype(String subtype) { this.subtype = subtype; }
	public void setSpeed(int speed) { this.speed = speed; }
	public void setFuel(double fuel) { this.fuel = fuel; }
	public void setSeats(int seats) { this.seats = seats; }
	public void setYear(int year) { this.year = year; }
	public void setDriveTrain(String driveTrain) { this.driveTrain = driveTrain; }
	public void setPrice(int price) { this.price = price; }
	public void setQuantity(int quantity) { this.quantity = quantity; }
	
	
	@Override
	public boolean isAvailable() {
		return quantity > 0;
	}
	
	@Override
	public void checkout() {
		if (quantity > 0) {
			quantity--;
		}
	}
	
	@Override
	public abstract String toString();
	
}
