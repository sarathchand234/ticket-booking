package org.ticket.booking.entities;

import java.util.Date;

public class Ticket {

    private String ticket_id;
    private String user_id;
    private String source;
    private String destination;
    private Date dateOfTravel;
    private Train train;
    private int seatRow;
    private int seatCol;


    // constructors
    public Ticket(String ticket_id, String user_id, String source,
                  String destination, Date dateOfTravel,
                  Train train, int seatRow, int seatCol) {
        this.ticket_id = ticket_id;
        this.user_id = user_id;
        this.source = source;
        this.destination = destination;
        this.dateOfTravel = dateOfTravel;
        this.train = train;
        this.seatRow = seatRow;
        this.seatCol = seatCol;
    }


    public Ticket() {}

    // getters & setters
    public int getSeatRow() { return seatRow; }
    public int getSeatCol() { return seatCol; }

    public String getTicket_id() {
        return ticket_id;
    }

    public void setTicket_id(String ticket_id) {
        this.ticket_id = ticket_id;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    // 🔥 FIXED HERE
    public Date getDateOfTravel() {
        return dateOfTravel;
    }

    public void setDateOfTravel(Date dateOfTravel) {
        this.dateOfTravel = dateOfTravel;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public String getTicketInfo() {
        return String.format(
                "Ticket ID: %s belongs to user %s from %s to %s on %s",
                ticket_id, user_id, source, destination, dateOfTravel
        );
    }
}
