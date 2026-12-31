package si.fri.prpo.naslovi.storitve;

public class NeveljavenVnosException extends RuntimeException {

    private final String kazalec;

    public NeveljavenVnosException(String kazalec, String sporocilo) {
        super(sporocilo);
        this.kazalec = kazalec;
    }

    public String kazalec() {
        return kazalec;
    }

}
