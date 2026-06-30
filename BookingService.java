
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BookingService {
    List<Train> trains = new ArrayList<>();
    List<Ticket> tickets = new ArrayList<>();

    public BookingService(){
        trains.add(new Train(101, "Bhadrak Passenger", "Paradeep", "Bhadrak", 100));
        trains.add(new Train(102, "Puri Paradeep", "Puri", "Paradeep", 200));
        trains.add(new Train(103, "Puri Intersity", "Bangiripusi", "puri", 250));
        trains.add(new Train(104, "Vande Bhara", "Cuttack", "Bengaluru", 500));
    }

    public List<Train> searchTrain(String source,String destination){
        List<Train> res = new ArrayList<>();
        for(Train train:trains){
            if(train.getSource().equalsIgnoreCase(source) && train.getDestination().equalsIgnoreCase(destination)){
                res.add(train);
            }
        }
        return res;
    }

    public Ticket bookTicket(User user,int tarinId,int seatCount){
        for(Train train:trains){
            if(train.getTrainId() == tarinId){
                if(train.bookSeat(seatCount)){
                    Ticket ticket = new Ticket(train, user, seatCount);
                    tickets.add(ticket);
                    return ticket;
                }
                else{
                    System.out.println("seat not avalable");
                    return null;
                }
            }
        }
        System.out.println("Train ID not found");
        return null;
    }

    public List<Ticket> getTicketByUser(User user){
        List<Ticket> res = new ArrayList<>();
        for(Ticket ticket:tickets){
            if(ticket.getUser().getUserName().equalsIgnoreCase(user.getUserName())){
                res.add(ticket);
            }
        }
        return res;
    }

    public boolean cancelTicket(int ticketId,User user){
        Iterator<Ticket> iterator = tickets.listIterator();
        while(iterator.hasNext()){
            Ticket ticket = iterator.next();
            if(ticket.getTicketId() == ticketId && ticket.getUser().getUserName().equalsIgnoreCase(user.getUserName())){
                Train train = ticket.getTrain();
                train.cancelSeat(ticket.getSeatBook());
                iterator.remove();
                System.out.println("Ticket"+ticketId+"cancel successfully");
                return true;
            }
        }
        System.out.println("Ticket not found");
        return false;
    }

    public void listOfTrain(){
        System.out.println("List of all train");
        for(Train train:trains){
            System.out.println(train);
        }
    }

    
}
