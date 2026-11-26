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
        
        assertEquals("Gartenstube", a.getName());
        assertEquals(110, a.getSitzplaetze());
        assertEquals(false, a.getVegetarisch());

        assertEquals("Am See", b.getName());
        assertEquals(28, b.getSitzplaetze());
        assertEquals(true, b.getVegetarisch());

        assertEquals("Donaukueche", c.getName());
        assertEquals(96, c.getSitzplaetze());
        assertEquals(true, c.getVegetarisch());

        assertEquals("Zum Adler", d.getName());
        assertEquals(68, d.getSitzplaetze());
        assertEquals(false, d.getVegetarisch());

        assertEquals("Donaukueche", e.getName());
        assertEquals(96, e.getSitzplaetze());
        assertEquals(true, e.getVegetarisch());
    }
}