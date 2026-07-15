package sh.calvin.reorderable;

import androidx.compose.foundation.gestures.l2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class n0 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[l2.values().length];
        try {
            iArr[l2.Vertical.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[l2.Horizontal.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
