package net.ucucraft.naturalresources;

import java.util.Locale;

/** Climate belts by heat, cold to hot, as in the worldgen's MapClimate. */
public enum Belt {
    POLAR, SUBARCTIC, BOREAL, COOL_TEMPERATE, TEMPERATE, WARM_TEMPERATE, SUBTROPICAL, TROPICAL;

    /** Computed once: Weather asks for it many times a tick through ClimateMap.column. */
    private final String key = name().toLowerCase(Locale.ROOT);

    public String key() {
        return key;
    }

    public String displayName() {
        return key().replace('_', ' ');
    }
}
