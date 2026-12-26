import java.util.*;
import java.io.Console;
import java.time.format.DateTimeFormatter;
import java.text.NumberFormat;

class User {
    String name;
    String ph_number;
    String Email;
    private String UserName;
    private String password;

    public void setPassword(String s) {
        password = s;
    }

    public void setUserName(String s) {
        UserName = s;
    }

    public String getPassword() {
        return password;
    }

    public String getUserName() {
        return UserName;
    }
}
class BankDetails{
    String name;
    String accountNumber;
    String IFSC;
    BankDetails(String name,String accountNumber,String IFSC){
        this.name=name;
        this.accountNumber=accountNumber;
        this.IFSC=IFSC;
    }
}

abstract class Car {
    String name;
    int seats;
    String gas;
    String transmission;
    String power;
    String acceleration;
    String mileage;
    double price;
    double rent;

    Car(String Name, int Seats, String Gas, String Transmission, String Power, String Acceleration, String Mileage, double Price, double Rent) {
        name = Name;
        gas = Gas;
        seats = Seats;
        transmission = Transmission;
        power = Power;
        acceleration = Acceleration;
        mileage = Mileage;
        price = Price;
        rent = Rent;
    }
}

class SUV extends Car {
    SUV(String Name, int Seats, String Gas, String Transmission, String Power, String Acceleration, String Mileage, double Price, double Rent) {
        super(Name, Seats, Gas, Transmission, Power, Acceleration, Mileage, Price, Rent);
    }
}

class Sedan extends Car {
    Sedan(String Name, int Seats, String Gas, String Transmission, String Power, String Acceleration, String Mileage, double Price, double Rent) {
        super(Name, Seats, Gas, Transmission, Power, Acceleration, Mileage, Price, Rent);
    }
}

class Coupe extends Car {
    Coupe(String Name, int Seats, String Gas, String Transmission, String Power, String Acceleration, String Mileage, double Price, double Rent) {
        super(Name, Seats, Gas, Transmission, Power, Acceleration, Mileage, Price, Rent);
    }
}
class Convertible extends Car {
    Convertible(String Name, int Seats, String Gas, String Transmission, String Power, String Acceleration, String Mileage, double Price, double Rent) {
        super(Name, Seats, Gas, Transmission, Power, Acceleration, Mileage, Price, Rent);
    }
}

class CarData {
    private final ArrayList<SUV> suv = new ArrayList<>();
    private final ArrayList<Sedan> sedan = new ArrayList<>();
    private final ArrayList<Coupe> coupe = new ArrayList<>();
    private final ArrayList<Convertible> convertible = new ArrayList<>();

    void suvCarData() {
        suv.add(new SUV("X7 xDrive40i M Sport", 7, "Petrol", "Automatic", "280kW (376HP)", "5.8 sec", "11.29 km/ltr", 1307000, 15000));
        suv.add(new SUV("X5 xDrive40i", 5, "Petrol", "Automatic", "280kW (376HP)", "5.4 sec", "12 km/ltr", 9540000, 7000));
        suv.add(new SUV("X3 xDrive30i M Sport", 5, "Petrol", "Steptronic automatic with paddles", "190kW (254HP)", "6.3 sec", "14.61 km/ltr", 7500000, 14000));
        suv.add(new SUV("X3 xDrive20i M Sport", 5, "Petrol", "Steptronic automatic with paddles", "140kW (187HP)", "8.5 sec", "13.38 km/ltr", 7890000, 12000));
        suv.add(new SUV("X1 sDrive18i", 5, "Petrol", "Automatic", "100kW (134HP)", "9.2 sec", "16.35 km/ltr", 5090000, 5000));
        suv.add(new SUV("X7 xDrive40d M Sport", 7, "Diesel", "Steptronic sport automatic", "259kW (347HP)", "5.9 sec", "14.31 km/ltr", 1292000, 15000));
        suv.add(new SUV("X5 xDrive30d", 5, "Diesel", "Steptronic sport automatic", "219kW (294HP)", "6.1 sec", "12 km/ltr", 9740000, 6000));
        suv.add(new SUV("X3 xDrive20d M Sport", 5, "Diesel", "Steptronic automatic with paddles", "145kW (194HP)", "7.7 sec", "17.86 km/ltr", 7500000, 12000));
        suv.add(new SUV("X1 sDrive18d", 5, "Diesel", "Automatic", "110kW (148HP)", "9.2 sec", "16.35 km/ltr", 5290000, 45000));
    }

    void sedanCarData() {
        sedan.add(new Sedan("740i M Sport", 5, "Petrol", "Steptronic sport automatic", "280kW (376HP)", "5.4 sec", "12.61 km/ltr", 1830000, 10000));
        sedan.add(new Sedan("530Li M Sport", 5, "Petrol", "Steptronic automatic with paddles", "190kW (254HP)", "6.5 sec", "15.7 km/ltr", 7500000, 9000));
        sedan.add(new Sedan("M340i xDrive", 5, "Petrol", "Steptronic sport automatic", "275kW (369HP)", "4.4 sec", "13.02 km/ltr", 7540000, 5000));
        sedan.add(new Sedan("330Li M Sport", 5, "Petrol", "Automatic", "190kW (254HP)", "6.2 sec", "15.3 km/ltr", 6200000, 6500));
        sedan.add(new Sedan("740d M Sport", 5, "Diesel", "Steptronic sport automatic", "280kW (376HP)", "6 sec", "16.55 km/ltr", 1830000, 7000));
        sedan.add(new Sedan("520d M Sport", 5, "Diesel", "Automatic", "140kW (187HP)", "7.6 sec", "15.3 km/ltr", 6350000, 45000));
    }

    
    void coupeCarData() {
        coupe.add(new Coupe("M8 Competition Coupe", 4, "Petrol", "Automatic", "460kW (617HP)", "3.2 sec", "8.77 km/ltr", 2384000, 20000));
        coupe.add(new Coupe("M4 Competition", 4, "Petrol", "Automatic", "390kW (523HP)", "3.5 sec", "9.9 km/ltr", 1738000, 18000));
        coupe.add(new Coupe("M2 Coupe", 4, "Petrol", "Steptronic sport automatic", "353kW (473HP)", "4 sec", "10.19 km/ltr", 1025000, 12000));
        coupe.add(new Coupe("218 M Sport", 4, "Petrol", "Automatic with paddles", "115kW (154HP)", "8.6 sec", "16.35 km/ltr", 415800, 2900));
    }

    void convertibleCarData() {
        convertible.add(new Convertible("Z4 M40i", 2, "Petrol", "Steptronic sport automatic", "250kW (335HP)", "4.5 sec", "12.09 km/ltr", 9050000, 19000));
    }

    public ArrayList<SUV> getSUV() {
        return suv;
    }

    public ArrayList<Sedan> getSedan() {
        return sedan;
    }

    public ArrayList<Coupe> getCoupe() {
        return coupe;
    }

    public ArrayList<Convertible> getConvertible() {
        return convertible;
    }

}

class Modification {
    String name;
    int price;
    Modification(String name, int price) {
        this.name = name;
        this.price = price;
    }
    public String toString() {
        return name + " (+" + price + ")";
    }
}


interface CarServices {
    void carTypes();

    void showCarsByType(String carType);

    void showCarDetails(String carType, String choice, String mode);

}

class CarServiceImplementation implements CarServices {
    Scanner sc = new Scanner(System.in);
    CarData data = new CarData();
    int count = 0,loginCount=0;
    ArrayList<BankDetails>bankDetails=new ArrayList<>();
    public static final String reset = "\u001B[0m";

    public static final String black  = "\u001B[30m";
    public static final String red    = "\u001B[31m";
    public static final String green  = "\u001B[32m";
    public static final String yellow = "\u001B[33m";
    public static final String blue   = "\u001B[34m";
    public static final String purple = "\u001B[35m";
    public static final String cyan   = "\u001B[36m";
    public static final String gold       = "\u001B[38;5;220m";
    public static final String brown      = "\u001B[38;5;94m";
    public static final String white  = "\u001B[37m";
    public static final String orange = "\u001B[38;5;208m";

