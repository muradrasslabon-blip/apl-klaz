package androidx.compose.ui.node;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e1 {
    public final /* synthetic */ int a;

    public static final int a(int i, long j) {
        int i2 = b2.b;
        return ((int) (j >> (i * 15))) & 32767;
    }

    public static long c(int i, int i2, int i3, int i4) {
        return (((long) (i2 & 32767)) << 15) | ((long) (i & 32767)) | (((long) (i3 & 32767)) << 30) | (((long) (i4 & 32767)) << 45) | Long.MIN_VALUE;
    }

    public int b() {
        switch (this.a) {
            case 0:
                return 16;
            default:
                return 8;
        }
    }
}
