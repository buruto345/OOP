package Problem5;

import java.util.ArrayList;
import java.util.List;

public class OfficeSystem {
    private ParkingTicket ticket;
    private List<ParkingTicket> ticketsList;

    public OfficeSystem(ParkingTicket ticket) {
        this.ticket = ticket;
        this.ticketsList = new ArrayList<>();
    }
    public List<ParkingTicket> getTicketsList() {
        return ticketsList;
    }

    public void setTicketsList(List<ParkingTicket> ticketsList) {
        this.ticketsList = ticketsList;
    }

    public void addTicket(ParkingTicket ticket) {
        ticketsList.add(ticket);
    }
    public void printlistTickets() {
        for (ParkingTicket ticket : ticketsList) {
            System.out.println(ticket);
        }
    }
    @Override
    public String toString() { 
            return("----- Parking Ticket -----") + "\n" +
            "Car Info: " + ticket.getParkedCar().toString()+ "\n" +
            "Parking Meter Info: " + ticket.getParkingMeter().toString()+ "\n" +
            "Issued by Officer: " + ticket.getPoliceOfficer().toString()+ "\n" +
            "Fine Amount: $" + ticket.calculateFine()+ "\n" +
            "Fine Status: " + ticket.getIsFinePaid();
    }


    public ParkingTicket getTicket() {
        return ticket;
    }
}