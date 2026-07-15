package androidx.camera.camera2.pipe;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final List b = kotlin.collections.w.h(new d(0), new d(1), new d(6), new d(5), new d(2), new d(3), new d(8), new d(7));
    public final int a;

    public /* synthetic */ d(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.a == ((d) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return androidx.appcompat.app.s.q("AwbMode(value=", this.a, ')');
    }
}
