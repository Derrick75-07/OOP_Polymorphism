package ie.atu.lab9;

import java.util.ArrayList;

public class DisplayService {
    public void displayAll(ArrayList<Printable> items) {
        for (Printable item : items) {
            System.out.println(item.getDisplayText());
        }
    }
}
