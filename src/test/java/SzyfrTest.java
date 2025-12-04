import org.example.Szyfr;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SzyfrTest {

    @Test
    public void testSzyfrowanieDodatniKlucz() {
        Szyfr szyfr = new Szyfr("abc xyz", 3);
        String wynik = szyfr.encrypt();
        Assertions.assertEquals("def abc", wynik);
    }

    @Test
    public void testSzyfrowanieUjemnyKlucz() {
        Szyfr szyfr = new Szyfr("abc xyz", -3);
        String wynik = szyfr.encrypt();
        Assertions.assertEquals("xyz uvw", wynik);
    }

    @Test
    public void testSzyfrowanieZero() {
        Szyfr szyfr = new Szyfr("abc xyz", 0);
        String wynik = szyfr.encrypt();
        Assertions.assertEquals("abc xyz", wynik);
    }

    @Test
    public void testSzyfrowanieWiekszyKlucz() {
        Szyfr szyfr = new Szyfr("abc xyz", 29); // 29 % 26 = 3
        String wynik = szyfr.encrypt();
        Assertions.assertEquals("def abc", wynik);
    }

    @Test
    public void testSpacjePozostaja() {
        Szyfr szyfr = new Szyfr("a b c", 1);
        String wynik = szyfr.encrypt();
        Assertions.assertEquals("b c d", wynik);
    }
}
