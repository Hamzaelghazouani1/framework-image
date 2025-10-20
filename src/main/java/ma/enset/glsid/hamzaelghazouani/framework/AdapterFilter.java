package ma.enset.glsid.hamzaelghazouani.framework;

public class AdapterFilter implements IFilter {
    private ImplNonStandard implNonStandard;

    public AdapterFilter() {
        this.implNonStandard = new ImplNonStandard();
    }

    @Override
    public int[] filter(int[] data) {
        System.out.println("Using Adapter to call NonStandard Filter");
        return implNonStandard.appliquerFiltre("DefaultFilter", data);
    }
}
