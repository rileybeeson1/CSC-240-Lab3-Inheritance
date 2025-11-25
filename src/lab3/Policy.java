package lab3;

public abstract class Policy
{
	protected String firstName;
	protected String lastName;
	protected double commission;
	
	public Policy()
	{
		this.firstName = "";
		this.lastName = "";
		this.commission = 0.0;
	}
	
	public Policy(String firstName, String lastName)
	{
		this.firstName = firstName;
		this.lastName = lastName;
		this.commission = 0.0;
	}
	
	public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public double getCommission() { return commission; }
    
    public abstract void computeCommission();
    
    
}