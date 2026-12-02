package cn.paradisemc.hotbarmanager.utils;

import org.bukkit.ChatColor;

public class StringHelper {
    private static Class[] lllIll;
    private static String[] lllIlI;

    static {
        llIlIIl();
    }

    public static String parse(String var0) {
        return ChatColor.translateAlternateColorCodes('&', var0);
    }

    public static String removeColors(String var0) {
        String var1 = ChatColor.stripColor(var0);
        return var1.replace("&a", "")
                .replace("&b", "")
                .replace("&c", "")
                .replace("&d", "")
                .replace("&e", "")
                .replace("&f", "")
                .replace("&0", "")
                .replace("&1", "")
                .replace("&2", "")
                .replace("&3", "")
                .replace("&4", "")
                .replace("&5", "")
                .replace("&6", "")
                .replace("&7", "")
                .replace("&8", "")
                .replace("&9", "")
                .replace("&l", "")
                .replace("&o", "")
                .replace("&m", "")
                .replace("&n", "")
                .replace("&r", "");
    }

    private static void llIlIIl() {
        lllIlI = new String[3];
        lllIll = new Class[0];
    }
}
