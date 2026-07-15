package androidx.camera.view;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public enum n {
    FILL_START(0),
    FILL_CENTER(1),
    FILL_END(2),
    FIT_START(3),
    FIT_CENTER(4),
    FIT_END(5);

    private final int mId;

    n(int i) {
        this.mId = i;
    }

    public static n a(int i) {
        for (n nVar : values()) {
            if (nVar.mId == i) {
                return nVar;
            }
        }
        com.google.gson.internal.b.n(androidx.appcompat.app.s.l(i, "Unknown scale type id "));
        return null;
    }

    public final int b() {
        return this.mId;
    }
}
