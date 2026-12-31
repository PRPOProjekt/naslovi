package si.fri.prpo.naslovi.storitve;

/**
 * Iskalno okno na zemljevidu. Neveljavnega okna ni mogoče ustvariti.
 */
public record Pravokotnik(double minLat, double minLon, double maxLat, double maxLon) {

    public Pravokotnik {
        if (minLat >= maxLat) {
            throw new NeveljavenVnosException("#/minLat", "minLat mora biti manjši od maxLat");
        }

        if (minLon >= maxLon) {
            throw new NeveljavenVnosException("#/minLon", "minLon mora biti manjši od maxLon");
        }
    }
}
