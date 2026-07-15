package androidx.camera.view;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class i {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[n.values().length];
        a = iArr;
        try {
            iArr[n.FIT_CENTER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[n.FILL_CENTER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[n.FIT_END.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[n.FILL_END.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[n.FIT_START.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[n.FILL_START.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
