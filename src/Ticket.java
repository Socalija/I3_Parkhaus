import jdk.jshell.execution.LocalExecutionControl;

import java.time.Duration;
import java.time.LocalDateTime;

public class Ticket {
    private int Id;
    private static int lastId = 0;
    private LocalDateTime Einfahrtszeit;
    private LocalDateTime Zahlungszeit;
    private final double PreisProMinute = 1;
    private final int Karenzzeit = 20;

    public Ticket() {
        lastId++;
        this.Id = lastId;
        this.Einfahrtszeit = LocalDateTime.now();
    }

    public int getId() {
        return Id;
    }

    public LocalDateTime getEinfahrtszeit() {
        return Einfahrtszeit;
    }

    public LocalDateTime getZahlungszeit() {
        return Zahlungszeit;
    }

    public double getPreisProMinute() {
        return PreisProMinute;
    }

    public int getKarenzzeit() {
        return Karenzzeit;
    }

    public double getPreis() {
        Duration duration = Duration.between((Zahlungszeit==null? Einfahrtszeit:Zahlungszeit),LocalDateTime.now());
        long seconds = duration.toSeconds();
        return PreisProMinute * (seconds - Karenzzeit);

    }

    public void setZahlunszeit(LocalDateTime zeit) {
        this.Zahlungszeit = zeit;

    }

    public void print(){
        IO.print(this.getId() + ". " + this.getEinfahrtszeit() + ". " + this.getZahlungszeit());
    }
}
