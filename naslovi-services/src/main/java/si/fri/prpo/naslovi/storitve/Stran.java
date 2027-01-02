package si.fri.prpo.naslovi.storitve;

import java.util.List;

/** Del rezultata. next je id zadnjega zapisa ali null, če je to zadnja stran. */
public record Stran<T>(List<T> items, String next) {}