import java.util.Map;

public class AusfahrtSchranke extends Schranke {

    public AusfahrtSchranke(String id, Map<Integer, Ticket> tickets) {
        super(id, tickets);
    }

    public int ausfahren() {
        Ticket ticket = TicketHelper.GetTicketFromList(tickets);
        double preis = ticket.getPreis();
        if (preis > 0) {
            IO.print ("Ausfahrt nicht moeglich");
            return -1;
        }
        oeffnen();
        tickets.remove(ticket.getId());
        schliessen();
        return 0;

    }
}
