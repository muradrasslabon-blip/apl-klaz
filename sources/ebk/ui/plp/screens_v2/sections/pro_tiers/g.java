package ebk.ui.plp.screens_v2.sections.pro_tiers;

import androidx.appcompat.app.s;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final f a;
    public final f b;
    public final f c;
    public final f d;
    public final boolean e;

    public g(f fVar, f fVar2, f fVar3, f fVar4, boolean z) {
        fVar.getClass();
        fVar2.getClass();
        fVar3.getClass();
        fVar4.getClass();
        this.a = fVar;
        this.b = fVar2;
        this.c = fVar3;
        this.d = fVar4;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return n.d(this.a, gVar.a) && n.d(this.b, gVar.b) && n.d(this.c, gVar.c) && n.d(this.d, gVar.d) && this.e == gVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PLPV2ProTiersViewState(basicState=");
        sb.append(this.a);
        sb.append(", powerState=");
        sb.append(this.b);
        sb.append(", premiumState=");
        sb.append(this.c);
        sb.append(", trialState=");
        sb.append(this.d);
        sb.append(", showStandardPLPBookingButtons=");
        return s.y(sb, this.e, ")");
    }
}
