package ebk.ui.ad_list;

import androidx.appcompat.app.s;
import androidx.room.coroutines.f;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import de.kleinanzeigen.imagepicker.editor.composables.i;
import ebk.data.entities.models.ad.k9;
import ebk.data.entities.models.ad.r5;
import ebk.data.entities.models.ad.search_histogram.AdsSearchHistogram;
import ebk.data.entities.models.f2;
import java.util.List;
import java.util.Map;
import kotlin.collections.g0;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final boolean j;
    public final Map k;
    public final String l;
    public final boolean m;
    public final List n;
    public final k9 o;
    public final AdsSearchHistogram p;
    public final ebk.data.entities.models.ad.search_options.a q;
    public final r5 r;

    public c(List list, r5 r5Var, int i, int i2, f2 f2Var, String str, String str2, boolean z, Map map, String str3, List list2, k9 k9Var, AdsSearchHistogram adsSearchHistogram, ebk.data.entities.models.ad.search_options.a aVar, int i3) {
        r5 r5Var2 = (i3 & 2) != 0 ? null : r5Var;
        String str4 = (i3 & 32) != 0 ? null : str;
        String str5 = (i3 & 64) != 0 ? null : str2;
        boolean z2 = (i3 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? false : z;
        Map map2 = (i3 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? null : map;
        String str6 = (i3 & 512) != 0 ? null : str3;
        List list3 = (i3 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? g0.a : list2;
        k9 k9Var2 = (i3 & APSEvent.EXCEPTION_LOG_SIZE) != 0 ? null : k9Var;
        AdsSearchHistogram adsSearchHistogram2 = (i3 & 4096) != 0 ? null : adsSearchHistogram;
        ebk.data.entities.models.ad.search_options.a aVar2 = (i3 & 8192) == 0 ? aVar : null;
        list.getClass();
        list3.getClass();
        int i4 = f2Var.a;
        String str7 = f2Var.d;
        String str8 = f2Var.e;
        String str9 = f2Var.f;
        boolean z3 = f2Var.b;
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i4;
        this.e = str7;
        this.f = str8;
        this.g = str9;
        this.h = str4;
        this.i = str5;
        this.j = z2;
        this.k = map2;
        this.l = str6;
        this.m = z3;
        this.n = list3;
        this.o = k9Var2;
        this.p = adsSearchHistogram2;
        this.q = aVar2;
        this.r = r5Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return n.d(this.a, cVar.a) && this.b == cVar.b && this.c == cVar.c && this.d == cVar.d && n.d(this.e, cVar.e) && n.d(this.f, cVar.f) && n.d(this.g, cVar.g) && n.d(this.h, cVar.h) && n.d(this.i, cVar.i) && this.j == cVar.j && n.d(this.k, cVar.k) && n.d(this.l, cVar.l) && this.m == cVar.m && this.n.equals(cVar.n) && n.d(this.o, cVar.o) && n.d(this.p, cVar.p) && n.d(this.q, cVar.q) && this.r == cVar.r;
    }

    public final int hashCode() {
        int iC = s.c(this.d, s.c(this.c, s.c(this.b, this.a.hashCode() * 31, 31), 31), 31);
        String str = this.e;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        int iE = s.e((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.j);
        Map map = this.k;
        int iHashCode5 = (iE + (map == null ? 0 : map.hashCode())) * 31;
        String str6 = this.l;
        int iD = s.d(s.e((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.m), 31, this.n);
        k9 k9Var = this.o;
        int iHashCode6 = (iD + (k9Var == null ? 0 : k9Var.hashCode())) * 31;
        AdsSearchHistogram adsSearchHistogram = this.p;
        int iHashCode7 = (iHashCode6 + (adsSearchHistogram == null ? 0 : adsSearchHistogram.hashCode())) * 31;
        ebk.data.entities.models.ad.search_options.a aVar = this.q;
        int iHashCode8 = (iHashCode7 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        r5 r5Var = this.r;
        return iHashCode8 + (r5Var != null ? r5Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PagedResult(ads=");
        sb.append(this.a);
        sb.append(", pageIndex=");
        sb.append(this.b);
        sb.append(", pageSize=");
        androidx.compose.material.c.v(sb, this.c, ", totalSize=", this.d, ", nextUrl=");
        androidx.compose.material.c.A(sb, this.e, ", publicWebsiteUrl=", this.f, ", canonicalPublicWebsiteUrl=");
        androidx.compose.material.c.A(sb, this.g, ", srpTitle=", this.h, ", dominantCategory=");
        f.z(this.i, ", isSearchOverriddenBySemanticSearch=", ", dfpParams=", sb, this.j);
        sb.append(this.k);
        sb.append(", correlationId=");
        sb.append(this.l);
        sb.append(", isTotalSizeExactNumber=");
        i.z(sb, this.m, ", sortOptions=", this.n, ", zsrpEnrichment=");
        sb.append(this.o);
        sb.append(", adsSearchHistogram=");
        sb.append(this.p);
        sb.append(", adsSearchOptions=");
        sb.append(this.q);
        sb.append(", pageLayout=");
        sb.append(this.r);
        sb.append(")");
        return sb.toString();
    }
}
