package si.fri.prpo.naslovi.storitve;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryNasloviDao implements NasloviDao {

  private final Map<String, HisnaStevilka> naslovi = new ConcurrentHashMap<>();

  @Override
  public List<HisnaStevilka> vPravokotniku(Pravokotnik p, String poId, int najvec) {
    return naslovi.values().stream()
        .filter(h -> h.lat() >= p.minLat() && h.lat() <= p.maxLat())
        .filter(h -> h.lon() >= p.minLon() && h.lon() <= p.maxLon())
        .filter(h -> poId == null || h.id().compareTo(poId) > 0)
        .sorted(Comparator.comparing(HisnaStevilka::id))
        .limit(najvec)
        .toList();
  }

  @Override
  public Optional<HisnaStevilka> najdi(String id) {
    return Optional.ofNullable(naslovi.get(id));
  }

  @Override
  public void zamenjajObcino(String obcina, List<HisnaStevilka> nove) {
    naslovi.values().removeIf(h -> h.obcina().equals(obcina));
    nove.forEach(h -> naslovi.put(h.id(), h));
  }
}