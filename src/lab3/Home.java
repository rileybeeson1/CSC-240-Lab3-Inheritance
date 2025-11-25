package lab3;

public class Home extends Policy{
	// instance variables
    private int footage;
    private double dwelling;
    private double contents;
    private double liability;
    
    // constructors
    public Home() {
    		super();
    		this.footage = 0;
    		this.dwelling = 0.0;
    		this.contents = 0.0;
    		this.liability = 0.0;
    }
    
    public Home(String firstName, String lastName, int squareFootage, double dwelling, double contents, double liability) {
    	super(firstName, lastName);
		this.footage = squareFootage;
		this.dwelling = dwelling;
		this.contents = contents;
		this.liability = liability;
    }
    
    // set methods
    public void setFootage(int squareFootage) { this.footage = squareFootage; }
    public void setDwelling(double dwelling) { this.dwelling = dwelling; }
    public void setContents(double contents) { this.contents = contents; }
    public void setLiability(double liability) { this.liability = liability; }
    
    // get methods
    public int getFootage() { return footage; }
    public double getDwelling() { return dwelling; }
    public double getContents() { return contents; }
    public double getLiability() { return liability; }
    
    // compute commission
    @Override
    public void computeCommission() {
        this.commission = (liability * 0.30) + ( (dwelling + contents) * 0.20);
    }

    // toString/Print method
    @Override
    public String toString() {
        return "Home Policy\n-----------" +
               "\nName: " + firstName + " " + lastName +
               "\nFootage: " + footage +
               String.format("\nDwelling: $%,.2f", dwelling) +
               String.format("\nContents: $%,.2f", contents) +
               String.format("\nLiability: $%,.2f", liability) +
               String.format("\nCommission: $%,.2f\n", commission);
    }
    
}
