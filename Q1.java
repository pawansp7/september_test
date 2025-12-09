/*Car Inventory System
Create a class Car with fields: brand, model, price.
Implement:
A default constructor (sets "Unknown" values and price = 0).
A parameterized constructor to initialize all fields.
A copy constructor to clone another Car.
Write a test class to create cars using all three constructors and print their details.*/

class Car{
    private String brand;
    private String model;
    private int price;

    public Car(){
        this.brand = "farari";
        this.model = "2025";
        this.price = 210000000;
    }
    public Car(String brand, String model, int price){
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    public void dispaly(){
        System.out.println("Car Brand is " + brand);
        System.out.println("model is "+model);
        System.out.println("Price was " + price);
    }

}
class Test{
    public static void main(String args[]){
        Car tata = new Car();
        tata.dispaly();
        
        System.out.println("---------------------------------");

        Car maruti = new Car("Maruti 800","xyz", 210000);
        maruti.dispaly();
    }
}

