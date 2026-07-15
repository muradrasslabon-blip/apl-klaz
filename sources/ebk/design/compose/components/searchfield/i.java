package ebk.design.compose.components.searchfield;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements k {
    public final a a;
    public final boolean b;

    public i() {
        a aVar = a.Auto;
        aVar.getClass();
        this.a = aVar;
        this.b = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.a == iVar.a && this.b == iVar.b;
    }

    public final int hashCode() {
        return s.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "Clear(visibility=" + this.a + ", keepFocusOnClear=" + this.b + ", contentDescription=null)";
    }
}
