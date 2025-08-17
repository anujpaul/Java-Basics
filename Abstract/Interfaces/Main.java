public class Main {
    public static void main(String[] args) {
        System.out.println("Hello");
        Car car = new Mercedez();
        car.drive();
        car.brake();

        Computer com = new Computer() {
            public void coding(){
                System.out.println("Coding in interface.");
            }
            
        };

        com.coding();
        Computer laptop = () -> System.out.println("Coding in Laptop."); 
        laptop.coding();

    }
}
