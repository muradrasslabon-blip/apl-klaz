package kotlinx.coroutines.flow;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class g1 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[kotlinx.coroutines.channels.a.values().length];
        try {
            iArr[kotlinx.coroutines.channels.a.SUSPEND.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[kotlinx.coroutines.channels.a.DROP_LATEST.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[kotlinx.coroutines.channels.a.DROP_OLDEST.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
