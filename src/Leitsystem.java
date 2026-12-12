import java.util.HashMap;
import java.util.Map;

public class Leitsystem {
    private static Leitsystem instance;
    Map<Integer, Ticket> tickets = new HashMap<>();
    private EinfahrtSchranke einfahrtSchranke;
    private AusfahrtSchranke ausfahrtSchranke;
    private Kasse kassen; // name

    private Leitsystem() throws Exception {
        init();
    }

    public static Leitsystem getInstance() throws Exception {
        if (instance==null){
                instance = new Leitsystem();
            }

        return instance;
    }

    private void init() throws Exception {
        IO.print("Leitsystem startet");
        einfahrtSchranke = new EinfahrtSchranke("einfahrt", tickets);
        ausfahrtSchranke = new AusfahrtSchranke("ausfahrt", tickets);
        kassen = new Kasse(tickets);
        showMenu();
    }

    private void printAllTicketsCaller(){
        TicketHelper.printAllTickets(tickets);

    }

    public void showMenu() throws Exception {
        Menu menu = new Menu();
        menu.add('1', "Einfahren", einfahrtSchranke::einfahren);
        menu.add('2', "Ausfahren", ausfahrtSchranke::ausfahren);
        menu.add('3', "Bezahlen", kassen::auswahl);
        menu.add('9', "Tickets ausgeben", this::printAllTicketsCaller);

        menu.print();
        char input = IO.inputChar();
        if(input == '0' ) {
            return;
        }
        Runnable methode = menu.getMethode(input);
        menu.ausfuehren(methode);
        showMenu();
    }

    public int bezahlen(Ticket ticket) {
        return 0;
    }



}
