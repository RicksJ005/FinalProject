import java.util.*;
import java.io.*;
/**
 * Registration methods can set the file name of the registration csv, where to output its data, processes text, and can find out who has expired and near due registration
 *
 * @author Jacob Ricketts
 * @version 1.0
 * @since 12/10/2026
 */



public class RegistrationsMethods
{

    private String inputFileName;
    private String outputFileName;
    
    private final int REG_MONTH = 4;
    private final int REG_YEAR = 2025;
    
    /**
     * Allows user to enter the path to the registration file and which file to output the data to.
     */
    public void setFileNames(){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the path to the registrations.csv file (ie c:/tmp/registration.csv): ");
        inputFileName = scanner.nextLine();
        
        File file = new File(inputFileName);
        
        while(file.exists() != true){
            System.out.print("Enter the path to the registrations.csv file (ie c:/tmp/registration.csv): ");
            inputFileName = scanner.nextLine();
            file = new File(inputFileName);
        }
        
        System.out.print("Enter the path where output.txt should be saved (ie c:/tmp/output.txt): ");
        outputFileName = scanner.nextLine();
        
        System.out.println("The output file can be found at: " + outputFileName);
        
        
        
    }
    
    /**
     * Gets the size of the array
     * 
     * @return the size of the array.
     * @throws IOException if the input file cannot be opened
     */
    public int getArraySize() throws IOException{
        int i = 0;
        File file = new File(inputFileName);
        Scanner scanner = new Scanner(file);
        scanner.nextLine();
        while (scanner.hasNextLine() == true){
            i++;
            scanner.nextLine();
        }
        scanner.close();
        return i;
        
    }
    
    /**
     * Processes the csv into an array, with integer values for the month and year
     * 
     * @param inArray the array to fill with car owners
     * @throws IOException if the input file cannot be opened
     */
    public void processTextToArray (CarOwner[] inArray) throws IOException{
        int i = 0;
        File file = new File(inputFileName);
        Scanner scanner = new Scanner(file);
        scanner.nextLine();
        int month;
        int year;
        while(scanner.hasNextLine() == true){
            String temparray[] = scanner.nextLine().split(",");
            month = Integer.parseInt(temparray[3]);
            year = Integer.parseInt(temparray[4]);
            CarOwner carArray = new CarOwner(temparray[1], temparray[0], temparray[2], month, year);
            inArray[i] = carArray;
            i++;
            
        }
        scanner.close();
    }
    
    /**
     * Prints the array to the output file, with a heading and owners
     * 
     * @param inMsg the heading
     * @param inArray the owners to print
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray){
        try {
            FileWriter file = new FileWriter(outputFileName, true);
            PrintWriter writer = new PrintWriter(file);
            writer.println(inMsg);
            for(CarOwner x : inArray){
                writer.println(x);
            }
            writer.println();
            writer.close();
        }
        catch(IOException e) {
            System.out.println("Could not write the report.");
        }
        
        
    }
    
    /**
     * Finds owners whose registration are over 12 months old.
     * 
     * @param inArray the array to check
     * @return the owners with expired registrations
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray){
        int monthsTotal = (REG_YEAR * 12) + REG_MONTH;
        int counter = 0;
        for (CarOwner O: inArray) {
            if ((monthsTotal - ((O.getYear()*12) + O.getMonth())) >12){
                counter++;
            }
        }
        
        CarOwner[] car = new CarOwner[counter];
        int i = 0;
        
        for (CarOwner O: inArray){
            if ((monthsTotal - ((O.getYear()*12) + O.getMonth())) >12){
                car[i] = O;
                i++;
            }
        }
        
        return car;
    }
    
    /**
     * Finds owners whose registrations are 10 through 12 months old
     * 
     * @param inArray the array to check
     * @return the owners whose registrationsare near due
     */
    public CarOwner[]flagAlmostDueOwners(CarOwner[] inArray){
        int monthsTotal = (REG_YEAR * 12) + REG_MONTH;
        int counter = 0;
        for (CarOwner O: inArray) {
            if (((monthsTotal - ((O.getYear()*12) + O.getMonth())) >= 10) && (((monthsTotal - ((O.getYear()*12) + O.getMonth())) <= 12))){
                counter++;
            }
        }
        
        CarOwner[] almostOverdue = new CarOwner[counter];
        int i = 0;
        
        for (CarOwner O: inArray){
            if (((monthsTotal - ((O.getYear()*12) + O.getMonth())) >= 10) && (((monthsTotal - ((O.getYear()*12) + O.getMonth())) <= 12))){
                almostOverdue[i] = O;
                i++;
            }
        }
        
        return almostOverdue;
    }
    
    /**
     * Gets the path selected for the output.
     * 
     * @return the path to the output file.
     */
    public String getOutputFileName(){
        return outputFileName;
    }
    

}