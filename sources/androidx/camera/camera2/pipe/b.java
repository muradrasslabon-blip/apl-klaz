package androidx.camera.camera2.pipe;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final List b = kotlin.collections.w.h(new b(0), new b(1), new b(2), new b(3), new b(4), new b(5));
    public final int a;

    public /* synthetic */ b(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.a == ((b) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return androidx.appcompat.app.s.q("AfMode(value=", this.a, ')');
    }
}
