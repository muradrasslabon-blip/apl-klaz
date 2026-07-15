package ebk.ui.home.state;

import androidx.camera.camera2.pipe.g1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class u {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final ebk.ui.home.compose.multiplestartpages.n f;
    public final String g;
    public final List h;
    public final boolean i;
    public final b0 j;

    public u(String str, String str2, String str3, String str4, String str5, ebk.ui.home.compose.multiplestartpages.n nVar, String str6, List list, boolean z, b0 b0Var) {
        com.adyen.checkout.components.core.internal.data.model.i.u(str, str2, str3, str4, str5);
        str6.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = nVar;
        this.g = str6;
        this.h = list;
        this.i = z;
        this.j = b0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.jvm.internal.n.d(this.a, uVar.a) && kotlin.jvm.internal.n.d(this.b, uVar.b) && kotlin.jvm.internal.n.d(this.c, uVar.c) && kotlin.jvm.internal.n.d(this.d, uVar.d) && kotlin.jvm.internal.n.d(this.e, uVar.e) && this.f.equals(uVar.f) && kotlin.jvm.internal.n.d(this.g, uVar.g) && kotlin.jvm.internal.n.d(this.h, uVar.h) && this.i == uVar.i && kotlin.jvm.internal.n.d(this.j, uVar.j);
    }

    public final int hashCode() {
        int iE = androidx.appcompat.app.s.e(androidx.appcompat.app.s.d(g1.c((this.f.hashCode() + g1.c(g1.c(g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e)) * 31, 31, this.g), 31, this.h), 31, this.i);
        b0 b0Var = this.j;
        return iE + (b0Var == null ? 0 : b0Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = g1.w("HomePageBlockViewState(id=", this.a, ", title=", this.b, ", subtitle=");
        androidx.compose.material.c.A(sbW, this.c, ", link=", this.d, ", linkTitle=");
        sbW.append(this.e);
        sbW.append(", config=");
        sbW.append(this.f);
        sbW.append(", component=");
        androidx.room.coroutines.f.y(this.g, ", ads=", ", supportsAdvertising=", sbW, this.h);
        sbW.append(this.i);
        sbW.append(", categoryTakeoverAd=");
        sbW.append(this.j);
        sbW.append(")");
        return sbW.toString();
    }
}
