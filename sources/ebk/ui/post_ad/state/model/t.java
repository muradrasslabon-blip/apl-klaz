package ebk.ui.post_ad.state.model;

import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class t {
    public static final s Companion = new s();
    public final boolean a;
    public final ebk.data.entities.responses.postAdBuyNowOptions.h b;
    public final boolean c;

    public /* synthetic */ t(int i, boolean z, ebk.data.entities.responses.postAdBuyNowOptions.h hVar, boolean z2) {
        if (7 != (i & 7)) {
            z0.j(i, 7, r.a.getDescriptor());
            throw null;
        }
        this.a = z;
        this.b = hVar;
        this.c = z2;
    }

    public static t a(t tVar, boolean z) {
        boolean z2 = tVar.a;
        ebk.data.entities.responses.postAdBuyNowOptions.h hVar = tVar.b;
        tVar.getClass();
        hVar.getClass();
        return new t(z2, hVar, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.a == tVar.a && kotlin.jvm.internal.n.d(this.b, tVar.b) && this.c == tVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostAdBuyNowState(isKycBannerVisible=");
        sb.append(this.a);
        sb.append(", oppTcText=");
        sb.append(this.b);
        sb.append(", showBuyNowSelectionMissingError=");
        return androidx.appcompat.app.s.y(sb, this.c, ")");
    }

    public t(boolean z, ebk.data.entities.responses.postAdBuyNowOptions.h hVar, boolean z2) {
        hVar.getClass();
        this.a = z;
        this.b = hVar;
        this.c = z2;
    }
}
