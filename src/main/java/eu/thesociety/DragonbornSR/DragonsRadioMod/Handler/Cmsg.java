package eu.thesociety.DragonbornSR.DragonsRadioMod.Handler;

public class Cmsg {

    private static String pre = "[Dragon's Radio Mod]";
    private static String name = "Dragon's Radio Mod";

    public static void writeline(String message) {
        System.out.println(pre + " " + message);
    }

    public static void writeError(Exception e) {
        System.out.println(pre + " *** Error caught by " + name + " ***");
        System.out.println(e);
        System.out.println(pre + " *** End of Exception caught by " + name + " ***");
        System.out.println(pre + " Please Report this error to DragonbornSR! (info@thesociety.eu)");
    }
}
