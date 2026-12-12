import java.time.LocalDateTime;
import java.util.Map;

public class Kasse {
//    protected enum status {
//        erwartetBezahlung,
//
//    }
protected Map<Integer, Ticket> tickets;

    public Kasse(Map<Integer, Ticket> tickets) {
        this.tickets = tickets;
        init();
    }

    private void init() {
        IO.print("Kasse startet");
    }

    public int bezahlen(Ticket ticket) {
        IO.print("Bezahlen");
        double preis = ticket.getPreis();
        IO.print("Preis zu bezahlen: " + (preis <= 0 ? 0: preis));
        ticket.setZahlunszeit(LocalDateTime.now());
        return 0;
    }

    public void auswahl(){
        Ticket ticket = TicketHelper.GetTicketFromList(tickets);
        bezahlen(ticket);
    }
}
