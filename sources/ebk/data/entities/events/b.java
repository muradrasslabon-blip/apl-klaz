package ebk.data.entities.events;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final c a;
    public final boolean b;
    public final boolean c;

    public b(c cVar, boolean z, boolean z2) {
        cVar.getClass();
        this.a = cVar;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b == bVar.b && this.c == bVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + s.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SavedSearchBackendOperationCompletedEvent(type=");
        sb.append(this.a);
        sb.append(", wasSuccess=");
        sb.append(this.b);
        sb.append(", newState=");
        return s.y(sb, this.c, ")");
    }
}
