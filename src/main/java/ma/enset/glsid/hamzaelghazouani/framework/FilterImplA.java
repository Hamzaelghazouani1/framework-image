package ma.enset.glsid.hamzaelghazouani.framework;

public class FilterImplA implements IFilter {
    @Override
    public int[] filter(int[] data) {
        System.out.println("Applying Filter A (Standard)");
        int[] result = new int[data.length];
        for (int i = 0; i < data.length; i++) {
            result[i] = data[i] + 1; // Example operation
        }
        return result;
    }
}
