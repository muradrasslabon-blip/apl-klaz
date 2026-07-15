package ebk.ui.post_ad.state.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final boolean a;
    public final g b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public /* synthetic */ a(boolean z, int i) {
        this((i & 1) != 0 ? false : z, d.a, false, false, false);
    }

    public static a a(a aVar, g gVar, boolean z, boolean z2, boolean z3, int i) {
        g gVar2 = gVar;
        boolean z4 = aVar.a;
        if ((i & 2) != 0) {
            gVar2 = aVar.b;
        }
        if ((i & 4) != 0) {
            z = aVar.c;
        }
        if ((i & 8) != 0) {
            z2 = aVar.d;
        }
        if ((i & 16) != 0) {
            z3 = aVar.e;
        }
        boolean z5 = z3;
        gVar2.getClass();
        boolean z6 = z2;
        return new a(z4, gVar2, z, z6, z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && kotlin.jvm.internal.n.d(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + androidx.appcompat.app.s.e(androidx.appcompat.app.s.e((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostAdAISuggestionsState(isFeatureAvailable=");
        sb.append(this.a);
        sb.append(", requestState=");
        sb.append(this.b);
        sb.append(", aiSelectedCategory=");
        com.adyen.checkout.components.core.internal.data.model.i.C(sb, this.c, ", showCompletionBanner=", this.d, ", showRatingBanner=");
        return androidx.appcompat.app.s.y(sb, this.e, ")");
    }

    public a(boolean z, g gVar, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = gVar;
        this.c = z2;
        this.d = z3;
        this.e = z4;
    }
}
