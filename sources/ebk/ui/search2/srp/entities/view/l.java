package ebk.ui.search2.srp.entities.view;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends s {
    public final e b;
    public final ebk.ui.search2.srp.entities.d c;
    public final String d;
    public final String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(e eVar, ebk.ui.search2.srp.entities.d dVar, String str) {
        super(false);
        eVar.getClass();
        str.getClass();
        this.b = eVar;
        this.c = dVar;
        this.d = "";
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.n.d(this.b, lVar.b) && this.c.equals(lVar.c) && this.d.equals(lVar.d) && this.e.equals(lVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + g1.c((this.c.hashCode() + (this.b.hashCode() * 31)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrganicAd(ad=");
        sb.append(this.b);
        sb.append(", uiConfig=");
        sb.append(this.c);
        sb.append(", positionForDebug=");
        return androidx.compose.material.c.l(sb, this.d, ", contentDescription=", this.e, ")");
    }
}
