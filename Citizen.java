/**
 * This is the citizen class which creates a citizen
 *
 * @author Jacob Ricketts
 * @version 1.0
 * @since 12/10/2026
 */
public class Citizen
{
    private String firstName;
    private String lastName;
    
    
    
    /**
     * Constructor for the citizen class with default constructors of no name for the first and last
     */
    public Citizen(){
        firstName = "No Name";
        lastName = "No Name";
    }
    
    
    /**
     * Constructor for the citizen class which takes in a name and last name;
     * @param inFirst the first name
     * @param inLast the last name
     */
    public Citizen(String inFirst, String inLast){
        this.firstName = inFirst;
        this.lastName = inLast;
    }
    
    
    /**
     * Setter for the first name
     * @param inFirst the name to set as the first name
     */
    public void setFirstName(String inFirst){
        this.firstName = inFirst;
    }
    
    /**
     * Returns the first name
     * 
     * @return the person's last name
     */
    public String getFirstName(){
        return firstName;
    }
    
    /**
     * Sets the person's last name
     * 
     * @param inlast the person's last name to be set
     */
    public void setLastName(String inLast){
        this.lastName = inLast;
    }
    
    /**
     * Returns the person's last name
     * 
     * @return the person's last name
     */
    public String getLastName(){
        return lastName;
    }
    
    /**
     * Returns the person's first and last name
     * 
     * @return the person's first and last name.
     */
    public String toString(){
        return firstName + " " + lastName;
    }
    

    
}