package androidx.camera.camera2.pipe;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final List b = kotlin.collections.w.h(new a(0), new a(1), new a(2), new a(3), new a(4), new a(5), new a(6));
    public final int a;

    public /* synthetic */ a(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.a == ((a) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return androidx.appcompat.app.s.q("AeMode(value=", this.a, ')');
    }
}
