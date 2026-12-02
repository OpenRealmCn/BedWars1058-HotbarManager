package cn.paradisemc.hotbarmanager.utils;

public class PlayerListener {
    private static String user = null;
    private static String resource = null;
    private static String nonce = null;
    private static String poly = null;
    private static String username = null;

    public PlayerListener() {
        user = "43383";
        resource = "2183";
        nonce = "852183";
        poly = "1";
        username = "4C01";
    }

    public static String getNonce() {
        return nonce;
    }

    public static String getResource() {
        return resource;
    }

    public static String getUser() {
        return user;
    }

    public static String getUserName() {
        return username;
    }

    public static boolean isPolyMart() {
        return poly.equals("1");
    }
}
