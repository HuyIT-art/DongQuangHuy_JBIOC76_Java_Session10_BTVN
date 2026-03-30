package Session10;
import java.util.*;
abstract class Animals{
    public String name;
    public int age;
    public Animals(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public abstract void showInfo();
    public abstract void makeSound();
    public void eat(){
        System.out.println(this.name +" is eating" );
    }
    public void eat(String food){
        System.out.println(this.name + " is eating "+food);
    }
}
abstract class Mammal extends Animals{
    public boolean hasFur;
    public Mammal(String name, int age, boolean hasFur){
        super(name,age);
        this.hasFur = hasFur;
    }
    @Override
    public void showInfo(){
        System.out.println("Name: "+name+
                " Age: "+age+
                " Has fur: "+hasFur);
    }
}
class Dogs extends Mammal{
    public Dogs(String name, int age, boolean hasFur){
        super(name, age, hasFur);
    }
    @Override
    public void makeSound(){
        System.out.println(name + " says: Woof Woof!");
    }
    public void fetchBall(){
        System.out.println(name +" is fetching the ball.");
    }
}
class Cats extends Mammal{
    public Cats(String name, int age, boolean hasFur){
        super(name, age, hasFur);
    }
    @Override
    public void makeSound(){
        System.out.println(name+" says: Meow Meow!");
    }
    public void climbTree(){
        System.out.println(name+" is climing a tree.");
    }
}
class Elephant extends Mammal{
    public Elephant(String name, int age, boolean hasFur){
        super(name, age, hasFur);
    }
    @Override
    public void makeSound(){
        System.out.println(name+" says: Pawooooo!");
    }
    public void sprayWater(){
        System.out.println(name+" is spraying water");
    }
}
public class Xuatxac1 {
    public static void main(String[] args){
        Scanner sn = new Scanner(System.in);
        ArrayList<Mammal> list = new ArrayList<>();
        int n;
        while(true){
            System.out.println("===== Z00 MANAGEMENT MENU =====");
            System.out.println("1. Tạo đối tượng và hiển thị thông tin");
            System.out.println("2. Kiểm tra Overriding: makeSound()");
            System.out.println("3. Kiểm tra Overloading: eat()");
            System.out.println("4. Kiểm tra đa hình runtime (Animal array)");
            System.out.println("5. Gọi phương thức đặc biệt của từng loài");
            System.out.println("0. Thoát");
            System.out.println("Lựa chọn của bạn: ");
            n = sn.nextInt();
            switch(n){
                case 1:
                   Dogs dog = new Dogs("Buddy",3,true);
                   Cats cat = new Cats("Mimi", 2, true);
                   Elephant p = new Elephant("Dumbo", 10, false);
                   System.out.println("--- THÔNG TIN CÁC ĐỘNG VẬT ---");
                   if(list.isEmpty()) {
                       list.add(dog);
                       list.add(cat);
                       list.add(p);
                   }
                   dog.showInfo();
                   cat.showInfo();
                   p.showInfo();
                   break;
                case 2:
                    System.out.println("--- OVERRIDING: makeSound() ---");
                    for (int i = 0; i < list.size(); i++) {
                        list.get(i).makeSound();
                    }
                    break;
                case 3:
                    for (int i = 0; i < list.size(); i++) {
                        list.get(i).eat();
                        list.get(i).eat("meat");
                    }
                    break;
                case 4:
                    System.out.println("--- POLYMORPHISM RUNTIME");
                    Animals[] arr = list.toArray(new Animals[0]);
                    for (int i = 0; i < arr.length; i++) {
                        arr[i].makeSound();
                    }
                    break;
                case 5:
                    System.out.println("--- PHƯƠNG THỨC RIÊNG CỦA TỪNG LOÀI ---");
                    for(Mammal m: list){
                        if(m instanceof Dogs){
                            ((Dogs)m).fetchBall();
                        }else if(m instanceof Cats){
                            ((Cats)m).climbTree();
                        }else if(m instanceof Elephant){
                            ((Elephant)m).sprayWater();
                        }
                    }
                    break;
                case 0:
                    System.out.println("Thoát chương trình...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Không có lưạ chọn hợp lệ, nhập lại!");

            }
        }
    }

}
