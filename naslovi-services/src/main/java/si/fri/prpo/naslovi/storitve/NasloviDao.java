package si.fri.prpo.naslovi.storitve;

import java.util.List;
import java.util.Optional;

/** Vrata do shrambe naslovov. Storitev ne ve, ali je za njimi baza ali seznam v pomnilniku. */
public interface NasloviDao {

  /** Naslovi v pravokotniku z id, večjim od poId, urejeni po id. */
  List<HisnaStevilka> vPravokotniku(Pravokotnik pravokotnik, String poId, int najvec);

  Optional<HisnaStevilka> najdi(String id);

  void zamenjajObcino(String obcina, List<HisnaStevilka> nove);
}