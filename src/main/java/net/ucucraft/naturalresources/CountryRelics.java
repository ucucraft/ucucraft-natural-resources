package net.ucucraft.naturalresources;

import java.lang.reflect.Method;
import org.bukkit.Bukkit;
import org.bukkit.Location;

/**
 * The kindred growth chance a country's Seed Reliquary sets in its claims, read from Countries
 * through its service without a build dependency. 0 without Countries, without the relic, or in
 * Countries builds before relics.
 */
final class CountryRelics {
    private static final String API = "com.ucucraft.countries.api.CountriesAPI";
    private static Object api;
    private static Method kindred;
    private static long retryAt;

    private CountryRelics() {}

    static double kindred(Location at) {
        try {
            if (api == null) {
                long now = System.currentTimeMillis();
                if (now < retryAt) return 0;
                retryAt = now + 60_000;
                for (Class<?> type : Bukkit.getServicesManager().getKnownServices()) {
                    if (type.getName().equals(API)) {
                        api = Bukkit.getServicesManager().load(type);
                        kindred = type.getMethod("kindredGrowth", Location.class);
                    }
                }
                if (api == null) return 0;
            }
            return Math.clamp(((Number) kindred.invoke(api, at)).doubleValue(), 0, 1);
        } catch (ReflectiveOperationException | RuntimeException e) {
            api = null;
            return 0;
        }
    }
}
