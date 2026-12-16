public class House
{
    //create 4 instance variables (one String, one boolean, two integers)
    private String address;
    private Boolean forsale;
    private int bedrooms;
    private int sqrft;

    //create a default constructor
    public House() {
        address = "1234 Apple Rd";
        forsale = true;
        bedrooms = 2;
        sqrft = 800;
    }

    //create a constructor
    public House(String a, Boolean s, int r, int f) {
        address = a;
        forsale = s;
        bedrooms = r;
        sqrft = f;
    }

    //create 4 accessors/"Getters"
    public String getAddress() {
        return "The address for this house is " + address + ".";
    }

    public String isForSale() {
        String temp = "";
        if (forsale == true) {
            temp = "This house is for sale.";
        } else {
            temp = "This house isn't for sale.";
        }

        return temp;
    }

    public String getBedrooms() {
        return "This house has " + bedrooms + " bedrooms.";
    }

    public String getSqrft() {
        return "This house has " + sqrft + "square feet.";
    }

    //create 4 mutators/"Setters"
    public void setAddress(String a) {
        address = a;
    }

    public void setForSale(Boolean b) {
        forsale = b;
    }

    public void setBedrooms(int r) {
        bedrooms = r;
    }
     
    public void setSqrft(int s) {
        sqrft = s;
    }

    //create a toString method
    public String toString() {
        String sale = "";

        if (forsale == true) {
            sale = "for sale";
        } else {
            sale = "not for sale";
        }

        return address + " is " + sale + ", has " + bedrooms + " bedroom(s) " + ", and is " + sqrft + " square feet.";
    }

    //create a .equals method
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }

        House other = (House) obj;
        
        return this.address.equals(other.address) &&
            this.forsale.equals(other.forsale) &&
            this.bedrooms == other.bedrooms &&
            this.sqrft == other.sqrft;
    }

    //public int printShowingSchedule(int startHour, int endHour, int showingMinutes)
    /*create a method that prints the showing schedule
    * by asking the user for a showing start time, showing
    * end time, and how long each showing will last. Return the
    * number of possible showings during that time frame.
    */
    public String printShowingSchedule(int startHour, int endHour, int showingMinutes) {
        int time = endHour - startHour;

        int showings = (int) time*60 / showingMinutes;

        return "You can have " + String.valueOf(showings) + " showings between " + String.valueOf(startHour) + " and " + String.valueOf(endHour) + ".";
    }
}