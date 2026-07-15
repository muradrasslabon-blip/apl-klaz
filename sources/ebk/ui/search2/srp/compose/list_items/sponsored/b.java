package ebk.ui.search2.srp.compose.list_items.sponsored;

import ebk.ui.search2.srp.entities.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[de.kleinanzeigen.liberty.model.f.values().length];
        try {
            iArr[de.kleinanzeigen.liberty.model.f.SRP_COLLECTION_AD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[de.kleinanzeigen.liberty.model.f.SRP_CATTO.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
        int[] iArr2 = new int[n.values().length];
        try {
            iArr2[n.GRID_VIEW.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[n.WIDE_VIEW.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}
