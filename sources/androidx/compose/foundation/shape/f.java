package androidx.compose.foundation.shape;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final e a;

    static {
        d dVar = new d(50.0f);
        a = new e(dVar, dVar, dVar, dVar);
    }

    public static final e a(float f) {
        b bVar = new b(f);
        return new e(bVar, bVar, bVar, bVar);
    }

    public static final e b(float f, float f2, float f3, float f4) {
        return new e(new b(f), new b(f2), new b(f3), new b(f4));
    }

    public static e c(float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        return b(f, f2, f3, f4);
    }
}
