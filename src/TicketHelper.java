import java.util.Map;

public class TicketHelper {
    public static void printAllTickets(Map<Integer, Ticket> tickets) {
        for (Ticket t : tickets.values()) {
         t.print();
        }
    }

    public static Ticket GetTicketFromList(Map<Integer, Ticket> tickets){
        TicketHelper.printAllTickets(tickets);
        IO.print("Eingabe: ");
        int input = IO.inputInt();
        Ticket ticket = tickets.get(input);
        return ticket;
    }
}