public class Main {                    // ← different name, different file
    public static void main(String[] args) {

        Car myCar = new Car("Mustang", "Grey", 2026, 959000.00);
        Car BoityCar = new Car("Lamborghini", "Maroon", 2026, 850000.00);

        System.out.println(myCar.getBrand());   // Mustang
        System.out.println(myCar.getColour());  // Grey
        System.out.println(myCar.getYear());    // 2026
        System.out.println(myCar.getPrice());   // 950000.0
        System.out.println(BoityCar.getBrand());

        myCar.setColour("Matte Marron Black");
        BoityCar.setBrand("Bentley");
        System.out.println(BoityCar.getBrand());
        myCar.setPrice(980000.00);
        BoityCar.setYear(2027);
        System.out.println(myCar.getColour());  // Matte Black
        System.out.println(myCar.getPrice());   // 980000.0
    }
}
