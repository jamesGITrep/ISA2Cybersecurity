package MYOWN;
import java.util.*;

public class CyberSecurityMonitor{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        ArrayList <ComputerSystem> systems = new ArrayList<>();
        SystemAdmin admin = new SystemAdmin("Coraly");
        CEO ceo = new CEO("James");

        int option;
        do{
            System.out.println("\nWELCOME TO THE JAYNED CORP CYBER SECURITY MONITORING SYSTEM");
            System.out.println("Please select an option:");
            System.out.println("1. Register a new system");
            System.out.println("2. Display all existing systems");
            System.out.println("3. Delete a system");
            System.out.println("4. Monitor System Activity");
            System.out.println("5. Exit");
            System.out.println("Enter option:");
            option = sc.nextInt();
            sc.nextLine();

            switch (option)
            {
                case 1:
                System.out.println("Enter System name: ");
                String sName = sc.nextLine();
                System.out.println("Enter system type: (Server/Desktop/Laptop): ");
                String sType = sc.nextLine();
                System.out.println("Enter IP Address: ");
                String ip = sc.nextLine();

                ComputerSystem cs = new ComputerSystem(sName, ip, sType);
                systems.add(cs);

                System.out.println("System being registered by: (1.CEO, 2.Admin)");
                int regOption = sc.nextInt();
                sc.nextLine();



                // switch (regOption){

                //     case 1:
                //     ceo.registerSystemIp(cs, ip);

                //     case 2:
                //     admin.registerSystemIp(cs, ip);

                //     default:
                //     System.out.println("Invalid option for registering user. Start again.");
                // }
                
                
                
                
                if (regOption == 1)
                    {
                        ceo.registerSystemIp(cs, ip);
                    }
                    else if (regOption==2){
                        admin.registerSystemIp(cs, ip);
                    }
                    else {
                        System.out.println("Invalid option for registering user. Start again.");
                    }
                break;
                


                case 2:
                System.out.println("\n COMPUTER SYSTEMS");
                for (ComputerSystem c : systems)
                    {
                        c.displaySystem();
                    }
                break;

                
                case 3:
                System.out.println("Please enter the name of the system that is to be deleted:");
                String delName = sc.nextLine();
                systems.removeIf(c -> c.getSystemName().equalsIgnoreCase(delName));
                System.out.println("System deleted from records.");
                break;
                


                case 4:
                System.out.println("Who is monitoring the systems (1.CEo, 2.Admin)");
                int monitorChoice = sc.nextInt();
                sc.nextLine();
                if (monitorChoice == 1)
                    {
                        ceo.monitorActivity();
                    }
                    else
                    {
                        admin.monitorActivity();
                    }
                break;


                case 5:
                System.out.println("SYSTEM EXIT COMPLETE.");
                break;

                default:
                System.out.println("INVALID OPTION! Try Again.");
            }
        }while (option !=5);

        sc.close();


        }



    }
