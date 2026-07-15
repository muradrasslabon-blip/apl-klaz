package ebk.design.compose.components.snackbar;

import androidx.compose.material3.qa;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class i {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[qa.values().length];
        try {
            iArr[qa.StartToEnd.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[qa.EndToStart.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[qa.Settled.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
