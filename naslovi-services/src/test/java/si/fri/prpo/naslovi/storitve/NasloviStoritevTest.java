package si.fri.prpo.naslovi.storitve;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class NasloviStoritevTest {

    private static final Pravokotnik CENTER = new Pravokotnik(46.21, 15.39, 46.22, 15.40);

    private final InMemoryNasloviDao dao = new InMemoryNasloviDao();
    private final NasloviStoritev storitev = new NasloviStoritev(dao);

    @BeforeEach
    void napolni() {
        dao.zamenjajObcino("Šentjur", List.of(
                naslov("1", 46.215), naslov("2", 46.216), naslov("3", 46.217), naslov("zunaj", 46.300)));
    }

    @Test
    void beriPoStranehDoKonca() {
        Stran<HisnaStevilka> prva = storitev.vPravokotniku(CENTER, null, 2);
        assertEquals(List.of("1", "2"), idji(prva));
        assertEquals("2", prva.next());

        Stran<HisnaStevilka> druga = storitev.vPravokotniku(CENTER, prva.next(), 2);
        assertEquals(List.of("3"), idji(druga));
        assertNull(druga.next());
    }

    @Test
    void polnaZadnjaStranNimaNaslednje() {
        assertNull(storitev.vPravokotniku(CENTER, null, 3).next());
    }

    @Test
    void najdeNaslovPoId() {
        assertEquals("2", storitev.najdi("2").id());
        // poišči naslov "2" in preveri, da ima vrnjeni naslov id "2"
    }

    @Test
    void neznanNaslovVrzeIzjemo() {
        assertThrows(NiNajdenoException.class, () -> storitev.najdi("0"));
        // preveri, da iskanje naslova "0" vrže NiNajdenoException
    }

    private static List<String> idji(Stran<HisnaStevilka> stran) {
        return stran.items().stream().map(HisnaStevilka::id).toList();
    }

    private static HisnaStevilka naslov(String id, double lat) {
        return new HisnaStevilka(
                id, "s", "Šentjur", "Šentjur", null, 1, null, "3230", "Šentjur", lat, 15.395, List.of());
    }
}
