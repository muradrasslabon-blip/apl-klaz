package androidx.compose.foundation.gestures.snapping;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final l b = new l(0);
    public static final l c = new l(1);
    public final /* synthetic */ int a;

    public /* synthetic */ l(int i) {
        this.a = i;
    }

    public final int a(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                return (((i - i3) - i4) / 2) - (i2 / 2);
            default:
                return 0;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "Center";
            default:
                return "Start";
        }
    }
}
