import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Menu {

    public class MenuItem {
        char id;
        String titel;
        Runnable methode;

    }

    Map<Character, MenuItem> menuItems = new HashMap<>();

    public void add(char id, String titel, Runnable methode) throws Exception {
        if (menuItems.containsKey(id)) {
            throw new Exception("ID Existiert schon");
        }
        MenuItem item = new MenuItem();
        item.id = id;
        item.titel = titel;
        item.methode = methode;
        menuItems.put(item.id, item);
    }

    public Runnable getMethode (char id) {
        MenuItem menuItem = menuItems.get(id);
        return menuItem.methode;
    }

    public void print() {
        IO.warten();
        IO.clear();
        IO.print("Menu");
        IO.print("====");
        for (MenuItem i : menuItems.values()) {
            IO.print(i.id + ". " + i.titel);
        }
        IO.print("0. Ende");
        IO.print("Eingabe: ");
    }

    public void ausfuehren(Runnable methode) {
        methode.run();
    }

}