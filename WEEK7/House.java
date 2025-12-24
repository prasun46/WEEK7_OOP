package WEEK7;


/**
 * Write a description of class House here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class House
{
    int houseID;
    String color;
    Float area;
    String Address;
    int number_of_floor;
    
    String size_check()
    {
        if(number_of_floor > 3)
        {
            return"big house";
        }
        return "small house";
    }
    
}