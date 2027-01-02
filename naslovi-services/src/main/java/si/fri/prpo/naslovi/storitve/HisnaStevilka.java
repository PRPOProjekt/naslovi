package si.fri.prpo.naslovi.storitve;
import java.util.List;

public record  HisnaStevilka(
    String id, 
    String stavbaId, 
    String obcina, 
    String naselje, 
    String ulica,
    int stevilka,
    String dodatek,
    String postnaStevilka,
    String posta,
    double lat,
    double lon,
    List<Integer> stanovanja
) {}
