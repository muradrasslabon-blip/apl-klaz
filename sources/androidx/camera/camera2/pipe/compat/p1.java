package androidx.camera.camera2.pipe.compat;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class p1 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[androidx.camera.camera2.pipe.o.values().length];
        try {
            iArr[androidx.camera.camera2.pipe.o.AT_LEAST.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[androidx.camera.camera2.pipe.o.EXACT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
