package androidx.constraintlayout.core.state;

import androidx.compose.ui.layout.v0;
import androidx.constraintlayout.compose.u;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class b implements h {
    public Object a;
    public final u b;
    public float b0;
    public float c0;
    public f e0;
    public f f0;
    public v0 g0;
    public androidx.constraintlayout.core.widgets.g h0;
    public final HashMap i0;
    public HashMap j0;
    public androidx.constraintlayout.core.state.helpers.e c = null;
    public int d = 0;
    public int e = 0;
    public float f = -1.0f;
    public float g = -1.0f;
    public float h = 0.5f;
    public float i = 0.5f;
    public int j = 0;
    public int k = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;
    public int q = 0;
    public int r = 0;
    public int s = 0;
    public int t = 0;
    public int u = 0;
    public int v = 0;
    public int w = 0;
    public float x = Float.NaN;
    public float y = Float.NaN;
    public float z = Float.NaN;
    public float A = Float.NaN;
    public float B = Float.NaN;
    public float C = Float.NaN;
    public float D = Float.NaN;
    public float E = Float.NaN;
    public float F = Float.NaN;
    public float G = Float.NaN;
    public float H = Float.NaN;
    public int I = 0;
    public Object J = null;
    public Object K = null;
    public Object L = null;
    public Object M = null;
    public Object N = null;
    public Object O = null;
    public Object P = null;
    public Object Q = null;
    public Object R = null;
    public Object S = null;
    public b T = null;
    public Object U = null;
    public Object V = null;
    public b W = null;
    public Object X = null;
    public Object Y = null;
    public Object Z = null;
    public Object a0 = null;
    public j d0 = null;

    public b(u uVar) {
        String str = f.h;
        f fVar = new f(str);
        String str2 = f.i;
        fVar.f = str2;
        this.e0 = fVar;
        f fVar2 = new f(str);
        fVar2.f = str2;
        this.f0 = fVar2;
        this.i0 = new HashMap();
        this.j0 = new HashMap();
        this.b = uVar;
    }

    @Override // androidx.constraintlayout.core.state.h
    public final void a(androidx.constraintlayout.core.widgets.g gVar) {
        if (gVar == null) {
            return;
        }
        this.h0 = gVar;
        gVar.i0 = this.g0;
    }

    @Override // androidx.constraintlayout.core.state.h
    public void apply() {
        if (this.h0 == null) {
            return;
        }
        androidx.constraintlayout.core.state.helpers.e eVar = this.c;
        if (eVar != null) {
            eVar.apply();
        }
        this.e0.a(this.h0, 0);
        this.f0.a(this.h0, 1);
        this.J = j(this.J);
        this.K = j(this.K);
        this.L = j(this.L);
        this.M = j(this.M);
        this.N = j(this.N);
        this.O = j(this.O);
        this.P = j(this.P);
        this.Q = j(this.Q);
        this.R = j(this.R);
        this.S = j(this.S);
        this.U = j(this.U);
        this.V = j(this.V);
        this.X = j(this.X);
        this.Y = j(this.Y);
        this.Z = j(this.Z);
        d(this.h0, this.J, j.LEFT_TO_LEFT);
        d(this.h0, this.K, j.LEFT_TO_RIGHT);
        d(this.h0, this.L, j.RIGHT_TO_LEFT);
        d(this.h0, this.M, j.RIGHT_TO_RIGHT);
        d(this.h0, this.N, j.START_TO_START);
        d(this.h0, this.O, j.START_TO_END);
        d(this.h0, this.P, j.END_TO_START);
        d(this.h0, this.Q, j.END_TO_END);
        d(this.h0, this.R, j.TOP_TO_TOP);
        d(this.h0, this.S, j.TOP_TO_BOTTOM);
        d(this.h0, this.T, j.TOP_TO_BASELINE);
        d(this.h0, this.U, j.BOTTOM_TO_TOP);
        d(this.h0, this.V, j.BOTTOM_TO_BOTTOM);
        d(this.h0, this.W, j.BOTTOM_TO_BASELINE);
        d(this.h0, this.X, j.BASELINE_TO_BASELINE);
        d(this.h0, this.Y, j.BASELINE_TO_TOP);
        d(this.h0, this.Z, j.BASELINE_TO_BOTTOM);
        d(this.h0, this.a0, j.CIRCULAR_CONSTRAINT);
        int i = this.d;
        if (i != 0) {
            this.h0.m0 = i;
        }
        int i2 = this.e;
        if (i2 != 0) {
            this.h0.n0 = i2;
        }
        float f = this.f;
        if (f != -1.0f) {
            this.h0.o0[0] = f;
        }
        float f2 = this.g;
        if (f2 != -1.0f) {
            this.h0.o0[1] = f2;
        }
        androidx.constraintlayout.core.widgets.g gVar = this.h0;
        gVar.g0 = this.h;
        gVar.h0 = this.i;
        n nVar = gVar.j;
        nVar.f = this.x;
        nVar.g = this.y;
        nVar.h = this.z;
        nVar.i = this.A;
        nVar.j = this.B;
        nVar.k = this.C;
        nVar.l = this.D;
        nVar.m = this.E;
        nVar.n = this.G;
        nVar.o = this.H;
        nVar.p = this.F;
        int i3 = this.I;
        nVar.q = i3;
        gVar.j0 = i3;
        HashMap map = this.i0;
        if (map != null) {
            for (String str : map.keySet()) {
                Integer num = (Integer) map.get(str);
                n nVar2 = this.h0.j;
                int iIntValue = num.intValue();
                HashMap map2 = nVar2.r;
                if (map2.containsKey(str)) {
                    ((androidx.constraintlayout.core.motion.a) map2.get(str)).c = iIntValue;
                } else {
                    androidx.constraintlayout.core.motion.a aVar = new androidx.constraintlayout.core.motion.a();
                    aVar.d = Float.NaN;
                    aVar.a = str;
                    aVar.b = 902;
                    aVar.c = iIntValue;
                    map2.put(str, aVar);
                }
            }
        }
        HashMap map3 = this.j0;
        if (map3 != null) {
            for (String str2 : map3.keySet()) {
                float fFloatValue = ((Float) this.j0.get(str2)).floatValue();
                HashMap map4 = this.h0.j.r;
                if (map4.containsKey(str2)) {
                    ((androidx.constraintlayout.core.motion.a) map4.get(str2)).d = fFloatValue;
                } else {
                    androidx.constraintlayout.core.motion.a aVar2 = new androidx.constraintlayout.core.motion.a();
                    aVar2.c = Integer.MIN_VALUE;
                    aVar2.a = str2;
                    aVar2.b = 901;
                    aVar2.d = fFloatValue;
                    map4.put(str2, aVar2);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.state.h
    public androidx.constraintlayout.core.widgets.g b() {
        if (this.h0 == null) {
            androidx.constraintlayout.core.widgets.g gVar = new androidx.constraintlayout.core.widgets.g(this.e0.d, this.f0.d);
            this.h0 = gVar;
            gVar.i0 = this.g0;
        }
        return this.h0;
    }

    @Override // androidx.constraintlayout.core.state.h
    public final androidx.constraintlayout.core.state.helpers.e c() {
        return this.c;
    }

    public final void d(androidx.constraintlayout.core.widgets.g gVar, Object obj, j jVar) {
        androidx.constraintlayout.core.widgets.g gVarB = obj instanceof h ? ((h) obj).b() : null;
        if (gVarB == null) {
            return;
        }
        int[] iArr = a.a;
        int i = iArr[jVar.ordinal()];
        switch (iArr[jVar.ordinal()]) {
            case 1:
                androidx.constraintlayout.core.widgets.c cVar = androidx.constraintlayout.core.widgets.c.LEFT;
                gVar.k(cVar).b(gVarB.k(cVar), this.j, this.p, false);
                break;
            case 2:
                gVar.k(androidx.constraintlayout.core.widgets.c.LEFT).b(gVarB.k(androidx.constraintlayout.core.widgets.c.RIGHT), this.j, this.p, false);
                break;
            case 3:
                gVar.k(androidx.constraintlayout.core.widgets.c.RIGHT).b(gVarB.k(androidx.constraintlayout.core.widgets.c.LEFT), this.k, this.q, false);
                break;
            case 4:
                androidx.constraintlayout.core.widgets.c cVar2 = androidx.constraintlayout.core.widgets.c.RIGHT;
                gVar.k(cVar2).b(gVarB.k(cVar2), this.k, this.q, false);
                break;
            case 5:
                androidx.constraintlayout.core.widgets.c cVar3 = androidx.constraintlayout.core.widgets.c.LEFT;
                gVar.k(cVar3).b(gVarB.k(cVar3), this.l, this.r, false);
                break;
            case 6:
                gVar.k(androidx.constraintlayout.core.widgets.c.LEFT).b(gVarB.k(androidx.constraintlayout.core.widgets.c.RIGHT), this.l, this.r, false);
                break;
            case 7:
                gVar.k(androidx.constraintlayout.core.widgets.c.RIGHT).b(gVarB.k(androidx.constraintlayout.core.widgets.c.LEFT), this.m, this.s, false);
                break;
            case 8:
                androidx.constraintlayout.core.widgets.c cVar4 = androidx.constraintlayout.core.widgets.c.RIGHT;
                gVar.k(cVar4).b(gVarB.k(cVar4), this.m, this.s, false);
                break;
            case 9:
                androidx.constraintlayout.core.widgets.c cVar5 = androidx.constraintlayout.core.widgets.c.TOP;
                gVar.k(cVar5).b(gVarB.k(cVar5), this.n, this.t, false);
                break;
            case 10:
                gVar.k(androidx.constraintlayout.core.widgets.c.TOP).b(gVarB.k(androidx.constraintlayout.core.widgets.c.BOTTOM), this.n, this.t, false);
                break;
            case 11:
                gVar.x(androidx.constraintlayout.core.widgets.c.TOP, gVarB, androidx.constraintlayout.core.widgets.c.BASELINE, this.n, this.t);
                break;
            case 12:
                gVar.k(androidx.constraintlayout.core.widgets.c.BOTTOM).b(gVarB.k(androidx.constraintlayout.core.widgets.c.TOP), this.o, this.u, false);
                break;
            case 13:
                androidx.constraintlayout.core.widgets.c cVar6 = androidx.constraintlayout.core.widgets.c.BOTTOM;
                gVar.k(cVar6).b(gVarB.k(cVar6), this.o, this.u, false);
                break;
            case 14:
                gVar.x(androidx.constraintlayout.core.widgets.c.BOTTOM, gVarB, androidx.constraintlayout.core.widgets.c.BASELINE, this.o, this.u);
                break;
            case 15:
                gVar.x(androidx.constraintlayout.core.widgets.c.BASELINE, gVarB, androidx.constraintlayout.core.widgets.c.BOTTOM, this.v, this.w);
                break;
            case 16:
                gVar.x(androidx.constraintlayout.core.widgets.c.BASELINE, gVarB, androidx.constraintlayout.core.widgets.c.TOP, this.v, this.w);
                break;
            case 17:
                androidx.constraintlayout.core.widgets.c cVar7 = androidx.constraintlayout.core.widgets.c.BASELINE;
                gVar.x(cVar7, gVarB, cVar7, this.v, this.w);
                break;
            case 18:
                float f = this.b0;
                int i2 = (int) this.c0;
                androidx.constraintlayout.core.widgets.c cVar8 = androidx.constraintlayout.core.widgets.c.CENTER;
                gVar.x(cVar8, gVarB, cVar8, i2, 0);
                gVar.E = f;
                break;
        }
    }

    public final void e(Object obj) {
        this.d0 = j.BOTTOM_TO_BOTTOM;
        this.V = obj;
    }

    public final void f() {
        j jVar = this.d0;
        if (jVar == null) {
            this.J = null;
            this.K = null;
            this.j = 0;
            this.L = null;
            this.M = null;
            this.k = 0;
            this.N = null;
            this.O = null;
            this.l = 0;
            this.P = null;
            this.Q = null;
            this.m = 0;
            this.R = null;
            this.S = null;
            this.n = 0;
            this.U = null;
            this.V = null;
            this.o = 0;
            this.X = null;
            this.a0 = null;
            this.h = 0.5f;
            this.i = 0.5f;
            this.p = 0;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = 0;
            return;
        }
        switch (a.a[jVar.ordinal()]) {
            case 1:
            case 2:
                this.J = null;
                this.K = null;
                this.j = 0;
                this.p = 0;
                break;
            case 3:
            case 4:
                this.L = null;
                this.M = null;
                this.k = 0;
                this.q = 0;
                break;
            case 5:
            case 6:
                this.N = null;
                this.O = null;
                this.l = 0;
                this.r = 0;
                break;
            case 7:
            case 8:
                this.P = null;
                this.Q = null;
                this.m = 0;
                this.s = 0;
                break;
            case 9:
            case 10:
            case 11:
                this.R = null;
                this.S = null;
                this.T = null;
                this.n = 0;
                this.t = 0;
                break;
            case 12:
            case 13:
            case 14:
                this.U = null;
                this.V = null;
                this.W = null;
                this.o = 0;
                this.u = 0;
                break;
            case 17:
                this.X = null;
                break;
            case 18:
                this.a0 = null;
                break;
        }
    }

    public final void g() {
        if (this.N != null) {
            this.d0 = j.START_TO_START;
        } else {
            this.d0 = j.START_TO_END;
        }
        f();
        if (this.P != null) {
            this.d0 = j.END_TO_START;
        } else {
            this.d0 = j.END_TO_END;
        }
        f();
        if (this.J != null) {
            this.d0 = j.LEFT_TO_LEFT;
        } else {
            this.d0 = j.LEFT_TO_RIGHT;
        }
        f();
        if (this.L != null) {
            this.d0 = j.RIGHT_TO_LEFT;
        } else {
            this.d0 = j.RIGHT_TO_RIGHT;
        }
        f();
    }

    @Override // androidx.constraintlayout.core.state.h
    public final Object getKey() {
        return this.a;
    }

    public final void h() {
        if (this.R != null) {
            this.d0 = j.TOP_TO_TOP;
        } else {
            this.d0 = j.TOP_TO_BOTTOM;
        }
        f();
        this.d0 = j.BASELINE_TO_BASELINE;
        f();
        if (this.U != null) {
            this.d0 = j.BOTTOM_TO_TOP;
        } else {
            this.d0 = j.BOTTOM_TO_BOTTOM;
        }
        f();
    }

    public final void i(Object obj) {
        this.d0 = j.END_TO_END;
        this.Q = obj;
    }

    public final Object j(Object obj) {
        if (obj == null) {
            return null;
        }
        return !(obj instanceof b) ? (h) this.b.c.get(obj) : obj;
    }

    public b k(int i) {
        j jVar = this.d0;
        if (jVar == null) {
            this.j = i;
            this.k = i;
            this.l = i;
            this.m = i;
            this.n = i;
            this.o = i;
            return this;
        }
        switch (a.a[jVar.ordinal()]) {
            case 1:
            case 2:
                this.j = i;
                break;
            case 3:
            case 4:
                this.k = i;
                break;
            case 5:
            case 6:
                this.l = i;
                break;
            case 7:
            case 8:
                this.m = i;
                break;
            case 9:
            case 10:
            case 11:
                this.n = i;
                break;
            case 12:
            case 13:
            case 14:
                this.o = i;
                break;
            case 15:
            case 16:
            case 17:
                this.v = i;
                break;
            case 18:
                this.c0 = i;
                break;
        }
        return this;
    }

    public b l(Float f) {
        return k(this.b.c(f));
    }

    public final void m(int i) {
        j jVar = this.d0;
        if (jVar == null) {
            this.p = i;
            this.q = i;
            this.r = i;
            this.s = i;
            this.t = i;
            this.u = i;
            return;
        }
        switch (a.a[jVar.ordinal()]) {
            case 1:
            case 2:
                this.p = i;
                break;
            case 3:
            case 4:
                this.q = i;
                break;
            case 5:
            case 6:
                this.r = i;
                break;
            case 7:
            case 8:
                this.s = i;
                break;
            case 9:
            case 10:
            case 11:
                this.t = i;
                break;
            case 12:
            case 13:
            case 14:
                this.u = i;
                break;
            case 15:
            case 16:
            case 17:
                this.w = i;
                break;
        }
    }

    public final void n(Float f) {
        m(this.b.c(f));
    }

    public final void o(Object obj) {
        this.d0 = j.START_TO_START;
        this.N = obj;
    }

    public final void p(Object obj) {
        this.d0 = j.TOP_TO_TOP;
        this.R = obj;
    }
}
