package androidx.camera.camera2.pipe;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 {
    public final long a;

    public static String a(long j) {
        return androidx.appcompat.app.s.o(j, "Frame-");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k0) {
            return this.a == ((k0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return a(this.a);
    }
}
