package androidx.camera.camera2.pipe;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {
    public static final List b = kotlin.collections.w.h(new i0(0), new i0(1), new i0(2));
    public final int a;

    public /* synthetic */ i0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i0) {
            return this.a == ((i0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return androidx.appcompat.app.s.q("FlashMode(value=", this.a, ')');
    }
}
