package ebk.data.entities.models.transaction_rating;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import ebk.data.entities.models.tab_content.f;
import java.util.List;
import kotlin.h;
import kotlin.j;
import kotlin.jvm.internal.n;
import kotlin.k;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@g
public final class c {
    public static final b Companion = new b();
    public static final h[] j;
    public final String a;
    public final List b;
    public final String c;
    public final String d;
    public final double e;
    public final List f;
    public final String g;
    public final String h;
    public final String i;

    static {
        k kVar = k.PUBLICATION;
        j = new h[]{null, j.e(kVar, new f(16)), null, null, null, j.e(kVar, new f(17)), null, null, null};
    }

    public c(String str, List list, String str2, double d, List list2, String str3, String str4, String str5) {
        str.getClass();
        list.getClass();
        str2.getClass();
        list2.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = list;
        this.c = str2;
        this.d = null;
        this.e = d;
        this.f = list2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return n.d(this.a, cVar.a) && n.d(this.b, cVar.b) && n.d(this.c, cVar.c) && n.d(this.d, cVar.d) && Double.compare(this.e, cVar.e) == 0 && n.d(this.f, cVar.f) && n.d(this.g, cVar.g) && n.d(this.h, cVar.h) && n.d(this.i, cVar.i);
    }

    public final int hashCode() {
        int iC = g1.c(s.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return this.i.hashCode() + g1.c(g1.c(s.d(androidx.compose.material.c.b((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sbQ = androidx.room.coroutines.f.q("UserTransactionBody(adId=", this.a, ", transactionRatingReasons=", ", fromUserId=", this.b);
        androidx.compose.material.c.A(sbQ, this.c, ", review=", this.d, ", rating=");
        sbQ.append(this.e);
        sbQ.append(", interactionRatingReasons=");
        sbQ.append(this.f);
        androidx.compose.material.c.A(sbQ, ", id=", this.g, ", toUserId=", this.h);
        return androidx.compose.material.c.k(sbQ, ", transactionId=", this.i, ")");
    }

    public /* synthetic */ c(int i, String str, List list, String str2, String str3, double d, List list2, String str4, String str5, String str6) {
        if (511 != (i & 511)) {
            z0.j(i, 511, a.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = list;
        this.c = str2;
        this.d = str3;
        this.e = d;
        this.f = list2;
        this.g = str4;
        this.h = str5;
        this.i = str6;
    }
}
