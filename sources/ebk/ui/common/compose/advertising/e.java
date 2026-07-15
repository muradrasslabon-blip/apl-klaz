package ebk.ui.common.compose.advertising;

import ebk.ui.search2.srp.entities.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class e {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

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
            iArr2[n.LIST_VIEW.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[n.GRID_VIEW.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[n.WIDE_VIEW.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
        int[] iArr3 = new int[c.values().length];
        try {
            iArr3[c.COLLECTION_AD.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[c.CATTO.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[c.GRID_SQUARE.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[c.GRID_VERTICAL.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[c.WIDE.ordinal()] = 5;
        } catch (NoSuchFieldError unused10) {
        }
        c = iArr3;
    }
}
