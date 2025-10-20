package ma.enset.glsid.hamzaelghazouani.framework;

public class ZipCompression extends CompressionTemplate {
    @Override
    protected int[] step1(int[] data) {
        System.out.println("Zip Compression Step 1: Pre-processing");
        // Dummy implementation
        return data; 
    }

    @Override
    protected int[] step2(int[] data) {
        System.out.println("Zip Compression Step 2: Zipping Data");
        // Dummy implementation simulating compression
        int[] compressed = new int[data.length / 2]; 
        for(int i=0; i<compressed.length; i++) {
            compressed[i] = data[i];
        }
        return compressed;
    }
}
