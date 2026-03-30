package Session10;
import java.util.Scanner;
import java.util.ArrayList;
abstract class Vehicle{
    private String brand;
    private int year;
    public String getBrand(){
        return brand;
    }
    public void setBrand(String brand){
        this.brand = brand;
    }
    public int getYear(){
        return year;
    }
    public void setYear(int year){this.year = year;}
    public Vehicle(){
    }
    public Vehicle(String brand, int year){
        this.brand = brand;
        this.year = year;
    }
    public abstract void showInfo();
    public abstract void startEngine();
    //Overloading
    public void move(){
        System.out.println(this.getBrand()+" is moving.");
    }
    public void move(int speed){
        System.out.println(this.getBrand()+" is moving at "+speed+" km/h");
    }
}
abstract class MotorVehicle extends Vehicle{
    private String fuelType;
    public String getFuelType(){
        return fuelType;
    }
    public void setFuelType(String fuelType){
        this.fuelType = fuelType;
    }
    public MotorVehicle(String brand, int year, String fuelType){
        super(brand,year);
        this.fuelType =fuelType;
    }
    public MotorVehicle(){};
    @Override
    public void showInfo(){
        System.out.println("Brand: "+this.getBrand()+
                ", Year: "+this.getYear()+
                ", Fuel Type: "+this.getFuelType());
    }
    public void input(){
        Scanner sn = new Scanner(System.in);
        System.out.println("Brand: ");
        this.setBrand(sn.nextLine());
        System.out.println("Year: ");
        this.setYear(sn.nextInt());
        sn.nextLine();
        System.out.println("Fuel Type: ");
        this.setFuelType(sn.nextLine());
    }
}
class Cars extends MotorVehicle{
    public Cars (String brand, int year, String fuelType){
        super(brand, year, fuelType);
    }
    @Override
    public void startEngine(){
        System.out.println(this.getBrand()+" (Cars) engine starts: Vroom Vroom!");

    }
    public void openTrunk(){
        System.out.println(this.getBrand() + " trunk is opening...");
    }
    public Cars(){};
}
class Motorcycle extends MotorVehicle{
    public Motorcycle(String brand, int year, String fuelType){
        super(brand, year, fuelType);
    }
    @Override
    public void startEngine(){
        System.out.println(this.getBrand()+" (Motorcycle) engine starts: Brum Brum!");

    }
    public void doWheelie(){
        System.out.println(this.getBrand() + " is doing a wheelie...");

    }
    public Motorcycle(){};
}
class Truck extends MotorVehicle{
    public Truck(String brand, int year, String fuelType){
        super(brand, year, fuelType);
    }
    @Override
    public void startEngine(){
        System.out.println(this.getBrand()+" (Truck) engine starts: RRRRRR!");
    }
    public void loadCargo(){
        System.out.println(this.getBrand() + " is loading cargo...");

    }
    public Truck(){};
}
public class Xuatxac2 {
    public static void main(String[] args){
        Scanner sn = new Scanner(System.in);
        ArrayList<MotorVehicle> list = new ArrayList<>();
        int n;
        Cars car = new Cars("Toyota", 2020, "Gasoline");
        Motorcycle moto = new Motorcycle("Honda", 2018, "Gasoline");
        Truck truck = new Truck("Volvo", 2022, "Diesel");
        if(list.isEmpty()){
            list.add(car);
            list.add(moto);
            list.add(truck);
        }
        while(true){
            System.out.println("====== VEHICLE MANAGEMENT MENU ======");
            System.out.println("1. Hiển thị thông tin tất cả phương tiện");
            System.out.println("2. Kiểm tra Overriding: startEngine()");
            System.out.println("3. Kiểm tra Overloading: move()");
            System.out.println("4. Kiểm tra đa hình runtime (Mảng Vehicle[]");
            System.out.println("5. Gọi các hành vi đăc trưng theo loại");
            System.out.println("6. Thêm phương tiện mới (Car/Motorcycle/Truck");
            System.out.println("0. Thoát");
            System.out.println("===========================================");
            System.out.println("Lựa chọn của bạn: ");
            n = sn.nextInt();
            switch(n){
                case 1:
                    for (int i = 0; i < list.size(); i++) {
                        list.get(i).showInfo();
                    }
                    break;
                case 2:
                    System.out.println("--- OVERRIDING: startEngine() ---");
                    for (int i = 0; i < list.size(); i++) {
                        list.get(i).startEngine();
                    }
                    break;
                case 3:
                    int speed;
                    System.out.println("Nhập tốc độ speed: ");
                    speed = sn.nextInt();
                    sn.nextLine();
                    System.out.println("--- OVERLOADING: move() ---");
                    for (int i = 0; i < list.size(); i++) {
                        list.get(i).move();
                        list.get(i).move(speed);
                    }
                    break;
                case 4:
                    System.out.println("--- POLYMORPHISM RUNTIME ---");
                    Vehicle[] array = list.toArray(new Vehicle[0]);
                    for (int i = 0; i < array.length; i++) {
                        array[i].startEngine();
                    }
                    break;
                case 5:
                    System.out.println("--- HÀNH VI ĐẶC TRƯNG CỦA TỪNG LOẠI ---");
                    for(MotorVehicle m: list){
                        if(m instanceof Cars){
                            ((Cars)m).openTrunk();
                        }else if(m instanceof Motorcycle){
                            ((Motorcycle)m).doWheelie();
                        }else if(m instanceof Truck){
                            ((Truck)m).loadCargo();
                        }
                    }
                    break;
                case 6:
                    String choose;
                    Cars cars = new Cars();
                    Motorcycle motos = new Motorcycle();
                    Truck trucks = new Truck();
                    System.out.println("--- THÊM PHƯƠNG TIỆN MỚI ---");
                    System.out.println("Loại (car/motocycle/truck)");
                    sn.nextLine();
                    do {
                        choose = sn.nextLine();
                        if (choose.equals("car")) {
                            cars.input();
                            list.add(cars);
//                            break;
                        } else if (choose.equals("motorcycle")) {
                            motos.input();
                            list.add(motos);
//                            break;
                        } else if (choose.equals("truck")) {
                            trucks.input();
                            list.add(trucks);
//                            break;
                        }else{
                            System.out.println("Nhập lại: ");
                        }
                    }while(!choose.equals("car") && !choose.equals("motorcycle")
                    && !choose.equals("truck"));
                    System.out.println("Danh sách mới:");
                    for (int i = 0; i < list.size(); i++) {
                        list.get(i).showInfo();
                    }
                    break;
                case 0:
                    System.out.println("Thoát chương trình...");
                    System.exit(0);
            }
        }
    }
}
