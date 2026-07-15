package androidx.compose.foundation.text.selection;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z0 {
    public static final androidx.compose.animation.core.l a = new androidx.compose.animation.core.l(Float.NaN, Float.NaN);
    public static final androidx.compose.animation.core.t1 b = new androidx.compose.animation.core.t1(new androidx.compose.foundation.text.c0(18), new androidx.compose.foundation.text.c0(19));
    public static final long c;
    public static final androidx.compose.animation.core.t0 d;

    static {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.01f)) << 32) | (((long) Float.floatToRawIntBits(0.01f)) & 4294967295L);
        c = jFloatToRawIntBits;
        d = new androidx.compose.animation.core.t0(new androidx.compose.ui.geometry.b(jFloatToRawIntBits), 3);
    }
}
