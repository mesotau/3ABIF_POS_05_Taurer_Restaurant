

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class TestRestaurant{
    
    @Test
    public void testGetStadt() {
        Restaurant r;
        r = new Restaurant("Wien Steirereck");

        assertEquals("Wien", r.getStadt());
    }

    @Test
    public void testGetRestaurantname() {
        Restaurant r;
        r = new Restaurant("Graz Landhauskeller");

        assertEquals("Landhauskeller", r.getRestaurant());
    }

    @Test
    public void testGetStadtOhneLeerzeichen() {
        Restaurant r;
        r = new Restaurant("WienSteirereck");

        assertEquals("UNKN",r.getStadt());
    }

    @Test
    public void testGetRestaurantnameOhneLeerzeichen() {
        Restaurant r;
        r = new Restaurant("GrazLandhauskeller");

        assertEquals("UNKN",r.getRestaurant());
    }
    
    // "Roma", -80, true
    @Test
    public void test_setSitzplaetze_unter(){
    
        Restaurant r;
        r = new Restaurant("Roma", -80, true);
        //Fehler
        assertEquals(0, r.getSitzplaetze());
    }
    
    // "Akropolis", 60, true
    @Test
    public void test_setSitzplaetze_okay(){
    
        Restaurant r;
        r = new Restaurant("Akropolis", 60, true);
        assertEquals(60, r.getSitzplaetze());
    }
    
    // "Steakhouse", 1100, false
    @Test
    public void test_setSitzplaetze_ueber(){
    
        Restaurant r;
        r = new Restaurant("Steakhouse", 1100, false);
        //Fehler
        assertEquals(0, r.getSitzplaetze());
    }
}