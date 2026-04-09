public class Car {

    // STATE
    private String brand;
    private String colour;
    private int year;
    private double price;

    // CONSTRUCTOR
    public Car(String brand, String colour, int year, double price) {
        this.brand  = brand;
        this.colour = colour;
        this.year   = year;
        this.price  = price;
        this.year = year;
    }

    // GETTERS
    public String getBrand()  { return brand;  }
    public String getColour() { return colour; }
    public int    getYear()   { return year;   }
    public double getPrice()  { return price;  }

    // SETTERS
    public void setBrand(String brand)   { this.brand  = brand;  }
    public void setColour(String colour) { this.colour = colour; }
    public void setYear(int year)        { this.year   = year;   }
    public void setPrice(double price)   { this.price  = price;  }
}

