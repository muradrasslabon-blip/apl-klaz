package androidx.compose.foundation.lazy.layout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final int a;
    public final int b;
    public final t c;

    public g(int i, int i2, t tVar) {
        this.a = i;
        this.b = i2;
        this.c = tVar;
        if (i < 0) {
            androidx.compose.foundation.internal.a.a("startIndex should be >= 0");
        }
        if (i2 > 0) {
            return;
        }
        androidx.compose.foundation.internal.a.a("size should be > 0");
    }
}
