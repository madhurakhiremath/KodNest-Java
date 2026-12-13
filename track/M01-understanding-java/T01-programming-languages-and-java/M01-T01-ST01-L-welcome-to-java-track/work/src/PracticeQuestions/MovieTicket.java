package PracticeQuestions;

public class MovieTicket {
    String movieName;
    String customerName;
    int numberOfTickets;
    double ticketPrice;

    void calculateTotal() {
        double totalAmount = numberOfTickets * ticketPrice;
        System.out.println("Movie Name: " + movieName);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Number Of Tickets: " + numberOfTickets);
        System.out.println("Total Ticket Amount: " + totalAmount);
    }


    public static void main(String[] args){
        MovieTicket booking = new MovieTicket();
        booking.movieName = "Hubbali Hunters";
        booking.customerName = "Madhura";
        booking.numberOfTickets = 3;
        booking.ticketPrice = 250;

        booking.calculateTotal();
    }
}
