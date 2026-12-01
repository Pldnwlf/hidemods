package hidemods;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

// Versteckt alle Channels ausser minecraft:* und den Namespaces in config/hidemods.txt (einer pro Zeile).
public final class Filter {
	private static final List<String> ALLOW = load();

	private static List<String> load() {
		Path p = Path.of("config", "hidemods.txt");
		try {
			if (Files.notExists(p)) Files.writeString(p, "# erlaubte Namespaces (werden nicht versteckt), einer pro Zeile\nminecraft\nvoicechat\n");
			return Files.readAllLines(p).stream().map(String::trim).filter(s -> !s.isEmpty() && !s.startsWith("#")).toList();
		} catch (Exception e) {
			return List.of("minecraft", "voicechat");
		}
	}

	// fabric-* bleibt erlaubt: Vanilla-Clients mit Fabric-API-Defaults von ExploitPreventer.
	public static boolean allowsMod(String mod) {
		return ALLOW.contains(mod) || mod.startsWith("fabric");
	}

	public static <T> Set<T> apply(Collection<T> channels) {
		Set<T> out = new LinkedHashSet<>();
		for (T id : channels) {
			String s = id.toString();
			if (ALLOW.contains(s.substring(0, Math.max(s.indexOf(':'), 0)))) out.add(id);
			else System.out.println("[hidemods] versteckt: " + s);
		}
		return out;
	}
}
