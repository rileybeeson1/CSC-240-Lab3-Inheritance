package lab3;

public class Life extends Policy{
	// instance variables
    private int age;
    private double term;
    private double commission;
    
    // constructors
    public Life() {
	    super();
        this.age = 0;
        this.term = 0.0;
    }
    
    public Life(String firstName, String lastName, int age, double term) {
    	super(firstName, lastName);
        this.age = age;
        this.term = term;
    }
    
    // set methods
    public void setAge(int age) { this.age = age; }
    public void setTerm(double term) { this.term = term; }
    
    // get methods
    public int getAge() { return age; }
    public double getTerm() { return term; }
    
    // compute commission
    @Override
    public void computeCommission() {
        commission = term * 0.20;
    }
    
    // toString/Print method
    @Override
    public String toString() {
        return "Life Policy\n-----------" +
               "\nName: " + firstName + " " + lastName +
               "\nAge: " + age +
               String.format("\nTerm: $%,.2f", term) +
               String.format("\nCommission: $%,.2f\n", commission);
    }


}
