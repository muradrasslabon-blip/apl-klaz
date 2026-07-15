package androidx.camera.core;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class u1 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[androidx.camera.core.impl.stabilization.b.values().length];
        a = iArr;
        try {
            iArr[androidx.camera.core.impl.stabilization.b.UNSPECIFIED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[androidx.camera.core.impl.stabilization.b.OFF.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[androidx.camera.core.impl.stabilization.b.ON.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[androidx.camera.core.impl.stabilization.b.PREVIEW.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
