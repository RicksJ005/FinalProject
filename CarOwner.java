/**
 * This class creates a car owner, who is a citizen ( an extension of the citizen class), with info on their name, license, and month and year of registration
 *
 * @author Jacob Ricketts
 * @version 1.0
 * @since 12/10/2026
 */
public class CarOwner extends Citizen
{
    
    private String license;
    
    private int month;
    
    private int year;
    
    
    /**
     * Constructor for the CarOwner objects, calls on its parent and this will set the license as N/A, and month and year as 0
     */
    public CarOwner(){
        super();
        license =  "Not Assigned";
        month = 0;
        year = 0;
    }
    
    
    /**
     * Constructor for the car owner with inputted parameters.
     * 
     * @param inFirst the person's first name
     * @param inLast the person's last name
     * @param inLicense the person's drivers license
     * @param inMonth the person's registration month;
     * @param inYear the person's registration year;
     */
    public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear){
        super(inFirst, inLast);
        this.license = inLicense;
        this.month = inMonth;
        this.year = inYear;
    }
    
    
    /**
     * Sets the license number
     * 
     * @param inLicense their license number
     */
    public void setLicense(String inLicense){
        this.license = inLicense;
    }
    
    /**
     * Returns the person's license number
     * 
     * @return their license number
     */
    public String getLicense(){
        return license;
    }
    
    /**
     * Sets the person's registration month
     * 
     * @return their registration month
     */
    public void setMonth(int inMonth){
        this.month = inMonth;
    }
    
    /**
     * Returns the registration month
     * 
     * @return the registration month
     */
    public int getMonth(){
        return month;
    }
    
    /**
     * Sets the year of registration
     * 
     * @return the registration year
     */
    public void setYear(int inYear){
        this.year = inYear;
    }
    
    /**
     * Returns the year of registration
     * 
     * @return the registration year
     */
    public int getYear(){
        return year;
    }
    
    /**
     * Returns the car owner's name and info
     * 
     * @reutrn the car owner's name, license, + month and year of registration
     */
    public String toString(){
        return super.toString() + "\t\t" + license + "\t\t" + month + "/" + year;
    }
    
}