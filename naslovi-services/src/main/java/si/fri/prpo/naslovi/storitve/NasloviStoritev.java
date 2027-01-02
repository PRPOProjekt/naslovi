package si.fri.prpo.naslovi.storitve;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class NasloviStoritev {

    private final NasloviDao naslovi;

    @Inject
    public NasloviStoritev(NasloviDao naslovi) {
        this.naslovi = naslovi;
    }

    /**
     * Prebere en zapis več, kot ga vrne. Če obstaja, obstaja tudi naslednja
     * stran.
     */
    @Transactional
    public Stran<HisnaStevilka> vPravokotniku(Pravokotnik pravokotnik, String poId, int najvec) {
        List<HisnaStevilka> najdene = naslovi.vPravokotniku(pravokotnik, poId, najvec + 1);
        if (najdene.size() <= najvec) {
            return new Stran<>(najdene, null);
        }

        List<HisnaStevilka> stran = najdene.subList(0, najvec);
        return new Stran<>(stran, stran.getLast().id());
    }

    @Transactional
    public HisnaStevilka najdi(String id) {
        return naslovi.najdi(id).orElseThrow(() -> new NiNajdenoException("Naslova " + id + " ni"));
    }
}
