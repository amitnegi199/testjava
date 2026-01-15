package myjavacode;

public class vehicle
{
    String brand;
    String model;
    int year;

    vehicle(String brand, String model, int year)
    {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    void display_info()
    {
        System.out.println(brand);
        System.out.println(model);
        System.out.println(year);
    }
}

class car extends vehicle
{

    int seats;
    car(String brand, String model, int year,int seats)
    {
        super(brand,model,year);

        this.seats=seats;
    }
    @Override
    void display_info()
    {
        super.display_info();
        System.out.println("seats:" + seats);
    }
}

class Bike extends vehicle {
    int engine_cc;

    Bike(String brand, String model, int year, int engine_cc) {
        super(brand, model, year);
        this.engine_cc = engine_cc;
    }
@Override
    void display_info() {
        super.display_info();
        System.out.println("engine_cc:" + engine_cc);
    }
}

class vehicleMain
{
    public static void main(String[] args)
    {
    car car = new car("Toyota","Camry",2023,5);
    Bike bike = new Bike("Yamaha","R15",2026,155);

        System.out.println("Car Details");
        car.display_info();

        System.out.println("Bike Details");
        bike.display_info();

}
}



