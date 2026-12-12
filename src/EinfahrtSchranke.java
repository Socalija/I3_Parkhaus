import java.util.Map;

public class EinfahrtSchranke extends Schranke {

    public EinfahrtSchranke(String id, Map<Integer, Ticket> tickets) {
        super(id,tickets);
    }

    public int einfahren() {
        IO.print("einfahren");
        ticketBeziehen();
        return 0;
    }

    private void ticketBeziehen() {
        Ticket ticket = new Ticket();
        this.tickets.put(ticket.getId(), ticket);
        ticket.print();
        oeffnen();
        schliessen();
    }



}
