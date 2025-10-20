package ma.enset.glsid.hamzaelghazouani.framework;

public class FilterImplB implements IFilter {
    @Override
    public int[] filter(int[] data) {
        System.out.println("Applying Filter B (Noise Removal)");
        int[] result = new int[data.length];
        for (int i = 0; i < data.length; i++) {
            result[i] = data[i] * 2; // Example operation
        }
        return result;
    }
}
