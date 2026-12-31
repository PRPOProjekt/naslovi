package si.fri.prpo.naslovi.storitve;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class PravokotnikTest {

  @Test
  void veljavenPravokotnikSeUstvari() {
    var okno = new Pravokotnik(46.21, 15.39, 46.22, 15.40);

    assertEquals(46.21, okno.minLat());
    assertEquals(15.40, okno.maxLon());
  }

  @Test
  void zamenjaniSiriniNistaVeljavni() {
    var napaka = assertThrows(NeveljavenVnosException.class,
        () -> new Pravokotnik(46.22, 15.39, 46.21, 15.40));

    assertEquals("#/minLat", napaka.kazalec());
  }

  @Test
  void enakiSiriniNistaVeljavni() {
    var napaka = assertThrows(NeveljavenVnosException.class,
        () -> new Pravokotnik(46.21, 15.39, 46.21, 15.40));

    assertEquals("#/minLat", napaka.kazalec());
  }

  @Test
  void zamenjaniDolziniNistaVeljavni() {
    var napaka = assertThrows(NeveljavenVnosException.class,
        () -> new Pravokotnik(46.21, 15.40, 46.22, 15.39));

    assertEquals("#/minLon", napaka.kazalec());
  }

  @Test
  void enakiDolziniNistaVeljavni() {
    var napaka = assertThrows(NeveljavenVnosException.class,
        () -> new Pravokotnik(46.21, 15.40, 46.22, 15.40));

    assertEquals("#/minLon", napaka.kazalec());
  }
}