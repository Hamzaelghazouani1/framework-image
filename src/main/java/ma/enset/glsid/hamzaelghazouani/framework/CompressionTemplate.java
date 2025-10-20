package ma.enset.glsid.hamzaelghazouani.framework;

public abstract class CompressionTemplate {
    // Template Method
    public int[] compresser(int[] data) {
        System.out.println("Starting Compression Process...");
        int[] step1 = step1(data);
        int[] step2 = step2(step1);
        System.out.println("Compression Completed.");
        return step2;
    }

    protected abstract int[] step1(int[] data);
    protected abstract int[] step2(int[] data);
}
