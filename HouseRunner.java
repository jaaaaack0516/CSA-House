public class HouseRunner
{
    public static void main(String[] args)
    {
        
        //create 3 house objects (one with default values)
        House normal = new House();
        House mansion = new House("2153 Kingfisher Ave", true, 8, 8000);
        House lake = new House("9178 Blue Lagoon Rd", false, 3, 1200);
        
        //compare two houses to each other and print the result
        System.out.println(lake.equals(mansion));
        
        //print one of the houses' instance variables
        System.out.println(mansion.getBedrooms());

        //change an instance variable for one of the houses
        lake.setForSale(true);

        //print one of the houses' descriptions
        System.out.println(normal);

        System.out.println(lake.printShowingSchedule(8, 13, 30));
    }
}

/* Question 1: Methods and Control Structures—
* You’ll be asked to write program code to create objects
* of a class and call methods, and satisfy method specifications
* using expressions, conditional statements, and iterative statements.
*/

/* Question 2: Class Design— 
* You’ll be asked to write program code to define
* a new type by creating a class and satisfy method
* specifications using expressions, conditional statements,
* and iterative statements. 
*/