    public void carTypes() {
        loginCount++;

        System.out.println();
        System.out.println(cyan+"\t\t\t\t\t\t\t\tAvailable Car Types are..."+reset);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t->1.SUV\n\n\t\t\t\t\t\t\t\t->2.Sedan\n\n\t\t\t\t\t\t\t\t->3.Coupe\n\n\t\t\t\t\t\t\t\t->4.Convertible\n\n\t\t\t\t\t\t\t\t->5.Back to main menu");
        System.out.println();
        System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");

        String choice;
        while (true) {
            choice = sc.nextLine();
            if(choice.isEmpty()){
                System.out.println();
                System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice.."+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your choice: ");
                continue;
            }
            char ch = choice.charAt(0);
            if (choice.length() == 1 && (ch == '1' || ch == '2' || ch == '3' || ch == '4' || ch == '5')) {
                showCarsByType(choice);
                break;
            } else {
                System.out.println();
                System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
            }
        }
    }

    public void showCarsByType(String carType) {

        if (count == 0) {
            data.suvCarData();
            data.sedanCarData();
            data.coupeCarData();
            data.convertibleCarData();
            count++;
        }

        System.out.println("\033[H\033[2J");
        int label = 1;

        System.out.println();

        if (carType.charAt(0) == '1') {
            System.out.println(purple+"""
                    \t\t\t\t\t\t ███████╗██╗   ██╗██╗   ██╗
                    \t\t\t\t\t\t ██╔════╝██║   ██║██║   ██║
                    \t\t\t\t\t\t ███████╗██║   ██║██║   ██║
                    \t\t\t\t\t\t ╚════██║██║   ██║╚██╗ ██╔╝
                    \t\t\t\t\t\t ███████║╚██████╔╝ ╚████╔╝ 
                    \t\t\t\t\t\t ╚══════╝ ╚═════╝   ╚═══╝  
"""+reset);
if(carType.charAt(0)>='1' && carType.charAt(0)<='4') {
            System.out.println("\t\t\t\t\t\t\t\tName                       |      Price");
        }
            for (SUV car : data.getSUV()) {
                System.out.println();
                System.out.printf("\t\t\t\t\t\t\t%d. %-30s  |  Rs %,.2f%n",label, car.name, car.price);
                System.out.println();
                label++;
            }
        } else if (carType.charAt(0) == '2') {
            System.out.println(purple+"""
                    \t\t\t\t\t   ███████╗███████╗██████╗  █████╗ ███╗   ██╗
                    \t\t\t\t\t   ██╔════╝██╔════╝██╔══██╗██╔══██╗████╗  ██║
                    \t\t\t\t\t   ███████╗█████╗  ██║  ██║███████║██╔██╗ ██║
                    \t\t\t\t\t   ╚════██║██╔══╝  ██║  ██║██╔══██║██║╚██╗██║
                    \t\t\t\t\t   ███████║███████╗██████╔╝██║  ██║██║ ╚████║
                    \t\t\t\t\t   ╚══════╝╚══════╝╚═════╝ ╚═╝  ╚═╝╚═╝  ╚═══╝
"""+reset);
if(carType.charAt(0)>='1' && carType.charAt(0)<='4') {
            System.out.println("\t\t\t\t\t\t\t\tName                       |      Price");
        }
            for (Sedan car : data.getSedan()) {
                System.out.println();
                System.out.printf("\t\t\t\t\t\t\t%d. %-30s  |  Rs %,.2f%n",label, car.name, car.price);
                System.out.println();
                label++;
            }
        } else if (carType.charAt(0) == '3') {
            System.out.println(purple+"""
                    \t\t\t\t\t    ██████╗ ██████╗ ██╗   ██╗██████╗ ███████╗
                    \t\t\t\t\t   ██╔════╝██╔═══██╗██║   ██║██╔══██╗██╔════╝
                    \t\t\t\t\t   ██║     ██║   ██║██║   ██║██████╔╝█████╗  
                    \t\t\t\t\t   ██║     ██║   ██║██║   ██║██╔═══╝ ██╔══╝  
                    \t\t\t\t\t   ╚██████╗╚██████╔╝╚██████╔╝██║     ███████╗
                    \t\t\t\t\t    ╚═════╝ ╚═════╝  ╚═════╝ ╚═╝     ╚══════╝
"""+reset);
if(carType.charAt(0)>='1' && carType.charAt(0)<='4') {
            System.out.println("\t\t\t\t\t\t\t\tName                       |      Price");
        }
            for (Coupe car : data.getCoupe()) {
                System.out.println();
                System.out.printf("\t\t\t\t\t\t\t%d. %-30s  |  Rs %,.2f%n",label, car.name, car.price);
                System.out.println();
                label++;
            }
        } else if (carType.charAt(0) == '4') {
            System.out.println(purple+"""
                    \t\t    ██████╗ ██████╗ ███╗   ██╗██╗   ██╗███████╗██████╗ ████████╗██╗██████╗ ██╗     ███████╗
                    \t\t   ██╔════╝██╔═══██╗████╗  ██║██║   ██║██╔════╝██╔══██╗╚══██╔══╝██║██╔══██╗██║     ██╔════╝
                    \t\t   ██║     ██║   ██║██╔██╗ ██║██║   ██║█████╗  ██████╔╝   ██║   ██║██████╔╝██║     █████╗  
                    \t\t   ██║     ██║   ██║██║╚██╗██║╚██╗ ██╔╝██╔══╝  ██╔══██╗   ██║   ██║██╔══██╗██║     ██╔══╝  
                    \t\t   ╚██████╗╚██████╔╝██║ ╚████║ ╚████╔╝ ███████╗██║  ██║   ██║   ██║██████╔╝███████╗███████╗
                    \t\t    ╚═════╝ ╚═════╝ ╚═╝  ╚═══╝  ╚═══╝  ╚══════╝╚═╝  ╚═╝   ╚═╝   ╚═╝╚═════╝ ╚══════╝╚══════╝
"""+reset);
            if(carType.charAt(0)>='1' && carType.charAt(0)<='4') {
            System.out.println("\t\t\t\t\t\t\t  Name                             |      Price");
            }
            for (Convertible car : data.getConvertible()) {
                System.out.println();
                System.out.printf("\t\t\t\t\t\t\t%d. %-30s  |  Rs %,.2f%n",label, car.name, car.price);
                System.out.println();
                label++;
            }
        }
        else if(carType.charAt(0)=='5'){
            showMainMenu();
            return;
        }
        System.out.print("\n\t\t\t\t\t\t\t\tEnter your choice: ");
        String choice = sc.nextLine();
        while (true) {
            if (choice.length() == 1 && choice.charAt(0) >= '1' && choice.charAt(0) - '0' <= label) {
                break;
            } else {
                System.out.println();
                System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                choice = sc.nextLine();
            }
        }
        showCarDetails(carType, choice, CarShowRoom.s);

    }

    public void showCarsForTestRide(String carType) {
       if(count==0) {
           data.suvCarData();
           data.sedanCarData();
           data.coupeCarData();
           data.convertibleCarData();
           count++;
       }
        int label = 1;
        System.out.println("\033[H\033[2J");

        System.out.println();

        if (carType.charAt(0) == '1') {
            if (carType.charAt(0) == '1') {
                System.out.println(red+"""
                    \t\t\t\t\t\t███████╗██╗   ██╗██╗   ██╗
                    \t\t\t\t\t\t██╔════╝██║   ██║██║   ██║
                    \t\t\t\t\t\t███████╗██║   ██║██║   ██║
                    \t\t\t\t\t\t╚════██║██║   ██║╚██╗ ██╔╝
                    \t\t\t\t\t\t███████║╚██████╔╝ ╚████╔╝ 
                    \t\t\t\t\t\t╚══════╝ ╚═════╝   ╚═══╝  
"""+reset);
if(carType.charAt(0)>='1' && carType.charAt(0)<='4') {
            System.out.println("\t\t\t\t\t\t\t\tName                       |      Price");
        }
            for (SUV car : data.getSUV()) {
                System.out.println();
                System.out.printf("\t\t\t\t\t\t\t%d. %-30s  |  Rs %,.2f%n",label, car.name, car.price);
                System.out.println();
                label++;
            }
        } else if (carType.charAt(0) == '2') {
                System.out.println(red+"""
                    \t\t\t\t\t   ███████╗███████╗██████╗  █████╗ ███╗   ██╗
                    \t\t\t\t\t   ██╔════╝██╔════╝██╔══██╗██╔══██╗████╗  ██║
                    \t\t\t\t\t   ███████╗█████╗  ██║  ██║███████║██╔██╗ ██║
                    \t\t\t\t\t   ╚════██║██╔══╝  ██║  ██║██╔══██║██║╚██╗██║
                    \t\t\t\t\t   ███████║███████╗██████╔╝██║  ██║██║ ╚████║
                    \t\t\t\t\t   ╚══════╝╚══════╝╚═════╝ ╚═╝  ╚═╝╚═╝  ╚═══╝
"""+reset);
                }
            if(carType.charAt(0)>='1' && carType.charAt(0)<='4') {
            System.out.println("\t\t\t\t\t\t\t\tName                       |      Price");
        }
            for (Sedan car : data.getSedan()) {
                System.out.println();
                System.out.printf("\t\t\t\t\t\t\t%d. %-30s  |  Rs %,.2f%n",label, car.name, car.price);
                System.out.println();
                label++;
            }
        } else if (carType.charAt(0) == '3') {
            System.out.println(red+"""
                    \t\t\t\t\t    ██████╗ ██████╗ ██╗   ██╗██████╗ ███████╗
                    \t\t\t\t\t   ██╔════╝██╔═══██╗██║   ██║██╔══██╗██╔════╝
                    \t\t\t\t\t   ██║     ██║   ██║██║   ██║██████╔╝█████╗  
                    \t\t\t\t\t   ██║     ██║   ██║██║   ██║██╔═══╝ ██╔══╝  
                    \t\t\t\t\t   ╚██████╗╚██████╔╝╚██████╔╝██║     ███████╗
                    \t\t\t\t\t    ╚═════╝ ╚═════╝  ╚═════╝ ╚═╝     ╚══════╝
"""+reset);
if(carType.charAt(0)>='1' && carType.charAt(0)<='4') {
            System.out.println("\t\t\t\t\t\t\t\tName                       |      Price");
        }
            for (Coupe car : data.getCoupe()) {
                System.out.println();
                System.out.printf("\t\t\t\t\t\t\t%d. %-30s  |  Rs %,.2f%n",label, car.name, car.price);
                System.out.println();
                label++;
            }
        } else if (carType.charAt(0) == '4') {
            System.out.println(red+"""
                    \t\t    ██████╗ ██████╗ ███╗   ██╗██╗   ██╗███████╗██████╗ ████████╗██╗██████╗ ██╗     ███████╗
                    \t\t   ██╔════╝██╔═══██╗████╗  ██║██║   ██║██╔════╝██╔══██╗╚══██╔══╝██║██╔══██╗██║     ██╔════╝
                    \t\t   ██║     ██║   ██║██╔██╗ ██║██║   ██║█████╗  ██████╔╝   ██║   ██║██████╔╝██║     █████╗  
                    \t\t   ██║     ██║   ██║██║╚██╗██║╚██╗ ██╔╝██╔══╝  ██╔══██╗   ██║   ██║██╔══██╗██║     ██╔══╝  
                    \t\t   ╚██████╗╚██████╔╝██║ ╚████║ ╚████╔╝ ███████╗██║  ██║   ██║   ██║██████╔╝███████╗███████╗
                    \t\t    ╚═════╝ ╚═════╝ ╚═╝  ╚═══╝  ╚═══╝  ╚══════╝╚═╝  ╚═╝   ╚═╝   ╚═╝╚═════╝ ╚══════╝╚══════╝
"""+reset);
        if(carType.charAt(0)>='1' && carType.charAt(0)<='4') {
            System.out.println("\t\t\t\t\t\t\t  Name                             |      Price");
            }
            for (Convertible car : data.getConvertible()) {
                System.out.println();
                System.out.printf("\t\t\t\t\t\t\t%d. %-30s  |  Rs %,.2f%n",label, car.name, car.price);
                System.out.println();
                label++;
            }
        }
        else if(carType.charAt(0)=='5'){
            showMainMenu();
            return;
        }
        System.out.println();
        System.out.print("\n\t\t\t\t\t\t\t\tEnter your choice: ");
        String choice = sc.nextLine();
        Car car = getCar(carType, choice);
        if (car != null) {
            confirmTestRide(car);
            return;
        } else {
            System.out.println();
            System.out.println(red+"\t\t\t\t\t\t\t\tInvalid selection..."+reset);
        }
    }

    public void testRide() {
        System.out.println("\033[H\033[2J");


        System.out.println(cyan+"\n\t\t\t\t\t\t\t\tAvailable Car Types for Test Drive:"+reset);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t->1. SUV");
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t->2. Sedan");
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t->3. Coupe");
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t->4. Convertible");
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t->5. Back to main menu");
        System.out.println();
        System.out.print("\t\t\t\t\t\t\t\tEnter your choice: ");
        String type = sc.nextLine();

        if (type.length() == 1 &&
                (type.equals("1") || type.equals("2") || type.equals("3") || type.equals("4") || type.equals("5"))) {

            showCarsForTestRide(type);
            return;

        } else {
            System.out.println(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
        }
    }

    public void showMainMenu() {
        while (true) {
            System.out.println("\033[H\033[2J");
            System.out.println();
            System.out.println(cyan+"\n\t\t\t\t\t\t\t\tWhat would you like to do next?"+reset);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t->1. BUY A CAR");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t->2. RENT A CAR");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t->3. TEST RIDE");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t->4. Exit");
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    CarShowRoom.s = "1";
                    carTypes();
                    return;

                case "2":
                    CarShowRoom.s = "2";
                    rentCar();
                    return;

                case "3":
                    CarShowRoom.s = "3";
                    testRide();
                    return;

                case "4":
                    System.out.println("\t\t\t\t\t\t\t\tThank you!");
                    System.exit(0);

                default:
                    System.out.println();
                    System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
            }
        }
    }

    public String price(double price) {
    return String.format("Rs %,.2f", price);   
    }

    public void confirmTestRide(Car car) {
        System.out.println("\033[H\033[2J");
        System.out.println(cyan+"""
                    \t\t\t ██████╗ █████╗ ██████╗     ██████╗ ███████╗████████╗ █████╗ ██╗██╗     ███████╗
                    \t\t\t██╔════╝██╔══██╗██╔══██╗    ██╔══██╗██╔════╝╚══██╔══╝██╔══██╗██║██║     ██╔════╝
                    \t\t\t██║     ███████║██████╔╝    ██║  ██║█████╗     ██║   ███████║██║██║     ███████╗
                    \t\t\t██║     ██╔══██║██╔══██╗    ██║  ██║██╔══╝     ██║   ██╔══██║██║██║     ╚════██║
                    \t\t\t╚██████╗██║  ██║██║  ██║    ██████╔╝███████╗   ██║   ██║  ██║██║███████╗███████║
                    \t\t\t ╚═════╝╚═╝  ╚═╝╚═╝  ╚═╝    ╚═════╝ ╚══════╝   ╚═╝   ╚═╝  ╚═╝╚═╝╚══════╝╚══════╝
"""+reset);
        System.out.println("\t\t\t\t\t\t\t\tName          :   " + car.name);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tSeats         :   " + car.seats);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tFuel Type     :   " + car.gas);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tTransmission  :   " + car.transmission);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tPower         :   " + car.power);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tAcceleration  :   " + car.acceleration);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tMileage       :   " + car.mileage);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tPrice         :   " + price(car.price));
        System.out.println();

        System.out.println(purple+"\t\t\t\t\t\t\t\tDo you want to book test ride for this car??"+reset);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t->1.Yes\n\n\t\t\t\t\t\t\t\t->2.No");
        System.out.println();
        System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
        String choice = sc.nextLine();
        while (true) {
            if (choice.equals("1") || choice.equals("2")) break;
            else {
                System.out.println();
                System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                choice = sc.nextLine();
            }
        }
        if (choice.equals("2")) {
            showMainMenu();
            return;
        }
        System.out.println("\033[H\033[2J");
        System.out.println(cyan+"\n\t\t\t\t\t\t\t\tSelect Location:"+reset);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t->1. Hyderabad");
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t->2. Bengaluru");
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t->3. Chennai");
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t->4. Mumbai");
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t->5. Kolkata");
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t->6. Delhi");
        System.out.println();
        System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
        String location = sc.nextLine();
        label:
        while (true) {
            switch (location) {
                case "1":
                    location = "Hyderabad";
                    break label;
                case "2":
                    location = "Bengaluru";
                    break label;
                case "3":
                    location = "Chennai";
                    break label;
                case "4":
                    location = "Mumbai";
                    break label;
                case "5":
                    location = "Kolkata";
                    break label;
                case "6":
                    location = "Delhi";
                    break label;
                default:
                    System.out.println();
                    System.out.print(red + "\t\t\t\t\t\t\t\tInvalid choice..." + reset);
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                    location = sc.nextLine();
                    break;
            }
        }

        java.time.LocalDate bookingDate = java.time.LocalDate.now();
        java.time.LocalDate testDate = bookingDate.plusDays(5);

        String time = "10:00 AM";


        System.out.println(blue+"\n\t\t\t\t\t\t\t\t======= TEST RIDE BOOKED ======="+reset);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tCar Name    : " + car.name);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tLocation    : " + location);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tBooking Date: " + bookingDate);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tTest Date   : " + testDate);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tTime        : " + time);
        System.out.println();
        System.out.println(green+"\t\t\t\t\t\t\t\tTest Ride Booked Successfully!"+reset);
        System.exit(0);

    }

    public void showCarDetails(String carType, String choice, String mode) {


        Car car = getCar(carType, choice);

        if (car != null) {
            System.out.println("\033[H\033[2J");
            System.out.println(cyan+"""
                    \t\t\t ██████╗ █████╗ ██████╗     ██████╗ ███████╗████████╗ █████╗ ██╗██╗     ███████╗
                    \t\t\t██╔════╝██╔══██╗██╔══██╗    ██╔══██╗██╔════╝╚══██╔══╝██╔══██╗██║██║     ██╔════╝
                    \t\t\t██║     ███████║██████╔╝    ██║  ██║█████╗     ██║   ███████║██║██║     ███████╗
                    \t\t\t██║     ██╔══██║██╔══██╗    ██║  ██║██╔══╝     ██║   ██╔══██║██║██║     ╚════██║
                    \t\t\t╚██████╗██║  ██║██║  ██║    ██████╔╝███████╗   ██║   ██║  ██║██║███████╗███████║
                    \t\t\t ╚═════╝╚═╝  ╚═╝╚═╝  ╚═╝    ╚═════╝ ╚══════╝   ╚═╝   ╚═╝  ╚═╝╚═╝╚══════╝╚══════╝
"""+reset);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tName          :   " + car.name);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tSeats         :   " + car.seats);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tFuel Type     :   " + car.gas);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tTransmission  :   " + car.transmission);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tPower         :   " + car.power);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tAcceleration  :   " + car.acceleration);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tMileage       :   " + car.mileage);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tPrice         :   " + price(car.price));
            System.out.println();

            if (mode.equals("1")) {
                System.out.println(purple+"\n\t\t\t\t\t\t\t\tDo you want to buy this car?"+reset);
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\t->1. Yes");
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\t->2. No");
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
                String buyChoice = sc.nextLine();
                while (true) {
                    if (buyChoice.equals("1") || buyChoice.equals("2")) {
                        break;
                    } else {
                        System.out.println();
                        System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                        System.out.println();
                        System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                        buyChoice = sc.nextLine();
                    }
                }
                if (buyChoice.equals("1")) {
                    System.out.println("\033[H\033[2J");
                    System.out.println(purple+"\n\t\t\t\t\t\t\t\tDo you want customization?"+reset);
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t->1. Yes");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t->2. No");
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
                    String modChoice = sc.nextLine();
                    while (true) {
                        if (modChoice.equals("1") || modChoice.equals("2")) {
                            break;
                        } else {
                            System.out.println();
                            System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                            System.out.println();
                            System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                            modChoice = sc.nextLine();
                        }
                    }

                    if (modChoice.equals("1")) {
                        customizeCar(car);
                    } else {
                        ArrayList<Modification> arr = new ArrayList<>();
                        finalBill(car, arr, car.price);
                    }

                } else {
                    System.out.println("\033[H\033[2J");
                    System.out.println("\t\t\t\t\t\t\t\tYou choose not to buy.");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t->1.Choose another car\n\n\t\t\t\t\t\t\t\t->2.Rent a Car\n\n\t\t\t\t\t\t\t\t->3.Book for Test Drive\n\n\t\t\t\t\t\t\t\t->4.Exit");
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
                    String tryChoice = sc.nextLine();
                    while (true) {
                        if (tryChoice.equals("1") || tryChoice.equals("2") || tryChoice.equals("3") || tryChoice.equals("4")) {
                            break;
                        } else {
                            System.out.println();
                            System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                            System.out.println();
                            System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                            tryChoice = sc.nextLine();
                        }
                    }
                    switch (tryChoice) {
                        case "1":
                            carTypes();
                            break;
                        case "2":
                            rentCar();
                            break;
                        case "3":
                            testRide();
                            break;
                        case "4":
                            System.exit(0);
                    }
                }

            } else if (mode.equals("3")) {
                confirmTestRide(car);
            }
        }
    }

    public void rentCar() {
        System.out.println("\033[H\033[2J");
        System.out.println(cyan+"\t\t\t\t\t\t\t\tAvailable Car Types for Rent:"+reset);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t->1. SUV\n\n\t\t\t\t\t\t\t\t->2. Sedan\n\n\t\t\t\t\t\t\t\t->3. Coupe\n\n\t\t\t\t\t\t\t\t->4. Convertible\n\n\t\t\t\t\t\t\t\t->5. Back to main menu");
        System.out.println();
        System.out.print("\t\t\t\t\t\t\t\tEnter your choice: ");
        String type = sc.nextLine();
        while (true) {
            if (type.equals("1") || type.equals("2") || type.equals("3") || type.equals("4") || type.equals("5")) break;
            else {
                System.out.println();
                System.out.print(red+"\t\t\t\t\t\t\t\tInvalid Input..."+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                type = sc.nextLine();
            }
        }

        showCarsForRent(type);
    }

    public void showCarsForRent(String carType) {
        CarData obj2 = new CarData();
        obj2.suvCarData();
        obj2.sedanCarData();
        obj2.coupeCarData();
        obj2.convertibleCarData();
        int label = 1;
        System.out.println("\033[H\033[2J");
       // System.out.println(cyan+"\n\t\t\t\t\t\t\t\tAvailable Cars for Rent:"+reset);
        System.out.println();

        switch (carType) {
            case "1":
                System.out.println(orange+"""
                    \t\t\t\t\t\t███████╗██╗   ██╗██╗   ██╗
                    \t\t\t\t\t\t██╔════╝██║   ██║██║   ██║
                    \t\t\t\t\t\t███████╗██║   ██║██║   ██║
                    \t\t\t\t\t\t╚════██║██║   ██║╚██╗ ██╔╝
                    \t\t\t\t\t\t███████║╚██████╔╝ ╚████╔╝ 
                    \t\t\t\t\t\t╚══════╝ ╚═════╝   ╚═══╝  
"""+reset);
if(carType.charAt(0)>='1' && carType.charAt(0)<='4') {
            System.out.println("\t\t\t\t\t\t\t\tName                       |      Price");
        }
                for (SUV car : obj2.getSUV()) {
                    System.out.println();
                    System.out.printf("\t\t\t\t\t\t\t%d. %-30s  |  Rs %,.2f%n",label, car.name, car.rent);
                    label++;
                }
                break;
            case "2":
                System.out.println(orange+"""
                    \t\t\t\t\t   ███████╗███████╗██████╗  █████╗ ███╗   ██╗
                    \t\t\t\t\t   ██╔════╝██╔════╝██╔══██╗██╔══██╗████╗  ██║
                    \t\t\t\t\t   ███████╗█████╗  ██║  ██║███████║██╔██╗ ██║
                    \t\t\t\t\t   ╚════██║██╔══╝  ██║  ██║██╔══██║██║╚██╗██║
                    \t\t\t\t\t   ███████║███████╗██████╔╝██║  ██║██║ ╚████║
                    \t\t\t\t\t   ╚══════╝╚══════╝╚═════╝ ╚═╝  ╚═╝╚═╝  ╚═══╝
"""+reset);
        if(carType.charAt(0)>='1' && carType.charAt(0)<='4') {
            System.out.println("\t\t\t\t\t\t\t\tName                       |      Price");
        }
                for (Sedan car : obj2.getSedan()) {
                    System.out.println();
                    System.out.printf("\t\t\t\t\t\t\t%d. %-30s  |  Rs %,.2f%n",label, car.name, car.rent);
                    label++;
                }
                break;
            case "3":
                System.out.println(orange+"""
                    \t\t\t\t\t    ██████╗ ██████╗ ██╗   ██╗██████╗ ███████╗
                    \t\t\t\t\t   ██╔════╝██╔═══██╗██║   ██║██╔══██╗██╔════╝
                    \t\t\t\t\t   ██║     ██║   ██║██║   ██║██████╔╝█████╗  
                    \t\t\t\t\t   ██║     ██║   ██║██║   ██║██╔═══╝ ██╔══╝  
                    \t\t\t\t\t   ╚██████╗╚██████╔╝╚██████╔╝██║     ███████╗
                    \t\t\t\t\t    ╚═════╝ ╚═════╝  ╚═════╝ ╚═╝     ╚══════╝
"""+reset);
        if(carType.charAt(0)>='1' && carType.charAt(0)<='4') {
            System.out.println("\t\t\t\t\t\t\t\tName                       |      Price");
        }
                for (Coupe car : obj2.getCoupe()) {
                    System.out.println();
                    System.out.printf("\t\t\t\t\t\t\t%d. %-30s  |  Rs %,.2f%n",label, car.name, car.rent);
                    label++;
                }
                break;
            case "4":
                System.out.println(orange+"""
                    \t\t    ██████╗ ██████╗ ███╗   ██╗██╗   ██╗███████╗██████╗ ████████╗██╗██████╗ ██╗     ███████╗
                    \t\t   ██╔════╝██╔═══██╗████╗  ██║██║   ██║██╔════╝██╔══██╗╚══██╔══╝██║██╔══██╗██║     ██╔════╝
                    \t\t   ██║     ██║   ██║██╔██╗ ██║██║   ██║█████╗  ██████╔╝   ██║   ██║██████╔╝██║     █████╗  
                    \t\t   ██║     ██║   ██║██║╚██╗██║╚██╗ ██╔╝██╔══╝  ██╔══██╗   ██║   ██║██╔══██╗██║     ██╔══╝  
                    \t\t   ╚██████╗╚██████╔╝██║ ╚████║ ╚████╔╝ ███████╗██║  ██║   ██║   ██║██████╔╝███████╗███████╗
                    \t\t    ╚═════╝ ╚═════╝ ╚═╝  ╚═══╝  ╚═══╝  ╚══════╝╚═╝  ╚═╝   ╚═╝   ╚═╝╚═════╝ ╚══════╝╚══════╝
"""+reset);
            if(carType.charAt(0)>='1' && carType.charAt(0)<='4') {
            System.out.println("\t\t\t\t\t\t\t  Name                             |      Price");
            }
                for (Convertible car : obj2.getConvertible()) {
                    System.out.println();
                    System.out.printf("\t\t\t\t\t\t\t%d. %-30s  |  Rs %,.2f%n",label, car.name, car.rent);
                    label++;
                }
                break;
                case "5":
                    showMainMenu();
                    return;
        }
        
        System.out.println();
        System.out.print(cyan+"\n\t\t\t\t\t\t\t\tSelect car for rent: "+reset);
        int maxOption = label - 1;
        int choiceNum;

        while (true) {
            try {
                choiceNum = Integer.parseInt(sc.nextLine());

                if (choiceNum >= 1 && choiceNum <= maxOption) {
                    break;
                } else {
                    System.out.print(red+"\t\t\t\t\t\t\t\tInvalid Input..."+reset);
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter again: ");
                }

            } catch (NumberFormatException e) {
                System.out.print(red+"\t\t\t\t\t\t\t\tInvalid Input..."+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter again: ");
            }
        }

        Car car = getCar(carType, String.valueOf(choiceNum));

        if (car != null) {
            confirmRent(car);
        } else {
            System.out.println(red+"\t\t\t\t\t\t\t\tInvalid selection..."+reset);
        }
    }

    public void confirmRent(Car car) {
        System.out.println("\033[H\033[2J");
        System.out.println("\t\t\t\t\t\t\t\tSelected car is " + car.name);
        System.out.println();
        System.out.println(purple+"\n\t\t\t\t\t\t\t\tDo you want to rent this car?"+reset);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t->1. Yes");
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t->2. No");
        System.out.println();
        System.out.print("\t\t\t\t\t\t\t\tEnter your choice: ");

        String ch = sc.nextLine();
        while (true) {
            if (ch.equals("1") || ch.equals("2")) {
                break;
            } else {
                System.out.println();
                System.out.print(red+"\t\t\t\t\t\t\t\tInvalid Input..."+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                ch = sc.nextLine();
            }
        }

        if (ch.equals("2")) {
            System.out.println("\033[H\033[2J");
            System.out.println("\t\t\t\t\t\t\t\tYou choose not to rent the car...");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t->1.Choose another car for rent\n\n\t\t\t\t\t\t\t\t->2.Buy car\n\n\t\t\t\t\t\t\t\t->3.Book test ride\n\n\t\t\t\t\t\t\t\t->4.Exit");
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
            String choice = sc.nextLine();
            while (true) {
                if (choice.equals("1") || choice.equals("2") || choice.equals("3") || choice.equals("4")) break;
                else {
                    System.out.println();
                    System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                    choice = sc.nextLine();
                }
            }
            switch (choice) {
                case "1":
                    rentCar();
                    return;
                case "2":
                    carTypes();
                    return;
                case "3":
                    testRide();
                    return;
                case "4":
                    System.exit(0);
            }
        }
        double pricePerHour = car.rent;
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tRent per hour: " + price(pricePerHour));
        System.out.println();
        System.out.print("\t\t\t\t\t\t\t\tEnter number of hours: ");
        int hours;
        while(true) {
            try {
                String hour = sc.nextLine();
                hours = Integer.parseInt(hour);
                break;

            } catch (NumberFormatException e) {
                System.out.println();
                System.out.print(red+"\t\t\t\t\t\t\t\tInvalid input"+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter number of hours again: ");
            }
        }

        double total = hours * pricePerHour;

        String accountNumber;
        while (true) {
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter your Bank Account Number: ");
            accountNumber = sc.nextLine();

            if (accountNumber.matches("\\d{10,18}")) break;
            else{
                System.out.println();
                System.out.println(red+"\t\t\t\t\t\t\t\tInvalid account number (10-18 digits)..."+reset);
                System.out.println();
            }
        }

        String name;
        while (true) {
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter Account Holder Name:");
            name = sc.nextLine();

            if (name.matches("[a-zA-Z ]{3,}")) break;
            else {
                System.out.println();
                System.out.println(red+"\t\t\t\t\t\t\t\tInvalid name..."+reset);
                System.out.println();
            }
        }

        String ifsc;
        while (true) {
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter IFSC Code(Format: ABCD0123DN5): ");
            ifsc = sc.nextLine();

            if (ifsc.matches("[A-Z]{4}0[A-Z0-9]{6}")) break;
            else{
                System.out.println();
                System.out.println(red+"\t\t\t\t\t\t\t\tInvalid IFSC..."+reset);
                System.out.println();
            }
        }
        boolean paymentDone = false;

        while (!paymentDone) {

            int attempts = 0;
            boolean success = false;

            while (attempts < 3) {
                System.out.println();
                System.out.println(purple+"\n\t\t\t\t\t\t\t\tConfirm payment of " + price(total) + "/-"+reset);
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\t->1.Yes");
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\t->2.No");
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
                String confirm = sc.nextLine();

                if (confirm.equalsIgnoreCase("1")) {
                    success = true;
                    System.out.println("\033[H\033[2J");
                    System.out.println(orange+"\t\t\t\t\t\t\t\tPlease wait while we are processing your payment..."+reset);
                    System.out.println();
                    System.out.println(orange+"\t\t\t\t\t\t\t\tProcessing Payment of "+reset+price(total));
                    for (long i = 0; i < 100_000; i++) {
                        for (long j = 0; j < 100_000; j++) {
                        }
                    }
                    System.out.println();
                    System.out.println(green+"\t\t\t\t\t\t\t\t****Payment Successful****"+reset);
                    break;
                }else if (confirm.equalsIgnoreCase("2")) {
                    System.out.println();
                    System.out.println(red+"\n\t\t\t\t\t\t\t\tPayment cancelled..."+reset);
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t1. Try again");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t2. Exit");
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice: ");

                    while (true) {
                        String choice = sc.nextLine();

                        if (choice.equals("1")) {
                            break;
                        } else if (choice.equals("2")) {
                            System.out.println();
                            System.out.println(cyan+"\t\t\t\t\t\t\t\tExiting..."+reset);
                            System.exit(0);
                        } else {
                            System.out.println();
                            System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                            System.out.println();
                            System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                        }
                    }
                } else {
                    System.out.println();
                    System.out.println(red+"\t\t\t\t\t\t\t\tInvalid input..."+reset);
                    System.out.println();
                    attempts++;
                }
            }

            if (success) {
                paymentDone = true;
            } else {
                System.out.println(red+"\t\t\t\t\t\t\t\tToo many failed attempts..."+reset);
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\t1. Retry Payment");
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\t2. Exit");
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your choice: ");

                String choice = sc.nextLine();

                while (true) {
                    if (choice.equals("1")) {
                        break;
                    } else if (choice.equals("2")) {
                        System.exit(0);
                    }else {
                        System.out.println();
                        System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                        System.out.println();
                        System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                        choice = sc.nextLine();
                    }
                }
            }
        }

        System.out.println(blue+"\n\t\t\t\t\t\t\t\t========= RENT RECEIPT ========="+reset);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tCar Name      : " + car.name);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tPrice / Hour  : " + price(pricePerHour));
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tHours         : " + hours);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tTotal Amount  : " + price(total));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy    HH:mm");

        java.time.LocalDateTime bookingTime = java.time.LocalDateTime.now();
        java.time.LocalDateTime returnTime = bookingTime.plusHours(hours);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tBooking Time  : " + bookingTime.format(formatter));
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tReturn Time   : " + returnTime.format(formatter));
    }



    private Car getCar(String carType, String choice) {
        CarData obj = new CarData();
        char type = carType.charAt(0);
        char option = choice.charAt(0);
        int index = option - '0';
        index -= 1;
        Car car = null;
        obj.suvCarData();
        obj.sedanCarData();
        obj.coupeCarData();
        obj.convertibleCarData();

        if (type == '1') {
            if (index < obj.getSUV().size())
                car = obj.getSUV().get(index);
        } else if (type == '2') {
            if (index < obj.getSedan().size())
                car = obj.getSedan().get(index);
        } else if (type == '3') {
            if (index < obj.getCoupe().size())
                car = obj.getCoupe().get(index);
        } else if (type == '4') {
            if (index < obj.getConvertible().size())
                car = obj.getConvertible().get(index);
        }
        return car;
    }

    public void customizeCar(Car car) {

        double totalPrice = car.price;

        ArrayList<String> options = new ArrayList<>();
        options.add("Variant");
        options.add("Engine");
        options.add("Exterior");
        options.add("Interior");

        ArrayList<Modification> selectedMods = new ArrayList<>();

        while (!options.isEmpty()) {
            System.out.println("\033[H\033[2J");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tTotal price = " + price(totalPrice));

            System.out.println(cyan+"\n\t\t\t\t\t\t\t\tAvailable Customizations are:"+reset);

            for (int i = 0; i < options.size(); i++) {
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\t"+(i + 1) + ". " + options.get(i));
            }
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t"+(options.size() + 1) + ". Finish Customization");

            int opt;
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter your choice: ");
            while (true) {

                String input = sc.nextLine();

                try {
                    opt = Integer.parseInt(input);

                    if (opt >= 1 && opt <= options.size() + 1) {
                        break;
                    } else {
                        System.out.println();
                        System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                        System.out.println();
                        System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                    }

                } catch (NumberFormatException e) {
                    System.out.println();
                    System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                }
            }

            if (opt == options.size() + 1) {
                break;
            }

            String selected = options.get(opt - 1);

            switch (selected) {

                case "Variant":
                    System.out.println();
                    System.out.println(gold+"\t\t\t\t\t\t\t\tVariant"+reset);
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t1. Base (+Rs 0)");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t2. Sport (+Rs 1,000,00)");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t3. Luxury (+Rs 2,000,00)");
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
                    String var = sc.nextLine();
                    while (true) {
                        if (var.equals("1") || var.equals("2") || var.equals("3")) break;
                        else {
                            System.out.println();
                            System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                            System.out.println();
                            System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                            var = sc.nextLine();
                        }
                    }
                    if (var.equals("2")) {
                        totalPrice += 100000;
                        selectedMods.add(new Modification("Variant | Sport", 100000));
                    } else if (var.equals("3")) {
                        totalPrice += 200000;
                        selectedMods.add(new Modification("Variant | Luxury", 200000));
                    } else {
                        selectedMods.add(new Modification("Variant | Base", 0));
                    }
                    break;
                case "Engine":
                    System.out.println();
                    System.out.println(gold+"\t\t\t\t\t\t\t\tEngine"+reset);
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t1. Standard (+Rs 0)");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t2. Turbo (+Rs 800,00)");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t3. Twin Turbo(+Rs 2,000,00)");
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
                    String eng = sc.nextLine();
                    while (true) {
                        if (eng.equals("1") || eng.equals("2") || eng.equals("3")) break;
                        else {
                            System.out.println();
                            System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                            System.out.println();
                            System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                            eng = sc.nextLine();
                        }
                    }

                    if (eng.equals("2")) {
                        totalPrice += 80000;
                        selectedMods.add(new Modification("Engine | Turbo", 80000));
                    } else if (eng.equals("3")) {
                        totalPrice += 2000000;
                        selectedMods.add(new Modification("Engine | Twin Turbo", 2000000));
                    } else {
                        selectedMods.add(new Modification("Engine | Standard", 0));
                    }
                    
                    break;

                case "Exterior":
                    System.out.println();
                    System.out.println(gold+"\t\t\t\t\t\t\t\tExterior"+reset);
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t1. Black (+Rs 0)");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t2. White (+Rs 100,00)");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t3. Red (+Rs 200,00)");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t4. Blue (+Rs 150,00)");
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
                    String col = sc.nextLine();
                    while (true) {
                        if (col.equals("1") || col.equals("2") || col.equals("3") || col.equals("4")) break;
                        else {
                            System.out.println();
                            System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                            System.out.println();
                            System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                            col = sc.nextLine();
                        }
                    }
                    if (col.equals("2")) {
                        totalPrice += 10000;
                        selectedMods.add(new Modification("Exterior | White", 10000));
                    } else if (col.equals("3")) {
                        totalPrice += 20000;
                        selectedMods.add(new Modification("Exterior | Red", 20000));
                    } else if (col.equals("4")) {
                        totalPrice += 15000;
                        selectedMods.add(new Modification("Exterior | Blue", 15000));
                    } else {
                        selectedMods.add(new Modification("Exterior | Black", 0));
                    }
                    
                    break;

                case "Interior":
                    System.out.println();
                    System.out.println(gold+"\t\t\t\t\t\t\t\tInterior"+reset);
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t1. Standard (+Rs 0)");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t2. Leather (+Rs 300,00)");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t3. Premium Leather (+Rs 600,00)");
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
                    String in = sc.nextLine();
                    while (true) {
                        if (in.equals("1") || in.equals("2") || in.equals("3")) break;
                        else {
                            System.out.println();
                            System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                            System.out.println();
                            System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                            in = sc.nextLine();
                        }
                    }
                    if (in.equals("2")) {
                        totalPrice += 30000;
                        selectedMods.add(new Modification("Interior | Leather", 30000));
                    } else if (in.equals("3")) {
                        totalPrice += 60000;
                        selectedMods.add(new Modification("Interior | Premium Leather", 60000));
                    } else {
                        selectedMods.add(new Modification("Interior | Standard", 0));
                    }
                    break;
            }
            options.remove(selected);
        }

        if (!selectedMods.isEmpty()) {
            System.out.println("\033[H\033[2J");
            System.out.println();
            System.out.println(purple+"\t\t\t\t\t\t\t\tDo you want to remove any customization?"+reset);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t1. Yes");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t2. No");

            int ans;
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
            while (true) {

                String input = sc.nextLine();

                try {
                    ans = Integer.parseInt(input);

                    if (ans == 1 || ans == 2) {
                        break;
                    } else {
                        System.out.println();
                        System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                        System.out.println();
                        System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                    }

                } catch (NumberFormatException e) {
                    System.out.println();
                    System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                }
            }

            if (ans == 1) {

                while (true) {

                    if (selectedMods.isEmpty()) {
                        System.out.println();
                        System.out.println("\t\t\t\t\t\t\t\tNo more customizations to remove...");
                        break;
                    }

                    System.out.println(purple+"\n\t\t\t\t\t\t\t\tSelected Customizations:"+reset);

                    for (int i = 0; i < selectedMods.size(); i++) {
                        System.out.println();
                        System.out.println("\t\t\t\t\t\t\t\t"+(i + 1) + ". " + selectedMods.get(i));
                    }
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t"+(selectedMods.size() + 1) + ". Done removing");

                    int choice;

                    while (true) {
                        System.out.println();
                        System.out.print("\t\t\t\t\t\t\t\tEnter your choice: ");
                        String input = sc.nextLine();

                        try {
                            choice = Integer.parseInt(input);

                            if (choice >= 1 && choice <= selectedMods.size() + 1) {
                                break;
                            } else {
                                System.out.println();
                                System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice.."+reset);
                                System.out.println();
                                System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println();
                            System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                            System.out.println();
                            System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                        }
                    }

                    if (choice == selectedMods.size() + 1) {
                        break;
                    }

                    Modification removed = selectedMods.remove(choice - 1);
                    totalPrice -= removed.price;

                    System.out.println("\t\t\t\t\t\t\t\tRemoved: " + removed.name);
                    System.out.println();
                    System.out.println(gold+"\t\t\t\t\t\t\t\tUpdated total price: Rs " + price(totalPrice)+reset);
                }
            }
        }
        finalBill(car, selectedMods, totalPrice);
    }

    public void finalBill(Car car, ArrayList<Modification> selectedMods, double totalPrice) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\033[H\033[2J");
        System.out.println(blue+"\n\t\t\t\t\t\t\t\t================ FINAL BILL ================"+reset);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tCar Name : " + car.name);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tBase Price : " + price(car.price));
        System.out.println(cyan+"\n\t\t\t\t\t\t\t\tModifications:"+reset);
        if (selectedMods.isEmpty()) {
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tNo Modifications selected...");
        } else {
            for (Modification mod : selectedMods) {
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\t-> " + mod);
            }
        }
        System.out.println("\033[H\033[2J");
        System.out.println("\n\t\t\t\t\t\t\t\tTotal Price : Rs " + price(totalPrice));
        System.out.println();
        System.out.println(purple+"\n\t\t\t\t\t\t\t\tChoose Payment Method:"+reset);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t1. Full Payment");
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\t2. EMI");
        System.out.println();
        System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");

        String payChoice = sc.nextLine();
        while (true) {
            if (payChoice.equals("1") || payChoice.equals("2")) break;
            else {
                System.out.println();
                System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                payChoice = sc.nextLine();
            }
        }
        PaymentService payment;
        if (payChoice.equals("1")) {
            payment = new FullPayment();
        } else {
            payment = new LoanPayment();
        }

        payment.processPayment(totalPrice);
    }

    interface PaymentService {
        void processPayment(double amount);
    }

    class FullPayment implements PaymentService {

        public void processPayment(double amount) {

            System.out.println("\033[H\033[2J");
            Scanner sc = new Scanner(System.in);
            System.out.println();
            System.out.println(blue+"\n\t\t\t\t\t\t\t\t--- FULL PAYMENT ---"+reset);
            System.out.println();
            System.out.println(gold+"\t\t\t\t\t\t\t\tTotal Amount: Rs " + price(amount)+reset);


            String location = "";
            while (true) {
                System.out.println(cyan+"\n\t\t\t\t\t\t\t\tSelect Delivery Location:"+reset);
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\t1. Hyderabad");
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\t2. Bengaluru");
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\t3. Chennai");
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\t4. Mumbai");
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\t5. Kolkata");
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\t6. Delhi");
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your choice: ");

                String choice = sc.nextLine();

                switch (choice) {
                    case "1": location = "Hyderabad"; break;
                    case "2": location = "Bengaluru"; break;
                    case "3": location = "Chennai"; break;
                    case "4": location = "Mumbai"; break;
                    case "5": location = "Kolkata"; break;
                    case "6": location = "Delhi"; break;
                    default:
                        System.out.println(red+"\t\t\t\t\t\t\t\tInvalid choice. Try again..."+reset);
                        continue;
                }
                break;
            }

            String accountNumber;
            while (true) {
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your Bank Account Number: ");
                accountNumber = sc.nextLine();

                if (accountNumber.matches("\\d{10,18}")) break;
                else {
                    System.out.println();
                    System.out.println(red+"\t\t\t\t\t\t\t\tInvalid account number (10-18 digits)..."+reset);
                }
            }

            String name;
            while (true) {
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter Account Holder Name: ");
                name = sc.nextLine();

                if (name.matches("[a-zA-Z ]{3,}")) break;
                else {
                    System.out.println();
                    System.out.println(red+"\t\t\t\t\t\t\t\tInvalid name..."+reset);
                }
            }

            String ifsc;
            while (true) {
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter IFSC Code: ");
                ifsc = sc.nextLine();

                if (ifsc.matches("[A-Z]{4}0[A-Z0-9]{6}")) break;
                else {
                    System.out.println();
                    System.out.println(red+"\t\t\t\t\t\t\t\tInvalid IFSC..."+reset);
                }
            }


            boolean paymentDone = false;

            while (!paymentDone) {

                int attempts = 0;
                boolean success = false;

                while (attempts < 3) {
                    System.out.println();
                    System.out.println(purple+"\n\t\t\t\t\t\t\t\tConfirm payment of Rs " + price(amount) + "/-" +reset);
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t->1.Yes");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t->2.No");
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
                    String confirm = sc.nextLine();

                    if (confirm.equalsIgnoreCase("1")) {
                        success = true;
                        System.out.println("\033[H\033[2J");
                        System.out.println(orange+"\t\t\t\t\t\t\tPlease wait while we are processing your payment..."+reset);
                        System.out.println();
                        System.out.println(gold+"\t\t\t\t\t\t\t\tProcessing Payment of Rs "+price(amount)+reset);
                        for (long i = 0; i < 200_000; i++) {
                            for (long j = 0; j < 200_000; j++) {
                            }
                        }
                        System.out.println();
                        System.out.println(green+"\t\t\t\t\t\t\t\t**Payment Successful**"+reset);
                        break;
                    } else if (confirm.equalsIgnoreCase("2")) {

                        System.out.println();
                        System.out.println(red+"\n\t\t\t\t\t\t\t\tPayment cancelled..."+reset);
                        System.out.println();
                        System.out.println("\t\t\t\t\t\t\t\t1. Go to Payment Methods");
                        System.out.println();
                        System.out.println("\t\t\t\t\t\t\t\t2. Exit");
                        System.out.println();
                        System.out.print("\t\t\t\t\t\t\t\tEnter your choice: ");

                        String choice = sc.nextLine();

                        while (true) {
                            if (choice.equals("1")) {

                                returnToPaymentMethods(amount);
                                return;
                            } else if (choice.equals("2")) {
                                System.out.println("\t\t\t\t\t\t\t\tExiting...");
                                System.exit(0);
                            } else {
                                System.out.println(red+"\t\t\t\t\t\t\t\tInvalid choice.."+reset);
                                System.out.println();
                                System.out.print("\t\t\t\t\t\t\t\tEnter your choice again:");
                                choice = sc.nextLine();
                            }
                        }

                    } else {
                        System.out.println();
                        System.out.println(red+"\t\t\t\t\t\t\t\tInvalid input..."+reset);
                        attempts++;
                    }
                }

                if (success) {
                    paymentDone = true;
                } else {
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\tToo many failed attempts.");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t1. Retry Payment");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t2. Payment Methods");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t3. Exit");
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");

                    String choice = sc.nextLine();

                    while (true) {
                        if (choice.equals("1")) {
                            break;
                        } else if (choice.equals("2")) {
                            returnToPaymentMethods(amount);
                            return;
                        } else if (choice.equals("3")) {
                            System.exit(0);
                        } else {
                            System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                            System.out.println();
                            System.out.print("\t\t\t\t\t\t\t\tEnter your choice again:");
                            choice = sc.nextLine();
                        }
                    }
                }
            }

            BankDetails userBank = new BankDetails(name, accountNumber, ifsc);
            bankDetails.add(userBank);


            java.time.LocalDate today = java.time.LocalDate.now();
            java.time.LocalDate deliveryDate = today.plusDays(10);


            System.out.println(blue+"\n\t\t\t\t\t\t\t\t========== FINAL RECEIPT =========="+reset);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tBooking Date      : " + today);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tDelivery Date     : " + deliveryDate);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tDelivery Location : " + location);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tPayment Mode      : Full Payment");
            System.out.println();
            System.out.println(gold+"\t\t\t\t\t\t\t\tAmount Paid       : Rs " + price(amount)+reset);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t=====================================");
            System.out.println();
            System.out.println(green+"\t\t\t\t\t\t\t\t Car Booked Successfully!"+reset);

            System.exit(0);
        }
        private void returnToPaymentMethods(double amount) {

            Scanner sc = new Scanner(System.in);
            System.out.println();
            System.out.println(purple+"\n\t\t\t\t\t\t\t\tChoose Payment Method:"+reset);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t1. Full Payment");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t2. EMI");
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter your choice: ");

            String payChoice = sc.nextLine();

            while (true) {
                if (payChoice.equals("1") || payChoice.equals("2")) break;
                else {
                    System.out.println();
                    System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                    payChoice = sc.nextLine();
                }
            }

            PaymentService payment;
            if (payChoice.equals("1")) {
                payment = new FullPayment();
            } else {
                payment = new LoanPayment();
            }

            payment.processPayment(amount);
        }
    }

    class LoanPayment implements PaymentService {
        Scanner sc = new Scanner(System.in);

        public void processPayment(double amount) {
            System.out.println("\033[H\033[2J");
            System.out.println(blue+"\n\t\t\t\t\t\t\t\t--- CAR EMI ---"+reset);
            System.out.println();
            System.out.println(cyan+"\n\t\t\t\t\t\t\t\tChoose Down Payment Option:"+reset);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t1. 20%");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t2. 30%");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t3. 40%");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t4. Choose another payment option ");
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter choice: ");

            int attempts = 0;
            double percent = 0;

            while (attempts < 2) {
                String choice = sc.nextLine();

                if (choice.equals("1")) {
                    percent = 20;
                    break;
                } else if (choice.equals("2")) {
                    percent = 30;
                    break;
                } else if (choice.equals("3")) {
                    percent = 40;
                    break;
                } else if (choice.equals("4")) {
                    returnToPaymentMethods(amount);
                    return;
                }
                 else {
                    attempts++;
                    System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice"+reset);
                    if (attempts < 2) {
                        System.out.println();
                        System.out.print(red+",Enter your choice again:"+reset);
                    } else {
                        System.out.println();
                        System.out.println(red+"\t\t\t\t\t\t\t\tToo many invalid attempts...Transaction cancelled..."+reset);
                        System.out.println();
                        System.out.println("\t\t\t\t\t\t\t\t->1.Try again\n\n\t\t\t\t\t\t\t\t->2.Go to payment methods\n\n\t\t\t\t\t\t\t\t->3.Exit");
                        System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
                        String cho = sc.nextLine();
                        ;
                        while (true) {
                            if (cho.equals("1")) {
                                processPayment(amount);
                            } else if (cho.equals("2")) {
                                System.out.println("\033[H\033[2J");
                                System.out.println(purple+"\t\t\t\t\t\t\t\tChoose Payment Method:"+reset);
                                System.out.println();
                                System.out.println("\t\t\t\t\t\t\t\t1. Full Payment");
                                System.out.println();
                                System.out.println("\t\t\t\t\t\t\t\t2. EMI");
                                System.out.println();
                                System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
                                String payChoice = sc.nextLine();
                                while (true) {
                                    if (payChoice.equals("1") || payChoice.equals("2")) break;
                                    else {
                                        System.out.println();
                                        System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice"+reset);
                                        System.out.println();
                                        System.out.print("Enter your choice again:");
                                        payChoice = sc.nextLine();
                                    }
                                }
                                PaymentService payment;
                                if (payChoice.equals("1")) payment = new FullPayment();
                                else {
                                    payment = new LoanPayment();
                                }
                                payment.processPayment(amount);
                            } else if (cho.equals("3")) {
                                System.exit(0);
                            } else {
                                System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                                System.out.println();
                                System.out.print("\t\t\t\t\t\t\t\tEnter your choice again:");
                            }

                        }
                    }
                }
            }

            double down = (percent / 100) * amount;
            double loanAmount = amount - down;
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tDown Payment: Rs " + price(down));
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tMonthly EMI Amount: Rs " + price(loanAmount));
            System.out.println();
            loanAmount = amount - down;
            System.out.println("\033[H\033[2J");
            System.out.println(cyan+"\n\t\t\t\t\t\t\t\tChoose Interest Rate:"+reset);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t1. 7% (Excellent credit)");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t2. 9% (Good credit)");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t3. 11% (Average)");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t4. 13% (Low credit)");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t5. Choose another payment option: ");
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter your choice: ");
            String rateInterest = sc.nextLine();
            int interestChoice;
            while (true) {
                if (rateInterest.equals("1")) {
                    interestChoice = 1;
                    break;
                } else if (rateInterest.equals("2")) {
                    interestChoice = 2;
                    break;
                } else if (rateInterest.equals("3")) {
                    interestChoice = 3;
                    break;
                } else if (rateInterest.equals("4")) {
                    interestChoice = 4;
                    break;
                } else if(rateInterest.equals("5")){
                    returnToPaymentMethods(amount);
                    return;
                }
                else {System.out.println();
                    System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                    rateInterest = sc.nextLine();
                }
            }


            double annualRate = 0;

            switch (interestChoice) {
                case 1:
                    annualRate = 7;
                    break;
                case 2:
                    annualRate = 9;
                    break;
                case 3:
                    annualRate = 11;
                    break;
                case 4:
                    annualRate = 13;
                    break;
                case 5:
                    returnToPaymentMethods(amount);
                    break;
                default:
                    System.out.println(red+"\t\t\t\t\t\t\t\tInvalid choice, defaulting to 9%"+reset);
                    annualRate = 9;
            }

            double rate = annualRate / 12 / 100;
            System.out.println("\033[H\033[2J");
            System.out.println(cyan+"\t\t\t\t\t\t\t\tChoose tenure (Months)"+reset);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t->1.06 months\n\n\t\t\t\t\t\t\t\t->2.12 months\n\n\t\t\t\t\t\t\t\t->3.24 months\n\n\t\t\t\t\t\t\t\t->4.36 months\n\n\t\t\t\t\t\t\t\t->5.48 months\n\n\t\t\t\t\t\t\t\t->6.60 months\n\n\t\t\t\t\t\t\t\t->7.Choose another payment option: ");
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
            int n;
            String choice = sc.nextLine();
            while (true) {
                if (choice.equals("1")) {
                    n = 6;
                    break;
                } else if (choice.equals("2")) {
                    n = 12;
                    break;
                } else if (choice.equals("3")) {
                    n = 24;
                    break;
                } else if (choice.equals("4")) {
                    n = 36;
                    break;
                } else if (choice.equals("5")) {
                    n = 48;
                    break;
                } else if (choice.equals("6")) {
                    n = 60;
                    break;
                } else if (choice.equals("7")) {
                    returnToPaymentMethods(amount);
                    return;
                }
                 else {
                    System.out.println();
                    System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                    choice = sc.nextLine();
                }

            }

            double emi = (loanAmount * rate * Math.pow(1 + rate, n)) /(Math.pow(1 + rate, n) - 1);
            System.out.println("\033[H\033[2J");
            System.out.println("\t\t\t\t\t\t\t\tEMI Amount: Rs " + price(loanAmount));
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tMonthly EMI: Rs " + Math.round(emi));
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tPlease pay an EMI of Rs " + String.format("%,.2f", emi) + " every month on or before the 5th.");
            System.out.println();
            System.out.println(cyan+"\n\t\t\t\t\t\t\t\tSelect Delivery Location:"+reset);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t1. Hyderabad");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t2. Bengaluru");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t3. Chennai");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t4. Mumbai");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t5. Kolkata");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t6. Delhi");
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
            String location = sc.nextLine();
            while (true) {
                if (location.equals("1")) {
                    location = "Hyderabad";
                    break;
                } else if (location.equals("2")) {
                    location = "Bengaluru";
                    break;
                } else if (location.equals("3")) {
                    location = "Chenna";
                    break;
                } else if (location.equals("4")) {
                    location = " Mumbai";
                    break;
                } else if (location.equals("5")) {
                    location = "Kolkata";
                    break;
                } else if (location.equals("6")) {
                    location = "Delhi";
                    break;
                } else {
                    System.out.println();

                    System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                    location = sc.nextLine();
                }
            }
            System.out.println();

            String accountNumber;
            while (true) {
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your Bank Account Number: ");
                accountNumber = sc.nextLine();

                if (accountNumber.matches("\\d{10,18}")) break;
                else{
                    System.out.println();
                    System.out.println(red+"\t\t\t\t\t\t\t\tInvalid account number (10-18 digits)..."+reset);
                    System.out.println();
                }
            }

            String name;
            while (true) {
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter Account Holder Name: ");
                name = sc.nextLine();

                if (name.matches("[a-zA-Z ]{3,}")) break;
                else {
                    System.out.println();
                    System.out.println(red+"\t\t\t\t\t\t\t\tInvalid name..."+reset);
                    System.out.println();
                }
            }

            String ifsc;
            while (true) {
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter IFSC Code: ");
                ifsc = sc.nextLine();

                if (ifsc.matches("[A-Z]{4}0[A-Z0-9]{6}")) break;
                else{
                    System.out.println();
                    System.out.println(red+"\t\t\t\t\t\t\t\tInvalid IFSC..."+reset);
                    System.out.println();
                }
            }

            boolean paymentDone = false;

            while (!paymentDone) {

                int attempt = 0;
                boolean success = false;

                while (attempt < 3) {
                    System.out.println();
                    System.out.println("\n\t\t\t\t\t\t\t\tConfirm down payment of Rs " + down);
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t->1.Yes");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t->2.No");
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
                    String confirm = sc.nextLine();

                    if (confirm.equalsIgnoreCase("1")) {
                        success = true;
                        System.out.println("\033[H\033[2J");
                        System.out.println(orange+"\t\t\t\t\t\t\tPlease wait while we are processing your payment..."+reset);
                        System.out.println();
                        System.out.println("\t\t\t\t\t\t\t\tProcessing Payment of Rs "+price(amount));
                        for (long i = 0; i < 200_000; i++) {
                            for (long j = 0; j < 200_000; j++) {
                                // empty
                            }
                        }
                        System.out.println();
                        System.out.println(green+"\t\t\t\t\t\t\t\t**Payment Successful**"+reset);
                        break;
                    } else if (confirm.equalsIgnoreCase("2")) {

                        System.out.println();
                        System.out.println(red+"\n\t\t\t\t\t\t\t\tPayment cancelled..."+reset);
                        System.out.println();
                        System.out.println("\t\t\t\t\t\t\t\t1. Go to Payment Methods");
                        System.out.println();
                        System.out.println("\t\t\t\t\t\t\t\t2. Exit");
                        System.out.println();
                        System.out.print("\t\t\t\t\t\t\t\tEnter your choice: ");

                        String choic = sc.nextLine();

                        while (true) {
                            if (choice.equals("1")) {

                                returnToPaymentMethods(amount);
                                return;
                            } else if (choice.equals("2")) {
                                System.out.println("\t\t\t\t\t\t\t\tExiting...");
                                System.exit(0);
                            } else {
                                System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                                System.out.println();
                                System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                                choice = sc.nextLine();
                            }
                        }

                    } else {
                        System.out.println(red+"\t\t\t\t\t\t\t\tInvalid input..."+reset);
                        attempt++;
                    }
                }

                if (success) {
                    paymentDone = true;
                } else {
                    System.out.println("\t\t\t\t\t\t\t\tToo many failed attempts.");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t1. Retry Payment");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t2. Payment Methods");
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t3. Exit");
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice: ");

                    String choic = sc.nextLine();

                    while (true) {
                        if (choic.equals("1")) {
                            break;
                        } else if (choic.equals("2")) {
                            returnToPaymentMethods(amount);
                            return;
                        } else if (choic.equals("3")) {
                            System.exit(0);
                        } else {
                            System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                            System.out.println();
                            System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                            choic = sc.nextLine();
                        }
                    }
                }
            }

            java.time.LocalDate today = java.time.LocalDate.now();
            java.time.LocalDate deliveryDate = today.plusDays(10);
            System.out.println("\033[H\033[2J");

            System.out.println("\n\t\t\t\t\t\t\t\t============= FINAL RECEIPT =============");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tBooking Date          : " + today);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tDelivery Date         : " + deliveryDate);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tDelivery Location     : " + location);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tPayment Details:");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tTotal Car Price       : " + price(amount));
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tDown Payment          : " + price(down));
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tRe-payment Amount     : " + price(loanAmount));
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tInterest Rate         : " + annualRate + "%");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tTenure                : " + n + " months");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tMonthly EMI           : Rs " + Math.round(emi));
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\tPlease pay the monthly EMI of "+price(Math.round(emi))+" on or before 5th.");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t=========================================");
            System.out.println();
            System.out.println(green+"\t\t\t\t\t\t\t\tCongratulations! Your car has been booked..."+reset);
            System.exit(0);
        }
        private void returnToPaymentMethods(double amount) {

            Scanner sc = new Scanner(System.in);
            System.out.println();
            System.out.println("\n\t\t\t\t\t\t\t\tChoose Payment Method:");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t1. Full Payment");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t2. EMI");
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter your choice: ");

            String payChoice = sc.nextLine();

            while (true) {
                if (payChoice.equals("1") || payChoice.equals("2")) break;
                else {
                    System.out.println();
                    System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice again: ");
                    payChoice = sc.nextLine();
                }
            }

            PaymentService payment;
            if (payChoice.equals("1")) {
                payment = new FullPayment();
            } else {
                payment = new LoanPayment();
            }

            payment.processPayment(amount);
        }
    }
    }


