package ma.enset.glsid.hamzaelghazouani.framework;

public class ImplNonStandard {
    public int[] appliquerFiltre(String filterName, int[] data) {
        System.out.println("Applying Non-Standard Filter: " + filterName);
        int[] result = new int[data.length];
        for (int i = 0; i < data.length; i++) {
            result[i] = data[i] * data[i]; // Example operation (Squaring)
        }
        return result;
    }
}
