package OOP;

public class ThisConstPrg {
    int modelYear;
    String modelName;

    // Constructor with one parameter
    public ThisConstPrg(String modelName) {
        // Call the two-parameter constructor to reuse code and set a default year
        this(2020, modelName);
    }

    // Constructor with two parameters
    public ThisConstPrg(int modelYear, String modelName) {
        // Use 'this' to assign values to the class variables
        this.modelYear = modelYear;
        this.modelName = modelName;
    }

    // Method to print car information
    public void printInfo() {
        System.out.println(modelYear + " " + modelName);
    }

    public static void main(String[] args) {
        // Create a car with only model name (uses default year)
        ThisConstPrg car1 = new ThisConstPrg("Corvette");

        // Create a car with both model year and name
        ThisConstPrg car2 = new ThisConstPrg(1969, "Mustang");

        car1.printInfo();
        car2.printInfo();
    }

}
