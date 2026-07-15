package ebk.ui.my_ads;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import com.adyen.checkout.components.core.internal.data.model.i;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public final boolean A;
    public final String B;
    public final boolean C;
    public final String D;
    public final boolean E;
    public final int F;
    public final int G;
    public final int H;
    public final String I;
    public final boolean J;
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final String d;
    public final int e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final String y;
    public final List z;

    public h(boolean z, boolean z2, boolean z3, String str, int i, String str2, boolean z4, boolean z5, boolean z6, String str3, String str4, String str5, String str6, String str7, String str8, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String str9, List list, boolean z16, String str10, boolean z17, String str11, boolean z18, int i2, int i3, int i4, String str12, boolean z19) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = str;
        this.e = i;
        this.f = str2;
        this.g = z4;
        this.h = z5;
        this.i = z6;
        this.j = str3;
        this.k = str4;
        this.l = str5;
        this.m = str6;
        this.n = str7;
        this.o = str8;
        this.p = z7;
        this.q = z8;
        this.r = z9;
        this.s = z10;
        this.t = z11;
        this.u = z12;
        this.v = z13;
        this.w = z14;
        this.x = z15;
        this.y = str9;
        this.z = list;
        this.A = z16;
        this.B = str10;
        this.C = z17;
        this.D = str11;
        this.E = z18;
        this.F = i2;
        this.G = i3;
        this.H = i4;
        this.I = str12;
        this.J = z19;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.a == hVar.a && this.b == hVar.b && this.c == hVar.c && n.d(this.d, hVar.d) && this.e == hVar.e && this.f.equals(hVar.f) && this.g == hVar.g && this.h == hVar.h && this.i == hVar.i && this.j.equals(hVar.j) && this.k.equals(hVar.k) && this.l.equals(hVar.l) && this.m.equals(hVar.m) && this.n.equals(hVar.n) && this.o.equals(hVar.o) && this.p == hVar.p && this.q == hVar.q && this.r == hVar.r && this.s == hVar.s && this.t == hVar.t && this.u == hVar.u && this.v == hVar.v && this.w == hVar.w && this.x == hVar.x && this.y.equals(hVar.y) && this.z.equals(hVar.z) && this.A == hVar.A && this.B.equals(hVar.B) && this.C == hVar.C && this.D.equals(hVar.D) && this.E == hVar.E && this.F == hVar.F && this.G == hVar.G && this.H == hVar.H && this.I.equals(hVar.I) && this.J == hVar.J;
    }

    public final int hashCode() {
        int iE = s.e(s.e(s.e(s.e(Boolean.hashCode(false) * 31, 31, true), 31, this.a), 31, this.b), 961, this.c);
        String str = this.d;
        return Boolean.hashCode(this.J) + g1.c(s.c(this.H, s.c(this.G, s.c(this.F, s.e(g1.c(s.e(g1.c(s.e(s.d(g1.c(s.e(s.e(s.e(s.e(s.e(s.e(s.e(s.e(s.e(s.e(s.e(g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(s.e(s.e(s.e(g1.c(s.c(this.e, (iE + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r), 31, false), 31, this.s), 31, this.t), 31, this.u), 31, this.v), 31, this.w), 31, this.x), 31, false), 31, this.y), 31, this.z), 31, this.A), 31, this.B), 31, this.C), 31, this.D), 31, this.E), 31), 31), 31), 31, this.I);
    }

    public final String toString() {
        StringBuilder sbM = i.m("MyAdsUserProfileHeaderViewState(shouldShowDivider=false, hasBadgeRevealAnimation=true, hasNewBadgeOverlay=", ", isActivateBuyerProtectionContainerVisible=", ", isActivateBuyerProtectionNewBadgeVisible=", this.a, this.b);
        i.v(", resizedUrl=null, storeLogoUrl=", this.d, ", storeLogoSize=", sbM, this.c);
        i.w(sbM, this.e, ", textviewProProfileAdStatsText=", this.f, ", isTextviewProProfileAdStatsVisible=");
        i.C(sbM, this.g, ", isTextViewProPackageInfoVisible=", this.h, ", isTextViewRealestatePackageInfoVisible=");
        i.v(", textviewProPackageInfoText=", this.j, ", textviewRealestatePackageInfoText=", sbM, this.i);
        androidx.compose.material.c.A(sbM, this.k, ", textviewProfileNameText=", this.l, ", posterTypeText=");
        androidx.compose.material.c.A(sbM, this.m, ", userSinceDateText=", this.n, ", contactNameInitials=");
        androidx.room.coroutines.f.z(this.o, ", isLayoutProfileVisible=", ", isLayoutProfileProVisible=", sbM, this.p);
        i.C(sbM, this.q, ", isLayoutPaymentBannerKycPendingVisible=", this.r, ", isImageViewHeaderVisible=false, isImageViewProDotMenuVisible=");
        i.C(sbM, this.s, ", isImageViewPrivateDotMenuVisible=", this.t, ", isContTopAdMenuItemVisible=");
        i.C(sbM, this.u, ", isContHighlightedAdMenuItemVisible=", this.v, ", isContPriorityAdMenuItemVisible=");
        i.C(sbM, this.w, ", isShowcaseAdsMenuItemVisible=", this.x, ", isTextviewProfileStoreUserNameVisible=false, textviewStoreUserNameText=");
        androidx.room.coroutines.f.y(this.y, ", userBadges=", ", shouldAddBadgesSpacing=", sbM, this.z);
        i.v(", textviewReplyTimeText=", this.B, ", isTextviewReplyTimeVisible=", sbM, this.A);
        i.v(", textViewFollowersText=", this.D, ", isTextviewFollowersVisible=", sbM, this.C);
        i.B(sbM, this.E, ", following=", this.F, ", followers=");
        androidx.compose.material.c.v(sbM, this.G, ", adsCount=", this.H, ", proPackageLabel=");
        return de.kleinanzeigen.imagepicker.editor.composables.i.r(this.I, ", isProPackageLabelVisible=", ")", sbM, this.J);
    }
}
