package Project1;
import java.util.Scanner;
class Metrotick {
    String name;
    int age;
    int dist;
    int fare;
    static Scanner sc = new Scanner(System.in);
    void display(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void calc() {
        this.dist = dist;
        this.fare = fare;
        dist = 0;
        while (true) {
            dist = sc.nextInt();
            if (dist > 0 && dist <= 50) {
                if (dist <= 15) {
                    fare = dist * 3;
                } else if (dist >= 16 && dist <= 30) {
                    fare = (int) (dist * 2.4);
                } else {
                    fare = dist * 2;
                }
                break;
            } else {
                System.out.println("Invalid Distance!!");
            }
            System.out.println(" Enter the correct Distance:");



        }
    }


    String genet(){
        System.out.println();
         return "CMRL" + (int)(Math.random()*1000);
    }
    public static void main(String[] args) {

        Metrotick m = new Metrotick();
        System.out.println("Enter your Name: ");
        String Name = sc.nextLine();
        
        System.out.println("Enter your Age:");
        int Age = sc.nextInt();
        
        sc.nextLine();
        m.display(Name, Age);

        System.out.println("Enter your Source: ");

        String source = sc.nextLine();

       

        System.out.println("Enter your Destination: ");
        String destination = sc.nextLine();

        int choice = 0;
        int i = 0;

        while(choice<1 || choice>3) {
            System.out.println("Modes of Transport : " +" "+ " \nMetro = 1\nLocal train = 2\nBus = 3");
            choice = sc.nextInt();

            switch (choice) {
                case 1:

                    System.out.println("Enter the Distance:");
                    m.calc();
                    i = m.fare + 15;
                    break;
                case 2:

                    System.out.println("Enter the distance :");
                    m.calc();
                    i = m.fare + 5;
                    break;
                case 3:

                    System.out.println("Enter the distance :");
                    m.calc();
                    i = m.fare + 10;
                    break;

                    default:
                        System.out.println("Invalid Choice!!");
            }
        }
        System.out.println("-------Ticket Details-------");
        System.out.println("Ticket-ID:" + " " + m.genet());
        System.out.println("Name of the passenger :" + " " + m.name);
        System.out.println("Age :" + " " + m.age);

        System.out.println("Source:" + source);
        System.out.println("Destination:" + destination);
        System.out.println("The Distance is :" + " " + m.dist);
        System.out.println("The Fare is : " + " " + i);
        System.out.println("Have a Safe Journey!!!");

    }
}