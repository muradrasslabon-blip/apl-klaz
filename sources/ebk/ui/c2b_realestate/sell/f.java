package ebk.ui.c2b_realestate.sell;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class f {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ebk.ui.c2b_realestate.sell.state.b.values().length];
        try {
            iArr[ebk.ui.c2b_realestate.sell.state.b.LocationSearch.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ebk.ui.c2b_realestate.sell.state.b.AddressInput.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ebk.ui.c2b_realestate.sell.state.b.NotSupported.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ebk.ui.c2b_realestate.sell.state.b.Success.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
