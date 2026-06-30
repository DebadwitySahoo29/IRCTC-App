
import java.util.List;
import java.util.Scanner;

class IRCTC{

    private final Scanner sc = new Scanner(System.in);
    private final UserServices userServices = new UserServices();
    private final BookingService bookingService = new BookingService();


    public static void main(String[] args) {
        new IRCTC().start();
    }

    public void start(){
        while(true){
            System.out.println("----Welcome To IRCTC----");
            
            if(!userServices.isLoggedIn()){
                System.out.println("1.Register");
                System.out.println("2.Login");
                System.out.println("3.Exit");
                System.out.println("Enter your choice");
                int choice = sc.nextInt();
                
                switch (choice) {
                    case 1 -> register();
                    case 2 -> login();
                    case 3 -> exitApp();
                    default -> System.out.println("Invalid choice");
                }
            }
            else{
                showUserMenu();
            }
        }
    }

    public void register(){
        System.out.println("Enter Username:");
        String userName = sc.next();
        System.out.println("Enter password:");
        String password = sc.next();
        System.out.println("Enter Fullname:");
        String fullname = sc.next();
        System.out.println("Enter Contact:");
        String contact = sc.next();

        userServices.registerUser(userName, password, fullname, contact);
    }

    public void login(){
        System.out.print("Enter Username:");
        String userName = sc.next();
        System.out.print("Enter password");
        String password = sc.next();

        userServices.loginUser(userName, password);
    }

    public void exitApp(){
        System.out.println("Thank you for using IRCTC");
        System.exit(0);
    }

    private void showUserMenu(){
        while(userServices.isLoggedIn()){
            System.out.println("1.Search Train");
            System.out.println("2.Book Ticket");
            System.out.println("3.View Ticket");
            System.out.println("4.Cancel Ticket");
            System.out.println("5.View All Train");
            System.out.println("6.logOut");
            System.out.println("Enter your choice");
            int choice = sc.nextInt();
            
            switch (choice) {
                case 1 -> searchTrain();
                case 2 -> bookTicket();
                case 3 -> viewTicket();
                case 4 -> cancelTicket();
                case 5 -> bookingService.listOfTrain();
                case 6 -> userServices.logOutUser();
                default -> System.out.println("Invalid choice");
            }
        }
    }

    public void searchTrain(){
        System.out.println("Enter souce station");
        String source = sc.next();
        System.out.println("Enter destination station");
        String destination = sc.next();

        List<Train> trains = bookingService.searchTrain(source, destination);
        if(trains.isEmpty()){
            System.out.println("Train not found "+source+" "+destination);
            return;
        }
        System.out.println("Train Found ");
        for(Train train:trains){
            System.out.println(train);
        }

        System.out.println("Do you want to book ticket ? (Yes/No)");
        String choice = sc.next();

        if(choice.equalsIgnoreCase("yes")){
            System.out.println("Enter trainId");
            int trainId = sc.nextInt();
            System.out.println("Enter how many seats book");
            int seats = sc.nextInt();
            Ticket ticket = bookingService.bookTicket(userServices.getUser(), trainId, seats);

            if(ticket != null){
                System.out.println("Booking Successful");
                System.out.println(ticket);
            }
        }
        else{
                System.out.println("Return to menu....");
        }
    }

    public void bookTicket(){
        System.out.println("Enter souce station");
        String source = sc.next();
        System.out.println("Enter destination station");
        String destination = sc.next();

        List<Train> trains = bookingService.searchTrain(source, destination);
        if(trains.isEmpty()){
            System.out.println("Train not found in the source and destination");
            return;
        }
        System.out.println("Train Availabel ");
        for(Train train:trains){
            System.out.println(train);
        }

        System.out.println("Enter trainId");
            int trainId = sc.nextInt();
            System.out.println("Enter how many seats book");
            int seats = sc.nextInt();
            Ticket ticket = bookingService.bookTicket(userServices.getUser(), trainId, seats);

            if(ticket != null){
                System.out.println("Booking Successful");
                System.out.println(ticket);
            }
    }

    private void viewTicket(){
        List<Ticket> ticketByUser = bookingService.getTicketByUser(userServices.getUser());
        if(ticketByUser.isEmpty()){
            System.out.println("Ticket not found");
        }
        else{
            System.out.println("Your Ticket");
            for(Ticket ticket:ticketByUser){
                System.out.println(ticket);
            }
        }
    }

    private void cancelTicket(){
        System.out.println("Enter TicketId To Cancel");
        int ticketId = sc.nextInt();

        bookingService.cancelTicket(ticketId, userServices.getUser());
    }
}