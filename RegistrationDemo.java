/**
 * Driver for the car owner, citizen, and registration methods.
 *
 * @author Jacob Ricketts
 * @version 1.0
 * @since 12/10/2026
 */
public class RegistrationDemo
{
    
    
    public static void main(String[] args) throws java.io.IOException {
        int size;
        RegistrationsMethods dmv = new RegistrationsMethods();
        dmv.setFileNames();
        size = dmv.getArraySize();
        CarOwner[] ltState = new CarOwner[size];
        dmv.processTextToArray(ltState);
        dmv.printArrayToFile("List of Car Owners", ltState);
        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile("Owners with Expired Registration", overdue);
        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);
        System.out.println(dmv.getOutputFileName());
        
        
        
    }

}