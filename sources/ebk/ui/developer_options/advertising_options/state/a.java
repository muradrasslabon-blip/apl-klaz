package ebk.ui.developer_options.advertising_options.state;

import androidx.appcompat.app.s;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import de.kleinanzeigen.liberty.i;
import de.kleinanzeigen.liberty.j;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final i j;
    public final j k;

    public a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, i iVar, j jVar) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = z7;
        this.h = z8;
        this.i = z9;
        this.j = iVar;
        this.k = jVar;
    }

    public static a a(a aVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, i iVar, j jVar, int i) {
        if ((i & 1) != 0) {
            z = aVar.a;
        }
        boolean z10 = z;
        if ((i & 2) != 0) {
            z2 = aVar.b;
        }
        boolean z11 = z2;
        if ((i & 4) != 0) {
            z3 = aVar.c;
        }
        boolean z12 = z3;
        boolean z13 = (i & 8) != 0 ? aVar.d : z4;
        boolean z14 = (i & 16) != 0 ? aVar.e : z5;
        boolean z15 = (i & 32) != 0 ? aVar.f : z6;
        boolean z16 = (i & 64) != 0 ? aVar.g : z7;
        boolean z17 = (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? aVar.h : z8;
        boolean z18 = (i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? aVar.i : z9;
        i iVar2 = (i & 512) != 0 ? aVar.j : iVar;
        j jVar2 = (i & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? aVar.k : jVar;
        aVar.getClass();
        return new a(z10, z11, z12, z13, z14, z15, z16, z17, z18, iVar2, jVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f && this.g == aVar.g && this.h == aVar.h && this.i == aVar.i && this.j == aVar.j && this.k == aVar.k;
    }

    public final int hashCode() {
        int iE = s.e(s.e(s.e(s.e(s.e(s.e(s.e(s.e(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i);
        i iVar = this.j;
        int iHashCode = (iE + (iVar == null ? 0 : iVar.hashCode())) * 31;
        j jVar = this.k;
        return iHashCode + (jVar != null ? jVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = com.adyen.checkout.components.core.internal.data.model.i.m("DevOptionsAdvertisingModelState(useTestAdUnitId=", ", forceBackFill=", ", enableAmazonTestAds=", this.a, this.b);
        com.adyen.checkout.components.core.internal.data.model.i.C(sbM, this.c, ", enablePrebidTestAds=", this.d, ", forceUseLibertyReportingService=");
        com.adyen.checkout.components.core.internal.data.model.i.C(sbM, this.e, ", forceAdInspectorOnShake=", this.f, ", enableCriteoTest=");
        com.adyen.checkout.components.core.internal.data.model.i.C(sbM, this.g, ", enableMicrosoftClarityLogging=", this.h, ", forceConfiantBlocking=");
        sbM.append(this.i);
        sbM.append(", selectedLibertyEnvironment=");
        sbM.append(this.j);
        sbM.append(", selectedLibertyTestGroup=");
        sbM.append(this.k);
        sbM.append(")");
        return sbM.toString();
    }
}
