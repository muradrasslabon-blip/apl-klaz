package androidx.compose.ui.text;

import androidx.camera.camera2.pipe.g1;
import androidx.compose.ui.text.style.TextDecoration;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements c {
    public final androidx.compose.ui.text.style.m a;
    public final long b;
    public final androidx.compose.ui.text.font.s c;
    public final androidx.compose.ui.text.font.o d;
    public final androidx.compose.ui.text.font.p e;
    public final androidx.compose.ui.text.font.i f;
    public final String g;
    public final long h;
    public final androidx.compose.ui.text.style.a i;
    public final androidx.compose.ui.text.style.n j;
    public final androidx.compose.ui.text.intl.b k;
    public final long l;
    public final TextDecoration m;
    public final androidx.compose.ui.graphics.s0 n;
    public final h0 o;
    public final androidx.compose.ui.graphics.drawscope.e p;

    public r0(long j, long j2, androidx.compose.ui.text.font.s sVar, androidx.compose.ui.text.font.o oVar, androidx.compose.ui.text.font.p pVar, androidx.compose.ui.text.font.i iVar, String str, long j3, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.intl.b bVar, long j4, TextDecoration textDecoration, androidx.compose.ui.graphics.s0 s0Var, int i) {
        this((i & 1) != 0 ? androidx.compose.ui.graphics.w.j : j, (i & 2) != 0 ? androidx.compose.ui.unit.o.c : j2, (i & 4) != 0 ? null : sVar, (i & 8) != 0 ? null : oVar, (i & 16) != 0 ? null : pVar, (i & 32) != 0 ? null : iVar, (i & 64) != 0 ? null : str, (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? androidx.compose.ui.unit.o.c : j3, (i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? null : aVar, (i & 512) != 0 ? null : nVar, (i & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : bVar, (i & APSEvent.EXCEPTION_LOG_SIZE) != 0 ? androidx.compose.ui.graphics.w.j : j4, (i & 4096) != 0 ? null : textDecoration, (i & 8192) != 0 ? null : s0Var, (h0) null);
    }

    public final boolean a(r0 r0Var) {
        if (this == r0Var) {
            return true;
        }
        return androidx.compose.ui.unit.o.a(this.b, r0Var.b) && kotlin.jvm.internal.n.d(this.c, r0Var.c) && kotlin.jvm.internal.n.d(this.d, r0Var.d) && kotlin.jvm.internal.n.d(this.e, r0Var.e) && kotlin.jvm.internal.n.d(this.f, r0Var.f) && kotlin.jvm.internal.n.d(this.g, r0Var.g) && androidx.compose.ui.unit.o.a(this.h, r0Var.h) && kotlin.jvm.internal.n.d(this.i, r0Var.i) && kotlin.jvm.internal.n.d(this.j, r0Var.j) && kotlin.jvm.internal.n.d(this.k, r0Var.k) && androidx.compose.ui.graphics.w.c(this.l, r0Var.l) && kotlin.jvm.internal.n.d(this.o, r0Var.o);
    }

    public final boolean b(r0 r0Var) {
        return kotlin.jvm.internal.n.d(this.a, r0Var.a) && kotlin.jvm.internal.n.d(this.m, r0Var.m) && kotlin.jvm.internal.n.d(this.n, r0Var.n) && kotlin.jvm.internal.n.d(this.p, r0Var.p);
    }

    public final r0 c(r0 r0Var) {
        if (r0Var == null) {
            return this;
        }
        androidx.compose.ui.text.style.m mVar = r0Var.a;
        return s0.a(this, mVar.b(), mVar.c(), mVar.a(), r0Var.b, r0Var.c, r0Var.d, r0Var.e, r0Var.f, r0Var.g, r0Var.h, r0Var.i, r0Var.j, r0Var.k, r0Var.l, r0Var.m, r0Var.n, r0Var.o, r0Var.p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return a(r0Var) && b(r0Var);
    }

    public final int hashCode() {
        androidx.compose.ui.text.style.m mVar = this.a;
        long jB = mVar.b();
        int i = androidx.compose.ui.graphics.w.k;
        int iHashCode = Long.hashCode(jB) * 31;
        androidx.compose.ui.graphics.s sVarC = mVar.c();
        int iHashCode2 = (Float.hashCode(mVar.a()) + ((iHashCode + (sVarC != null ? sVarC.hashCode() : 0)) * 31)) * 31;
        androidx.compose.ui.unit.p[] pVarArr = androidx.compose.ui.unit.o.b;
        int iA = g1.a(iHashCode2, 31, this.b);
        androidx.compose.ui.text.font.s sVar = this.c;
        int i2 = (iA + (sVar != null ? sVar.a : 0)) * 31;
        androidx.compose.ui.text.font.o oVar = this.d;
        int iHashCode3 = (i2 + (oVar != null ? Integer.hashCode(oVar.a) : 0)) * 31;
        androidx.compose.ui.text.font.p pVar = this.e;
        int iHashCode4 = (iHashCode3 + (pVar != null ? Integer.hashCode(pVar.a) : 0)) * 31;
        androidx.compose.ui.text.font.i iVar = this.f;
        int iHashCode5 = (iHashCode4 + (iVar != null ? iVar.hashCode() : 0)) * 31;
        String str = this.g;
        int iA2 = g1.a((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.h);
        androidx.compose.ui.text.style.a aVar = this.i;
        int iHashCode6 = (iA2 + (aVar != null ? Float.hashCode(aVar.a) : 0)) * 31;
        androidx.compose.ui.text.style.n nVar = this.j;
        int iHashCode7 = (iHashCode6 + (nVar != null ? nVar.hashCode() : 0)) * 31;
        androidx.compose.ui.text.intl.b bVar = this.k;
        int iA3 = g1.a((iHashCode7 + (bVar != null ? bVar.a.hashCode() : 0)) * 31, 31, this.l);
        TextDecoration textDecoration = this.m;
        int i3 = (iA3 + (textDecoration != null ? textDecoration.a : 0)) * 31;
        androidx.compose.ui.graphics.s0 s0Var = this.n;
        int iHashCode8 = (i3 + (s0Var != null ? s0Var.hashCode() : 0)) * 31;
        h0 h0Var = this.o;
        int iHashCode9 = (iHashCode8 + (h0Var != null ? h0Var.hashCode() : 0)) * 31;
        androidx.compose.ui.graphics.drawscope.e eVar = this.p;
        return iHashCode9 + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        androidx.compose.ui.text.style.m mVar = this.a;
        sb.append((Object) androidx.compose.ui.graphics.w.i(mVar.b()));
        sb.append(", brush=");
        sb.append(mVar.c());
        sb.append(", alpha=");
        sb.append(mVar.a());
        sb.append(", fontSize=");
        sb.append((Object) androidx.compose.ui.unit.o.e(this.b));
        sb.append(", fontWeight=");
        sb.append(this.c);
        sb.append(", fontStyle=");
        sb.append(this.d);
        sb.append(", fontSynthesis=");
        sb.append(this.e);
        sb.append(", fontFamily=");
        sb.append(this.f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.g);
        sb.append(", letterSpacing=");
        sb.append((Object) androidx.compose.ui.unit.o.e(this.h));
        sb.append(", baselineShift=");
        sb.append(this.i);
        sb.append(", textGeometricTransform=");
        sb.append(this.j);
        sb.append(", localeList=");
        sb.append(this.k);
        sb.append(", background=");
        g1.A(this.l, ", textDecoration=", sb);
        sb.append(this.m);
        sb.append(", shadow=");
        sb.append(this.n);
        sb.append(", platformStyle=");
        sb.append(this.o);
        sb.append(", drawStyle=");
        sb.append(this.p);
        sb.append(')');
        return sb.toString();
    }

    public r0(androidx.compose.ui.text.style.m mVar, long j, androidx.compose.ui.text.font.s sVar, androidx.compose.ui.text.font.o oVar, androidx.compose.ui.text.font.p pVar, androidx.compose.ui.text.font.i iVar, String str, long j2, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.intl.b bVar, long j3, TextDecoration textDecoration, androidx.compose.ui.graphics.s0 s0Var, h0 h0Var, androidx.compose.ui.graphics.drawscope.e eVar) {
        this.a = mVar;
        this.b = j;
        this.c = sVar;
        this.d = oVar;
        this.e = pVar;
        this.f = iVar;
        this.g = str;
        this.h = j2;
        this.i = aVar;
        this.j = nVar;
        this.k = bVar;
        this.l = j3;
        this.m = textDecoration;
        this.n = s0Var;
        this.o = h0Var;
        this.p = eVar;
    }

    public r0(long j, long j2, androidx.compose.ui.text.font.s sVar, androidx.compose.ui.text.font.o oVar, androidx.compose.ui.text.font.p pVar, androidx.compose.ui.text.font.i iVar, String str, long j3, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.intl.b bVar, long j4, TextDecoration textDecoration, androidx.compose.ui.graphics.s0 s0Var, h0 h0Var) {
        this(j != 16 ? new androidx.compose.ui.text.style.c(j) : androidx.compose.ui.text.style.l.a, j2, sVar, oVar, pVar, iVar, str, j3, aVar, nVar, bVar, j4, textDecoration, s0Var, h0Var, null);
    }
}
