package ebk.ui.msgbox.payment.composables.model;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Date;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public final Date a;
    public final boolean b;
    public final String c;
    public final boolean d;
    public final f e;
    public final d f;
    public final c g;
    public final b h;
    public final h i;
    public final kotlinx.collections.immutable.b j;
    public final Boolean k;
    public final String l;

    public e(Date date, boolean z, String str, boolean z2, f fVar, d dVar, c cVar, b bVar, h hVar, kotlinx.collections.immutable.b bVar2, Boolean bool, String str2) {
        date.getClass();
        str.getClass();
        bVar2.getClass();
        str2.getClass();
        this.a = date;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.e = fVar;
        this.f = dVar;
        this.g = cVar;
        this.h = bVar;
        this.i = hVar;
        this.j = bVar2;
        this.k = bool;
        this.l = str2;
    }

    public static e a(e eVar, f fVar, d dVar, c cVar, b bVar, h hVar, int i) {
        Date date = eVar.a;
        boolean z = eVar.b;
        String str = eVar.c;
        boolean z2 = eVar.d;
        if ((i & 32) != 0) {
            dVar = eVar.f;
        }
        d dVar2 = dVar;
        c cVar2 = (i & 64) != 0 ? eVar.g : cVar;
        b bVar2 = (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? eVar.h : bVar;
        h hVar2 = (i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? eVar.i : hVar;
        kotlinx.collections.immutable.b bVar3 = eVar.j;
        Boolean bool = eVar.k;
        String str2 = eVar.l;
        date.getClass();
        str.getClass();
        bVar3.getClass();
        str2.getClass();
        return new e(date, z, str, z2, fVar, dVar2, cVar2, bVar2, hVar2, bVar3, bool, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return n.d(this.a, eVar.a) && this.b == eVar.b && n.d(this.c, eVar.c) && this.d == eVar.d && this.e.equals(eVar.e) && n.d(this.f, eVar.f) && n.d(this.g, eVar.g) && this.h.equals(eVar.h) && n.d(this.i, eVar.i) && n.d(this.j, eVar.j) && this.k.equals(eVar.k) && n.d(this.l, eVar.l);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + s.e(g1.c(s.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d)) * 31;
        d dVar = this.f;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        c cVar = this.g;
        int iHashCode3 = (this.h.hashCode() + ((iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31)) * 31;
        h hVar = this.i;
        return g1.c((this.k.hashCode() + com.google.android.exoplayer2.metadata.icy.b.f(this.j, (iHashCode3 + (hVar != null ? hVar.hashCode() : 0)) * 31, 31)) * 31, 31, this.l);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PaymentMessageViewState(sortByDate=");
        sb.append(this.a);
        sb.append(", active=");
        sb.append(this.b);
        sb.append(", shippingAddressAsString=");
        androidx.room.coroutines.f.z(this.c, ", labelGeneratingPossible=", ", titleState=", sb, this.d);
        sb.append(this.e);
        sb.append(", pricingState=");
        sb.append(this.f);
        sb.append(", headlineState=");
        sb.append(this.g);
        sb.append(", descriptionState=");
        sb.append(this.h);
        sb.append(", shippingInfoContainerState=");
        sb.append(this.i);
        sb.append(", actions=");
        sb.append(this.j);
        sb.append(", isBuyerOffer=");
        sb.append(this.k);
        sb.append(", paymentAndShippingMessageType=");
        sb.append(this.l);
        sb.append(", promotionState=null)");
        return sb.toString();
    }
}
