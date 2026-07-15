package androidx.constraintlayout.compose;

import androidx.compose.ui.layout.g0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements g0 {
    public final e a;
    public final Function1 b;
    public final Object c;

    public i(e eVar, Function1 function1) {
        this.a = eVar;
        this.b = function1;
        this.c = eVar.c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.n.d(this.a.c, iVar.a.c) && this.b == iVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.c.hashCode() * 31);
    }

    @Override // androidx.compose.ui.layout.g0
    public final Object k0() {
        return this.c;
    }
}
