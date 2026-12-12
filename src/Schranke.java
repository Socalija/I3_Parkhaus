import java.util.Map;

public abstract class Schranke {

    public class SchrankenStatus{
        protected enum enumStatus {
            offen,
            geschlossen,
            oeffnend,
            schliessend,
            defekt
        }
        private enumStatus status = enumStatus.geschlossen;
        protected void setStatus(enumStatus status){
            this.status = status;
            IO.print(status.toString());
        }
    }

    protected String id;
    private SchrankenStatus status = new SchrankenStatus();
    protected Map<Integer, Ticket> tickets;

    public Schranke(String id, Map<Integer, Ticket> tickets) {
        this.id = id;
        this.tickets = tickets;

    }



    protected void oeffnen() {

        try {
            status.setStatus(SchrankenStatus.enumStatus.oeffnend);
            Thread.sleep(1000);
            status.setStatus(SchrankenStatus.enumStatus.offen);
        }
        catch (InterruptedException e){

        }
        }
    protected int schliessen() {

        try {
            Thread.sleep(5000);
            status.setStatus(SchrankenStatus.enumStatus.schliessend);
            Thread.sleep(1000);
            status.setStatus(SchrankenStatus.enumStatus.geschlossen);
        }
        catch (InterruptedException e){

        }
        return 0;
    }

}
