package androidx.compose.ui.graphics;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q0 implements androidx.compose.ui.unit.c {
    public int a;
    public float b = 1.0f;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e;
    public float f;
    public float g;
    public long h;
    public long i;
    public float j;
    public float k;
    public float l;
    public float m;
    public long n;
    public t0 o;
    public boolean p;
    public long q;
    public androidx.compose.ui.unit.c r;
    public androidx.compose.ui.unit.m s;
    public r t;
    public o u;
    public int v;
    public m0 w;

    public q0() {
        long j = e0.a;
        this.h = j;
        this.i = j;
        this.m = 8.0f;
        this.n = w0.b;
        this.o = d0.b;
        this.q = 9205357640488583168L;
        this.r = androidx.camera.camera2.impl.y.f();
        this.s = androidx.compose.ui.unit.m.Ltr;
        this.v = 3;
    }

    @Override // androidx.compose.ui.unit.c
    public final float A0() {
        return this.r.A0();
    }

    public final void a() {
        k(1.0f);
        l(1.0f);
        b(1.0f);
        y(BitmapDescriptorFactory.HUE_RED);
        z(BitmapDescriptorFactory.HUE_RED);
        m(BitmapDescriptorFactory.HUE_RED);
        long j = e0.a;
        d(j);
        p(j);
        h(BitmapDescriptorFactory.HUE_RED);
        i(BitmapDescriptorFactory.HUE_RED);
        j(BitmapDescriptorFactory.HUE_RED);
        if (this.m != 8.0f) {
            this.a |= APSEvent.EXCEPTION_LOG_SIZE;
            this.m = 8.0f;
        }
        v(w0.b);
        o(d0.b);
        e(false);
        g(null);
        if (!kotlin.jvm.internal.n.d(this.u, null)) {
            this.a |= 262144;
            this.u = null;
        }
        if (this.v != 3) {
            this.a |= 524288;
            this.v = 3;
        }
        this.q = 9205357640488583168L;
        this.w = null;
        this.a = 0;
    }

    public final void b(float f) {
        if (this.d == f) {
            return;
        }
        this.a |= 4;
        this.d = f;
    }

    @Override // androidx.compose.ui.unit.c
    public final float c() {
        return this.r.c();
    }

    public final void d(long j) {
        if (w.c(this.h, j)) {
            return;
        }
        this.a |= 64;
        this.h = j;
    }

    public final void e(boolean z) {
        if (this.p != z) {
            this.a |= 16384;
            this.p = z;
        }
    }

    public final void g(r rVar) {
        if (kotlin.jvm.internal.n.d(this.t, rVar)) {
            return;
        }
        this.a |= 131072;
        this.t = rVar;
    }

    public final void h(float f) {
        if (this.j == f) {
            return;
        }
        this.a |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
        this.j = f;
    }

    public final void i(float f) {
        if (this.k == f) {
            return;
        }
        this.a |= 512;
        this.k = f;
    }

    public final void j(float f) {
        if (this.l == f) {
            return;
        }
        this.a |= UserVerificationMethods.USER_VERIFY_ALL;
        this.l = f;
    }

    public final void k(float f) {
        if (this.b == f) {
            return;
        }
        this.a |= 1;
        this.b = f;
    }

    public final void l(float f) {
        if (this.c == f) {
            return;
        }
        this.a |= 2;
        this.c = f;
    }

    public final void m(float f) {
        if (this.g == f) {
            return;
        }
        this.a |= 32;
        this.g = f;
    }

    public final void o(t0 t0Var) {
        if (kotlin.jvm.internal.n.d(this.o, t0Var)) {
            return;
        }
        this.a |= 8192;
        this.o = t0Var;
    }

    public final void p(long j) {
        if (w.c(this.i, j)) {
            return;
        }
        this.a |= UserVerificationMethods.USER_VERIFY_PATTERN;
        this.i = j;
    }

    public final void v(long j) {
        if (w0.a(this.n, j)) {
            return;
        }
        this.a |= 4096;
        this.n = j;
    }

    public final void y(float f) {
        if (this.e == f) {
            return;
        }
        this.a |= 8;
        this.e = f;
    }

    public final void z(float f) {
        if (this.f == f) {
            return;
        }
        this.a |= 16;
        this.f = f;
    }
}
