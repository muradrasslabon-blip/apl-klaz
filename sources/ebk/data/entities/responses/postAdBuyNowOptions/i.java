package ebk.data.entities.responses.postAdBuyNowOptions;

import androidx.appcompat.app.s;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i {
    public static final b Companion = new b();
    public final boolean a;
    public final boolean b;
    public final h c;
    public final h d;
    public final boolean e;

    public /* synthetic */ i(int i, boolean z, boolean z2, h hVar, h hVar2, boolean z3) {
        if ((i & 1) == 0) {
            this.a = false;
        } else {
            this.a = z;
        }
        if ((i & 2) == 0) {
            this.b = false;
        } else {
            this.b = z2;
        }
        if ((i & 4) == 0) {
            this.c = new h();
        } else {
            this.c = hVar;
        }
        if ((i & 8) == 0) {
            this.d = new h();
        } else {
            this.d = hVar2;
        }
        if ((i & 16) == 0) {
            this.e = false;
        } else {
            this.e = z3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.a == iVar.a && this.b == iVar.b && n.d(this.c, iVar.c) && n.d(this.d, iVar.d) && this.e == iVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + ((this.c.hashCode() + s.e(Boolean.hashCode(this.a) * 31, 31, this.b)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM = com.adyen.checkout.components.core.internal.data.model.i.m("PostAdBuyNowOptionsResponse(available=", ", kycIntroVisible=", ", oppTcText=", this.a, this.b);
        sbM.append(this.c);
        sbM.append(", oppTcTextShort=");
        sbM.append(this.d);
        sbM.append(", shouldSelectBuyNow=");
        return s.y(sbM, this.e, ")");
    }

    public i() {
        h hVar = new h();
        h hVar2 = new h();
        this.a = false;
        this.b = false;
        this.c = hVar;
        this.d = hVar2;
        this.e = false;
    }
}
