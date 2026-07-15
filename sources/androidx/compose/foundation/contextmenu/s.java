package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.b1;
import androidx.compose.runtime.o2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s {
    public final b1 a = androidx.compose.runtime.s.I(p.a);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s) {
            return kotlin.jvm.internal.n.d((r) ((o2) ((s) obj).a).getValue(), (r) ((o2) this.a).getValue());
        }
        return false;
    }

    public final int hashCode() {
        return ((r) ((o2) this.a).getValue()).hashCode();
    }

    public final String toString() {
        return "ContextMenuState(status=" + ((r) ((o2) this.a).getValue()) + ')';
    }
}
