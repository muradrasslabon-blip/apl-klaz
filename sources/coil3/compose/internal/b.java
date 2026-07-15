package coil3.compose.internal;

import coil3.m;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final Object a;
    public final coil3.compose.b b;
    public final m c;

    public b(Object obj, coil3.compose.b bVar, m mVar) {
        this.a = obj;
        this.b = bVar;
        this.c = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        coil3.compose.b bVar2 = bVar.b;
        coil3.compose.b bVar3 = this.b;
        return n.d(bVar3, bVar2) && bVar3.a(this.a, bVar.a) && n.d(this.c, bVar.c);
    }

    public final int hashCode() {
        coil3.compose.b bVar = this.b;
        return this.c.hashCode() + ((bVar.b(this.a) + (bVar.hashCode() * 31)) * 31);
    }
}
