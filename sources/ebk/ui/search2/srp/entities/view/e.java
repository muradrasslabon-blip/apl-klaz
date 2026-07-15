package ebk.ui.search2.srp.entities.view;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public final String a;
    public final kotlinx.collections.immutable.b b;
    public final f c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final kotlinx.collections.immutable.b j;
    public final kotlinx.collections.immutable.b k;
    public final ebk.ui.search2.srp.entities.k l;
    public final String m;
    public final String n;
    public final kotlinx.collections.immutable.b o;
    public final androidx.camera.camera2.impl.z p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final d y;
    public final kotlinx.collections.immutable.b z;

    public e(String str, kotlinx.collections.immutable.b bVar, f fVar, String str2, String str3, String str4, String str5, String str6, String str7, kotlinx.collections.immutable.b bVar2, kotlinx.collections.immutable.b bVar3, ebk.ui.search2.srp.entities.k kVar, String str8, String str9, kotlinx.collections.immutable.b bVar4, androidx.camera.camera2.impl.z zVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, d dVar, kotlinx.collections.immutable.b bVar5) {
        str.getClass();
        bVar.getClass();
        fVar.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        bVar2.getClass();
        str8.getClass();
        str9.getClass();
        this.a = str;
        this.b = bVar;
        this.c = fVar;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = bVar2;
        this.k = bVar3;
        this.l = kVar;
        this.m = str8;
        this.n = str9;
        this.o = bVar4;
        this.p = zVar;
        this.q = z;
        this.r = z2;
        this.s = z3;
        this.t = z4;
        this.u = z5;
        this.v = z6;
        this.w = z7;
        this.x = z8;
        this.y = dVar;
        this.z = bVar5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.n.d(this.a, eVar.a) && kotlin.jvm.internal.n.d(this.b, eVar.b) && kotlin.jvm.internal.n.d(this.c, eVar.c) && kotlin.jvm.internal.n.d(this.d, eVar.d) && kotlin.jvm.internal.n.d(this.e, eVar.e) && kotlin.jvm.internal.n.d(this.f, eVar.f) && kotlin.jvm.internal.n.d(this.g, eVar.g) && this.h.equals(eVar.h) && this.i.equals(eVar.i) && kotlin.jvm.internal.n.d(this.j, eVar.j) && kotlin.jvm.internal.n.d(this.k, eVar.k) && kotlin.jvm.internal.n.d(this.l, eVar.l) && kotlin.jvm.internal.n.d(this.m, eVar.m) && kotlin.jvm.internal.n.d(this.n, eVar.n) && kotlin.jvm.internal.n.d(this.o, eVar.o) && kotlin.jvm.internal.n.d(this.p, eVar.p) && this.q == eVar.q && this.r == eVar.r && this.s == eVar.s && this.t == eVar.t && this.u == eVar.u && this.v == eVar.v && this.w == eVar.w && this.x == eVar.x && kotlin.jvm.internal.n.d(this.y, eVar.y) && kotlin.jvm.internal.n.d(this.z, eVar.z);
    }

    public final int hashCode() {
        int iF = com.google.android.exoplayer2.metadata.icy.b.f(this.j, g1.c(g1.c(g1.c(g1.c(g1.c(g1.c((this.c.hashCode() + com.google.android.exoplayer2.metadata.icy.b.f(this.b, this.a.hashCode() * 31, 31)) * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31);
        kotlinx.collections.immutable.b bVar = this.k;
        int iHashCode = (iF + (bVar == null ? 0 : bVar.hashCode())) * 31;
        ebk.ui.search2.srp.entities.k kVar = this.l;
        int iC = g1.c(g1.c((iHashCode + (kVar == null ? 0 : kVar.hashCode())) * 31, 31, this.m), 31, this.n);
        kotlinx.collections.immutable.b bVar2 = this.o;
        int iHashCode2 = (iC + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        androidx.camera.camera2.impl.z zVar = this.p;
        int iE = androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e((iHashCode2 + (zVar == null ? 0 : zVar.hashCode())) * 31, 31, this.q), 31, this.r), 31, this.s), 31, this.t), 31, false), 31, false), 31, false), 31, this.u), 31, this.v), 31, this.w), 31, this.x);
        d dVar = this.y;
        int iHashCode3 = (iE + (dVar == null ? 0 : dVar.hashCode())) * 31;
        kotlinx.collections.immutable.b bVar3 = this.z;
        return iHashCode3 + (bVar3 != null ? bVar3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SRPAdViewEntity(id=");
        sb.append(this.a);
        sb.append(", imageList=");
        sb.append(this.b);
        sb.append(", imageViewportMargin=");
        sb.append(this.c);
        sb.append(", imageCount=");
        sb.append(this.d);
        sb.append(", title=");
        androidx.compose.material.c.A(sb, this.e, ", price=", this.f, ", startingPrice=");
        androidx.compose.material.c.A(sb, this.g, ", postTime=", this.h, ", neighborhood=");
        sb.append(this.i);
        sb.append(", tags=");
        sb.append(this.j);
        sb.append(", topLabels=");
        sb.append(this.k);
        sb.append(", bottomLabel=");
        sb.append(this.l);
        sb.append(", companyName=");
        androidx.compose.material.c.A(sb, this.m, ", companyLogo=", this.n, ", children=");
        sb.append(this.o);
        sb.append(", lastElementCta=");
        sb.append(this.p);
        sb.append(", showWatchlistStarAsFilled=");
        com.adyen.checkout.components.core.internal.data.model.i.C(sb, this.q, ", showVideoIndicator=", this.r, ", showVirtualTourIndicator=");
        com.adyen.checkout.components.core.internal.data.model.i.C(sb, this.s, ", showNewBadgeIndicator=", this.t, ", showGalleryFeatureIndicator=false, showBumpUpFeatureIndicator=false, showHighlightFeatureIndicator=false, showAsHighlighted=");
        com.adyen.checkout.components.core.internal.data.model.i.C(sb, this.u, ", showTopIndicator=", this.v, ", showNonCroppedImage=");
        com.adyen.checkout.components.core.internal.data.model.i.C(sb, this.w, ", showAvailabilityRadiusIndicator=", this.x, ", attributesViewState=");
        sb.append(this.y);
        sb.append(", vehicleHighlights=");
        sb.append(this.z);
        sb.append(")");
        return sb.toString();
    }
}