class CarShowRoom {
    static Scanner sc = new Scanner(System.in);
    public static final String reset = "\u001B[0m";

    public static final String black  = "\u001B[30m";
    public static final String red    = "\u001B[31m";
    public static final String green  = "\u001B[32m";
    public static final String yellow = "\u001B[33m";
    public static final String blue   = "\u001B[34m";
    public static final String gold       = "\u001B[38;5;220m";
    public static final String brown      = "\u001B[38;5;94m";
    public static final String purple = "\u001B[35m";
    public static final String cyan   = "\u001B[36m";
    public static final String white  = "\u001B[37m";
    public static final String orange = "\u001B[38;5;208m";

    static ArrayList<User> userList = new ArrayList<>();
    static String s;

    static {
        System.out.println();
        System.out.print("\033[H\033[2J");
        System.out.println();
        System.out.println();
        System.out.println(blue+"""
\t\t\t\t\t\t██╗   ██╗██╗     ████████╗██╗███╗   ███╗ █████╗ ████████╗███████╗
\t\t\t\t\t\t██║   ██║██║     ╚══██╔══╝██║████╗ ████║██╔══██╗╚══██╔══╝██╔════╝
\t\t\t\t\t\t██║   ██║██║        ██║   ██║██╔████╔██║███████║   ██║   █████╗  
\t\t\t\t\t\t██║   ██║██║        ██║   ██║██║╚██╔╝██║██╔══██║   ██║   ██╔══╝  
\t\t\t\t\t\t╚██████╔╝███████╗   ██║   ██║██║ ╚═╝ ██║██║  ██║   ██║   ███████╗
\t\t\t\t\t\t ╚═════╝ ╚══════╝   ╚═╝   ╚═╝╚═╝     ╚═╝╚═╝  ╚═╝   ╚═╝   ╚══════╝
"""+reset);
        System.out.println();
        System.out.println(red+"""
                \t\t\t\t\t        ██████╗  █████╗ ██████╗ ██╗  ██╗
                \t\t\t\t\t       ██╔════╝ ██╔══██╗██╔══██╗╚██╗██╔╝
                \t\t\t\t\t       ██║      ███████║██████╔╝ ╚███╔╝ 
                \t\t\t\t\t       ██║      ██╔══██║██╔══██╗ ██╔██╗ 
                \t\t\t\t\t       ╚██████╗ ██║  ██║██║  ██║██╔╝ ██╗
                \t\t\t\t\t        ╚═════╝ ╚═╝  ╚═╝╚═╝  ╚═╝╚═╝  ╚═╝
"""+reset);
        System.out.println();
        System.out.println("""
                \t\t\t\t\t\t ██████╗ ███╗   ███╗██╗    ██╗
                \t\t\t\t\t\t ██╔══██╗████╗ ████║██║    ██║
                \t\t\t\t\t\t ██████╔╝██╔████╔██║██║ █╗ ██║
                \t\t\t\t\t\t ██╔══██╗██║╚██╔╝██║██║███╗██║
                \t\t\t\t\t\t ██████╔╝██║ ╚═╝ ██║╚███╔███╔╝
                \t\t\t\t\t\t ╚═════╝ ╚═╝     ╚═╝ ╚══╝╚══╝ 
""");
    }


