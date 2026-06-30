public class Ticket {
    private int ticketId;
    private Train train;
    private User user;
    private int seatBook;
    private static int counter = 1001;

    public Ticket(Train train, User user, int seatBook) {
        this.ticketId = counter++;
        this.train = train;
        this.user = user;
        this.seatBook = seatBook;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public int getSeatBook() {
        return seatBook;
    }

    public void setSeatBook(int seatBook) {
        this.seatBook = seatBook;
    }

    public static int getCounter() {
        return counter;
    }

    public static void setCounter(int counter) {
        Ticket.counter = counter;
    }

    @Override
    public String toString(){
        return "TicketId "+ticketId+
        " |"+" TrainName "+train.getName()+
        " |"+" Source -> Destination"+train.getSource()+"->"+train.getDestination()+
        " |"+" Seat "+seatBook+" |"+"Booked By"+user.getFullName();
    }
    
}
