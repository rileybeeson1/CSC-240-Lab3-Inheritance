package lab3;

public class Auto extends Policy{
	// instance variables
	private String make;
	private String model;
	private double liability;
	private double collision;
	
	// constructors
	public Auto() {
        super();
        this.make = "";
        this.model = "";
        this.liability = 0.0;
        this.collision = 0.0;
    }
	
	public Auto(String firstName, String lastName, String make, String model, double liability, double collision) {
		super(firstName, lastName);
		this.make = make;
		this.model = model;
		this.liability = liability;
		this.collision = collision;
	}
	
	// set methods
    public void setMake(String make) { this.make = make; }
    public void setModel(String model) { this.model = model; }
    public void setLiability(double liability) { this.liability = liability; }
    public void setCollision(double collision) { this.collision = collision; }
    
    // get methods
    public String getMake() { return make; }
    public String getModel() { return model; }
    public double getLiability() { return liability; }
    public double getCollision() { return collision; }

    // compute commission
    @Override
	public void computeCommission() {
		this.commission =  (liability + collision) * 0.30;
	}
	
	// toString/print method
	@Override
	public String toString() {
		return "Auto Policy\n-----------" +
	               "\nName: " + firstName + " " + lastName +
	               "\nMake: " + make +
	               "\nModel: " + model +
	               String.format("\nLiability: $%,.2f", liability) +
	               String.format("\nCollision: $%,.2f", collision) +
	               String.format("\nCommission: $%,.2f\n", commission);
	}
}