    public static void Login(String s) {
        User foundUser = null;
        System.out.println("\033[H\033[2J");
        System.out.println(orange+"""
\t\t\t\t\t\t\t   ██╗      ██████╗  ██████╗ ██╗███╗   ██╗
\t\t\t\t\t\t\t   ██║     ██╔═══██╗██╔════╝ ██║████╗  ██║
\t\t\t\t\t\t\t   ██║     ██║   ██║██║  ███╗██║██╔██╗ ██║
\t\t\t\t\t\t\t   ██║     ██║   ██║██║   ██║██║██║╚██╗██║
\t\t\t\t\t\t\t   ███████╗╚██████╔╝╚██████╔╝██║██║ ╚████║
\t\t\t\t\t\t\t   ╚══════╝ ╚═════╝  ╚═════╝ ╚═╝╚═╝  ╚═══╝
"""+reset);
        System.out.println();
        System.out.print("\t\t\t\t\t\t\t\tEnter user name:");

        String userName = sc.nextLine();
        for (User user : userList) {
            if (user.getUserName().equals(userName)) {
                foundUser = user;
                break;
            }
        }
        if (foundUser == null) {
            System.out.println();
            System.out.println(red+"\t\t\t\t\t\t\t\t\tUser not found..."+reset);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t\t1. Try again");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t\t2. Register");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t\t3. Exit");
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\t\tEnter your choice:");


            while (true) {
                String choice = sc.nextLine();

                if (choice.equals("1")) {
                    Login(s);
                    break;
                } else if (choice.equals("2")) {
                    register(s);
                    break;
                }
                 else if (choice.equals("3")) {
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\t\tYou choose to Exit...");
                    System.exit(0);
                } else {
                    System.out.println();
                    System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice again:");
                }
            }
        } else {
            boolean success = userNameAndPasswordCheck(foundUser, userName);

            if (success) {
                System.out.println();
                System.out.println("\033[H\033[2J");
                System.out.println("\t\t\t\t\t\t\t\tLogin successful...");

                CarServiceImplementation obj = new CarServiceImplementation();

                switch (s) {
                    case "1" -> {
                        obj.carTypes();
                        return;
                    }
                    case "2" -> {
                        obj.rentCar();
                        return;
                    }
                    case "3" -> {
                        obj.testRide();
                        return;
                    }
                }
            } else {
                System.out.println("\033[H\033[2J");
                System.out.println(red+"\t\t\t\t\t\t\t\tLogin failed..."+reset);
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\t1. Try again");
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\t2. Register");
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\t3. Exit");
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");


                while (true) {
                    String choice = sc.nextLine();

                    if (choice.equals("1")) {
                        Login(s);
                        break;
                    } else if (choice.equals("2")) {
                        register(s);
                        break;
                    } else if (choice.equals("3")) {
                        System.out.println("\t\t\t\t\t\t\t\tYou choose to Exit...");
                        System.exit(0);
                    } else {
                        System.out.println();
                        System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                        System.out.println();
                        System.out.print("\t\t\t\t\t\t\t\tEnter your choice again:");
                    }
                }
            }
        }
    }


    public static boolean userNameAndPasswordCheck(User user, String userName) {


        if (user.getUserName().equals(userName)) {
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter Your password:");

            String password = sc.nextLine();
            if (user.getPassword().equals(password)) {
                return true;
            } else {
                int attempts = 0;
                while (attempts < 2) {
                    System.out.println();
                    System.out.println(red+"\t\t\t\t\t\t\t\tEntered password is incorrect..."+reset);
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your password again:");

                    password = sc.nextLine();
                    if (user.getPassword().equals(password)) {
                        return true;
                    }
                    attempts++;
                }
                System.out.println();
                System.out.println("\t\t\t\t\t\t\t\tIt seems you forgot your password");
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your mobile number:");


                int attemptsPh = 0;
                String ph = sc.nextLine();

                while (true) {
                    if (!phNumberValidation(ph)) {
                        attemptsPh++;
                        if (attemptsPh == 3) {
                            System.out.println();
                            System.out.println("\t\t\t\t\t\t\t\tToo many invalid attempts...");
                            System.out.println();
                            return false;
                        }
                        ph = sc.nextLine();
                    } else if (!ph.equals(user.ph_number)) {
                        System.out.println();
                        System.out.println(red+"\t\t\t\t\t\t\t\tPhone number does not match registered number..."+reset);
                        attemptsPh++;
                        if (attemptsPh == 3) {
                            System.out.println();
                            System.out.println(red+"\t\t\t\t\t\t\t\tToo many failed attempts..."+reset);
                            return false;
                        }
                        System.out.println();
                        System.out.print("\t\t\t\t\t\t\t\tEnter your mobile number again:");

                        ph = sc.nextLine();
                    } else {
                        break;
                    }
                }
                Random a = new Random();
                attempts = 0;
                while (attempts < 3) {
                    int otp = a.nextInt(9000);
                    otp += 1000;
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\tYour otp:" + otp);
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your otp:");

                    String ot = sc.nextLine();
                    if (otpCheck(otp, ot)) {
                        return true;
                    }
                    attempts++;
                }
                System.out.println();
                System.out.println(red+"\t\t\t\t\t\t\t\tOTP failed 3 times..."+reset);
                System.out.println();
                return false;
            }

        }
        return false;
    }

    public String price(double price) {
    NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.of("en", "IN"));
    return nf.format(price);
    }

    public static boolean otpCheck(int otp, String ot) {
        String Otp = String.valueOf(otp);
        if (ot.length() != 4) {
            System.out.println();
            System.out.println(red+"\t\t\t\t\t\t\t\tInvalid Otp..."+reset);
            System.out.println();
            return false;
        }
        for (int i = 0; i < ot.length(); i++) {
            if (Otp.charAt(i) != ot.charAt(i)) {
                System.out.println();
                System.out.println(red+"\t\t\t\t\t\t\t\tInvalid otp..."+reset);
                System.out.println();
                return false;
            }
        }
        return true;
    }

    public static void register(String s) {
        System.out.println(cyan+""" 
\t\t\t\t\t██████╗ ███████╗ ██████╗ ██╗███████╗████████╗██████╗  █████╗ ████████╗██╗ ██████╗ ███╗   ██╗
\t\t\t\t\t██╔══██╗██╔════╝██╔════╝ ██║██╔════╝╚══██╔══╝██╔══██╗██╔══██╗╚══██╔══╝██║██╔═══██╗████╗  ██║
\t\t\t\t\t██████╔╝█████╗  ██║  ███╗██║███████╗   ██║   ██████╔╝███████║   ██║   ██║██║   ██║██╔██╗ ██║
\t\t\t\t\t██╔══██╗██╔══╝  ██║   ██║██║╚════██║   ██║   ██╔══██╗██╔══██║   ██║   ██║██║   ██║██║╚██╗██║
\t\t\t\t\t██║  ██║███████╗╚██████╔╝██║███████║   ██║   ██║  ██║██║  ██║   ██║   ██║╚██████╔╝██║ ╚████║
\t\t\t\t\t╚═╝  ╚═╝╚══════╝ ╚═════╝ ╚═╝╚══════╝   ╚═╝   ╚═╝  ╚═╝╚═╝  ╚═╝   ╚═╝   ╚═╝ ╚═════╝ ╚═╝  ╚═══╝
"""+reset);
        User user2 = new User();
        System.out.println();
        System.out.print("\t\t\t\t\t\t\t\t     Enter your Name:");
        String name = sc.nextLine();
        while (!nameValidation(name)) {
            name = sc.nextLine();
        }
        user2.name = name;

        System.out.println();
        System.out.print("\t\t\t\t\t\t\t\tEnter Your mobile number:");
        String phNum = sc.nextLine();
        while (!phNumberValidation(phNum)) {
            phNum = sc.nextLine();
        }
        user2.ph_number = phNum;

        System.out.println();
        System.out.print("\t\t\t\t\t\t\t\tEnter your email:");

        String Email = sc.nextLine();
        while (!checkEmail(Email)) {
            Email = sc.nextLine();
        }
        user2.Email = Email;

        System.out.println();
        System.out.print("\t\t\t\t\t\t\t\tSet User name:");

        String userName = sc.nextLine();
        while (!userNameValidation(userName)) {
            userName = sc.nextLine();
        }
        user2.setUserName(userName);
        String password = passwordHandle();
        if (password == null) {
            System.out.println("\t\t\t\t\t\t\t\tYou choose to exit...");
            return;
        }
        user2.setPassword(password);
        System.out.println(green+"\t\t\t\t\t\t\t\tREGISTRATION SUCCESSFUL..."+reset);
        System.out.println();
        System.out.println("\t\t\t\t\t\t\t\tLogin here...");

        userList.add(user2);
        System.out.println();
        System.out.println("\033[H\033[2J");

        Login(s);
        return;
    }

    public static String passwordHandle() {

        while (true) {

            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tSet your password: ");

            String password = sc.nextLine();

            while (!checkPassword(password)) {
                password = sc.nextLine();
            }

            int attempts = 0;

            while (attempts < 3) {
                System.out.println();
                Console console = System.console();
                String confirmPassword;

                if (console != null) {
                    confirmPassword = new String(console.readPassword("\t\t\t\t\t\t\t\tConfirm Password: "));
                } else {
                    confirmPassword = sc.nextLine();
                }

                if (password.equals(confirmPassword)) {
                    return password;
                } else {
                    attempts++;
                    System.out.println();
                    System.out.println(red+"\t\t\t\t\t\t\t\tPasswords do not match!"+reset);
                    System.out.println();
                }
            }
            System.out.println(red+"\t\t\t\t\t\t\t\tYou failed 3 times..."+reset);
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t->1.Try again");
            System.out.println();
            System.out.println("\t\t\t\t\t\t\t\t->2.Exit");
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter your choice:");
            while (true) {
                String choice = sc.nextLine();

                if (choice.equals("1")) {
                    System.out.println();
                    System.out.println("\033[H\033[2J");
                    System.out.println("\t\t\t\t\t\t\t\tRestarting password setup...\n");

                    break;
                } else if (choice.equals("2")) {
                    System.out.println();
                    System.out.println("\t\t\t\t\t\t\t\tYou chose to exit");

                    return null;
                } else {
                    System.out.println();
                    System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                    System.out.println();
                    System.out.print("\t\t\t\t\t\t\t\tEnter your choice again:");
                }
            }
        }
    }

    public static boolean checkPassword(String psw) {
        if (psw.length() < 8) {
            System.out.println();
            System.out.println(red+"\t\t\t\t\t\t\t\tWeak password,Password should contain at least 8 characters..."+reset);
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter password again:");

            return false;
        }
        int count = 0, numCount = 0, capCount = 0, specCount = 0;
        for (int i = 0; i < psw.length(); i++) {
            char ch = psw.charAt(i);
            if (ch >= '0' && ch <= '9' && numCount == 0) {
                count++;
                numCount += 1;
            } else if (ch >= 'A' && ch <= 'Z' && capCount == 0) {
                count++;
                capCount += 1;
            } else if (!Character.isLetterOrDigit(ch) && specCount == 0) {
                specCount++;
                count++;
            }
        }
        if (count >= 3) return true;
        else if (numCount == 0) {
            System.out.println(red+"\t\t\t\t\t\t\tWeak password,password must contain at least one digit..."+reset);
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter password Again:");

            return false;
        } else if (capCount == 0) {
            System.out.println();
            System.out.println(red+"\t\t\t\t\t\t\tWeak password,password must contain at least one capital letter..."+reset);
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter password Again:");
            return false;
        } else if (specCount == 0) {
            System.out.println();
            System.out.println(red+"\t\t\t\t\t\t\tWeak password,password must contain at least one special character..."+reset);
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter password Again:");

            return false;
        }
        return false;
    }

    public static boolean checkEmail(String email) {
        if (!email.endsWith("@gmail.com")) {
            System.out.println();
            System.out.println(red+"\t\t\t\t\t\t\t\tInvalid Email,it should end with ' @gmail.com '"+reset);
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter your mail again:");

            return false;
        }
        if (email.contains(" ")) {
            System.out.println();
            System.out.println(red+"\t\t\t\t\t\t\t\tInvalid Email,it should not contain spaces..."+reset);
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter your mail again:");

            return false;
        }
        for (int i = 0; i < email.length(); i++) {
            if (i == 0 &&  email.charAt(i) == '@') {
                System.out.println();
                System.out.println(red+"\t\t\t\t\t\t\tEmail should not start with special characters..."+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your email again:");
                return false;
            }
            char ch = email.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                System.out.println();
                System.out.println(red+"\t\t\t\t\t\t\tInvalid Email,it should not contain capital letters..."+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your mail again:");

                return false;
            }
            if (!Character.isLetterOrDigit(ch) && ch != '@' && ch != '.') {
                System.out.println();
                System.out.println(red+"\t\t\t\t\t\t\tInvalid Email,it should not contain special characters..."+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your mail again:");
                return false;
            }
        }
        return true;
    }

    public static boolean userNameValidation(String s) {
        int count=0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(Character.isLetter(ch))count++;
            if (!Character.isLetterOrDigit(ch)) {
                System.out.println();
                System.out.println(red+"\t\t\t\t\t\t\tUser name should only contain alphabet and numbers"+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your User name again:");

                return false;
            }
        }
        if(count==0){
            System.out.println();
            System.out.println(red+"\t\t\t\t\t\t\tUser name should contain at least one alphabet"+reset);
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter your User name again:");
            return false;
        }
        return true;
    }

    public static boolean phNumberValidation(String number) {

    number = number.trim();
    for (int i = 0; i < number.length(); i++) {
        char ch = number.charAt(i);
        if (ch < '0' || ch > '9') {
            System.out.println();
            System.out.println(red+"\t\t\t\t\t\t\t\tInvalid mobile number..."+reset);
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter your Number again:");
            return false;
        }
    }

    number = number.replaceFirst("^0+", "");
    if (number.length() != 10) {
        System.out.println();
        System.out.println(red+"\t\t\t\t\t\t\t\tMobile Number should contain 10 digits..."+reset);
        System.out.println();
        System.out.print("\t\t\t\t\t\t\t\tEnter your Number again:");
        return false;
    }
    if (number.charAt(0) >= '0' && number.charAt(0) <= '5') {
        System.out.println();
        System.out.println(red+"\t\t\t\t\t\t\t\tMobile number should start with (6-9) "+reset);
        System.out.println();
        System.out.print("\t\t\t\t\t\t\t\tEnter your Number again:");
        return false;
    }

    return true;
}

    public static boolean nameValidation(String name) {
        int len = name.length(), count = 0;
        if(name.isEmpty()){
            System.out.println();
            System.out.print(red+"\t\t\t\t\t\t\t\tInvalid name..."+reset);
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter your name again:");
            return false;
        }
        for (int i = 0; i < len; i++) {
            char ch = name.charAt(i);
            if (ch >= '0' && ch <= '9') {
                System.out.println();
                System.out.println(red+"\t\t\t\t\t\t\t\tName should not contain any numbers...!"+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your name again:");
                return false;
            } else if (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z' || ch == ' ') count++;
        }
        if (count == len) return true;
        else {
            System.out.println();
            System.out.println(red+"\t\t\t\t\t\t\tname should not contain any special characters...!"+reset);
            System.out.println();
            System.out.print("\t\t\t\t\t\t\t\tEnter your name again:");
            return false;
        }
    }

    public static void main(String[] args) {
        User user1 = new User();
        user1.name = "Krishna";
        user1.ph_number = "0000000000";
        user1.Email = "Swa@gmail.com";
        user1.setUserName("s");
        user1.setPassword("s");
        userList.add(user1);
        System.out.println();
        System.out.println();
        System.out.println(gold+"\t\t\t\t\t\t\t\t\t ==>WELCOME<=="+reset);
        System.out.println();

        System.out.println("\t\t\t\t\t\t\t\t\t  ->1.BUY\n\n\t\t\t\t\t\t\t\t\t  ->2.RENT\n\n\t\t\t\t\t\t\t\t\t  ->3.TEST DRIVE\n\n\t\t\t\t\t\t\t\t\t  ->4.Exit");
        System.out.println();
        System.out.print("\t\t\t\t\t\t\t\t\tEnter your choice:");

        while (true) {
            s = sc.nextLine();
            if(s.isEmpty()){
                System.out.println();
                System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your choice again:");
                continue;
            }
            char ch = s.charAt(0);
            if (s.length() != 1) {
                System.out.println();
                System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your choice again:");
            } else if (ch == '1') {
                System.out.println("\033[H\033[2J");
                System.out.println(yellow+"""
                        \t\t\t\t\t   ██████╗ ██╗   ██╗██╗   ██╗
                        \t\t\t\t\t   ██╔══██╗██║   ██║╚██╗ ██╔╝
                        \t\t\t\t\t   ██████╔╝██║   ██║ ╚████╔╝ 
                        \t\t\t\t\t   ██╔══██╗██║   ██║  ╚██╔╝  
                        \t\t\t\t\t   ██████╔╝╚██████╔╝   ██║   
                        \t\t\t\t\t   ╚═════╝  ╚═════╝    ╚═╝   
"""+reset);
                System.out.println();
                break;
            } else if (ch == '2') {
                System.out.println("\033[H\033[2J");
                System.out.println(purple+"""
                        \t\t\t\t\t██████╗ ███████╗███╗   ██╗████████╗
                        \t\t\t\t\t██╔══██╗██╔════╝████╗  ██║╚══██╔══╝
                        \t\t\t\t\t██████╔╝█████╗  ██╔██╗ ██║   ██║   
                        \t\t\t\t\t██╔══██╗██╔══╝  ██║╚██╗██║   ██║   
                        \t\t\t\t\t██║  ██║███████╗██║ ╚████║   ██║   
                        \t\t\t\t\t╚═╝  ╚═╝╚══════╝╚═╝  ╚═══╝   ╚═╝   
"""+reset);
                System.out.println();
                break;
            } else if (ch == '3') {
                System.out.println("\033[H\033[2J");
                System.out.println(red+
                        "\t\t\t\t\t████████╗███████╗███████╗████████╗    ██████╗ ██████╗ ██╗██╗   ██╗███████╗\n" +
                                "\t\t\t\t\t╚══██╔══╝██╔════╝██╔════╝╚══██╔══╝    ██╔══██╗██╔══██╗██║██║   ██║██╔════╝\n" +
                                "\t\t\t\t\t   ██║   █████╗  ███████╗   ██║       ██║  ██║██████╔╝██║██║   ██║█████╗  \n" +
                                "\t\t\t\t\t   ██║   ██╔══╝  ╚════██║   ██║       ██║  ██║██╔══██╗██║╚██╗ ██╔╝██╔══╝  \n" +
                                "\t\t\t\t\t   ██║   ███████╗███████║   ██║       ██████╔╝██║  ██║██║ ╚████╔╝ ███████╗\n" +
                                "\t\t\t\t\t   ╚═╝   ╚══════╝╚══════╝   ╚═╝       ╚═════╝ ╚═╝  ╚═╝╚═╝  ╚═══╝  ╚══════╝"
                +reset);
                break;
            } else if (ch == '4') {
                System.out.println("\033[H\033[2J");
                System.out.println("\t\t\t\t\t\t\t\tYou selected to Exit");
                System.exit(0);
            } else {
                System.out.println();
                System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your choice again:");
            }
        }

        System.out.println(purple+"\t\t\t\t\t\t\t\t\tDo you have an account???"+reset);

        System.out.println("\n\t\t\t\t\t\t\t\t\t   ->1.Yes\n\n\t\t\t\t\t\t\t\t\t   ->2.No");
        System.out.println();
        System.out.print("\t\t\t\t\t\t\t\t\tEnter your choice:");
        String num;
        while (true) {
            num = sc.nextLine();
            if (num.length() == 1 && num.charAt(0) == '1') {
                System.out.println(orange+"\t\t\t\t\t\t\t\tYou have an account,just login here..."+reset);
                Login(s);
                break;
            } else if (num.length() == 1 && num.charAt(0) == '2') {

                System.out.println("\033[H\033[2J");

                System.out.println();
                System.out.println(orange+"\t\t\t\t\t\t\t\tYou don't have an account,Register here..."+reset);
                System.out.println();
                register(s);
                break;
            } else {
                System.out.println();
                System.out.print(red+"\t\t\t\t\t\t\t\tInvalid choice..."+reset);
                System.out.println();
                System.out.print("\t\t\t\t\t\t\t\tEnter your choice again:");
            }
        }
    }                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             
}