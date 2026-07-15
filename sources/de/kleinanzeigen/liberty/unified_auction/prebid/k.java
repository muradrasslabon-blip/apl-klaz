package de.kleinanzeigen.liberty.unified_auction.prebid;

import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class k {
    public static final j Companion = new j();
    public final String a;
    public final String b;

    public /* synthetic */ k(int i, String str, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return n.d(this.a, kVar.a) && n.d(this.b, kVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.compose.material.c.i("PrebidTargeting(domain=", this.a, ", storeUrl=", this.b, ")");
    }

    public k() {
        this.a = "kleinanzeigen.de";
        this.b = "https://play.google.com/store/apps/details?id=com.ebay.kleinanzeigen";
    }
}
