package androidx.compose.foundation.text.input.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s0 implements l {
    public static final s0 a = new s0();

    @Override // androidx.compose.foundation.text.input.internal.l
    public final int a(int i, int i2) {
        if (i2 == 10) {
            return 32;
        }
        if (i2 == 13) {
            return 65279;
        }
        return i2;
    }

    public final String toString() {
        return "SingleLineCodepointTransformation";
    }
}
