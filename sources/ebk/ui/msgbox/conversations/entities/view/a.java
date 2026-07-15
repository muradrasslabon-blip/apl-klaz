package ebk.ui.msgbox.conversations.entities.view;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import androidx.room.coroutines.f;
import com.adyen.checkout.components.core.internal.data.model.i;
import ebk.design.compose.components.icons.KdsIconography;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements c {
    public final String a;
    public final String b;
    public final String c;
    public final KdsIconography.DrawableRes d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final String h;
    public final String i;
    public final boolean j;
    public final int k;
    public final String l;
    public final String m;
    public final String n;
    public final boolean o;
    public final boolean p;

    public a(String str, String str2, String str3, KdsIconography.DrawableRes drawableRes, boolean z, boolean z2, String str4, String str5, String str6, boolean z3, int i, String str7, String str8, String str9, boolean z4, boolean z5) {
        i.t(str, str4, str5, str9);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = drawableRes;
        this.e = z;
        this.f = z2;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = z3;
        this.k = i;
        this.l = str7;
        this.m = str8;
        this.n = str9;
        this.o = z4;
        this.p = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return n.d(this.a, aVar.a) && this.b.equals(aVar.b) && this.c.equals(aVar.c) && n.d(this.d, aVar.d) && this.e == aVar.e && this.f == aVar.f && n.d(this.g, aVar.g) && n.d(this.h, aVar.h) && this.i.equals(aVar.i) && this.j == aVar.j && this.k == aVar.k && this.l.equals(aVar.l) && this.m.equals(aVar.m) && n.d(this.n, aVar.n) && this.o == aVar.o && this.p == aVar.p;
    }

    @Override // ebk.ui.msgbox.conversations.entities.view.c
    public final String getId() {
        return this.a;
    }

    public final int hashCode() {
        int iC = g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        KdsIconography.DrawableRes drawableRes = this.d;
        return Boolean.hashCode(this.p) + s.e(g1.c(g1.c(g1.c(s.c(this.k, s.e(g1.c(g1.c(g1.c(s.e(s.e((iC + (drawableRes == null ? 0 : Integer.hashCode(drawableRes.a))) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31), 31, this.l), 31, this.m), 31, this.n), 31, this.o);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("ConversationItem(id=", this.a, ", imageUrl=", this.b, ", statusText=");
        sbW.append(this.c);
        sbW.append(", statusOverlay=");
        sbW.append(this.d);
        sbW.append(", selectionMode=");
        i.C(sbW, this.e, ", isSelected=", this.f, ", username=");
        androidx.compose.material.c.A(sbW, this.g, ", title=", this.h, ", timestamp=");
        f.z(this.i, ", isUnread=", ", unreadCount=", sbW, this.j);
        i.w(sbW, this.k, ", actionPrefix=", this.l, ", messagePrefix=");
        androidx.compose.material.c.A(sbW, this.m, ", mostRecentMessage=", this.n, ", showRateButton=");
        return com.google.android.exoplayer2.metadata.icy.b.p(sbW, this.o, ", showRateTransactionButton=", this.p, ")");
    }
}
