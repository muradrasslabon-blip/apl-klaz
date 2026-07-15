package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.j;
import androidx.compose.ui.graphics.k;
import androidx.compose.ui.graphics.o;
import androidx.compose.ui.graphics.s;
import androidx.compose.ui.node.i0;
import androidx.compose.ui.unit.m;
import com.adyen.checkout.sessions.core.internal.p;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface d extends androidx.compose.ui.unit.c {
    static /* synthetic */ void C(d dVar, long j, long j2, long j3, float f, o oVar, int i) {
        long j4 = (i & 2) != 0 ? 0L : j2;
        dVar.q(j, j4, (i & 4) != 0 ? y0(dVar.f(), j4) : j3, (i & 8) != 0 ? 1.0f : f, g.a, (i & 32) != 0 ? null : oVar, (i & 64) != 0 ? 3 : 0);
    }

    static /* synthetic */ void K(d dVar, long j, float f, long j2, e eVar, int i) {
        if ((i & 4) != 0) {
            j2 = dVar.J0();
        }
        long j3 = j2;
        if ((i & 16) != 0) {
            eVar = g.a;
        }
        dVar.r0(j, f, j3, eVar);
    }

    static /* synthetic */ void M(d dVar, androidx.compose.ui.graphics.g gVar, long j, float f, o oVar, int i, int i2) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        long j2 = j;
        if ((i2 & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i2 & 32) != 0) {
            i = 3;
        }
        dVar.f0(gVar, j2, f2, oVar, i);
    }

    static /* synthetic */ void W(d dVar, s sVar, long j, long j2, float f, e eVar, int i, int i2) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        long j3 = j;
        dVar.E0(sVar, j3, (i2 & 4) != 0 ? y0(dVar.f(), j3) : j2, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? g.a : eVar, (i2 & 64) != 0 ? 3 : i);
    }

    static /* synthetic */ void Y(d dVar, long j, long j2, long j3, long j4, e eVar, int i) {
        long j5 = (i & 2) != 0 ? 0L : j2;
        dVar.u(j, j5, (i & 4) != 0 ? y0(dVar.f(), j5) : j3, j4, eVar);
    }

    static void c0(i0 i0Var, s sVar, long j, long j2, long j3, e eVar, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j4 = j;
        i0Var.d(sVar, j4, (i & 4) != 0 ? y0(i0Var.a.f(), j4) : j2, j3, (i & 16) != 0 ? 1.0f : BitmapDescriptorFactory.HUE_RED, (i & 32) != 0 ? g.a : eVar);
    }

    static void p0(d dVar, androidx.compose.ui.graphics.g gVar, long j, long j2, float f, o oVar, int i, int i2) {
        dVar.g0(gVar, 0L, j, (i2 & 16) != 0 ? j : j2, (i2 & 32) != 0 ? 1.0f : f, oVar, (i2 & 512) != 0 ? 1 : i);
    }

    static /* synthetic */ void s0(d dVar, j jVar, long j, float f, h hVar, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        e eVar = hVar;
        if ((i & 8) != 0) {
            eVar = g.a;
        }
        dVar.t(jVar, j, f2, eVar);
    }

    static long y0(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    static /* synthetic */ void z0(d dVar, j jVar, s sVar, float f, e eVar, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            eVar = g.a;
        }
        dVar.b0(jVar, sVar, f2, eVar, (i & 32) != 0 ? 3 : 0);
    }

    p D0();

    void E0(s sVar, long j, long j2, float f, e eVar, int i);

    default long J0() {
        return org.chromium.support_lib_boundary.util.a.A(D0().r());
    }

    void R(long j, float f, float f2, long j2, long j3, float f3, h hVar);

    void b0(j jVar, s sVar, float f, e eVar, int i);

    default long f() {
        return D0().r();
    }

    void f0(androidx.compose.ui.graphics.g gVar, long j, float f, o oVar, int i);

    void g0(androidx.compose.ui.graphics.g gVar, long j, long j2, long j3, float f, o oVar, int i);

    m getLayoutDirection();

    void q(long j, long j2, long j3, float f, e eVar, o oVar, int i);

    void r0(long j, float f, long j2, e eVar);

    void t(j jVar, long j, float f, e eVar);

    void u(long j, long j2, long j3, long j4, e eVar);

    void x(long j, long j2, long j3, float f, int i, k kVar);
}
