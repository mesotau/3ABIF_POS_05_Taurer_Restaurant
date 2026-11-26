

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestObject{
    
    @Test
    public void testen(){
        
        Restaurant a, b, c, d, e;

        c = new Restaurant("Zur Linde", 42, true);
        e = new Restaurant("Am Markt", 60, false);
        b = c;
        b.setSitzplaetze(48);
        d = new Restaurant("Sonnenhof", 90, false);
        a = e;

        c = d;
        c.setSitzplaetze(96);
        e.setVegetarisch(false);
        a.setName("Zum Adler");

        d = b;
        d.setName("Wiesenstube");
        d.setVegetarisch(false);
        b = new Restaurant("Am See", 24, true);
        b.setSitzplaetze(28);

        e = c;
        e.setName("Donaukueche");
        a.setSitzplaetze(64);
        c.setVegetarisch(true);

        d = a;
        d.setSitzplaetze(68);
        a = new Restaurant("Zum Hirsch", 110, false);
        a.setName("Gartenstube");

        System.out.println(a);
        a.printRestaurant();
        System.out.println(b);
        b.printRestaurant();
        System.out.println(c);
        c.printRestaurant();
        System.out.println(d);
        d.printRestaurant();
        System.out.println(e);
        e.printRestaurant();
    }
}