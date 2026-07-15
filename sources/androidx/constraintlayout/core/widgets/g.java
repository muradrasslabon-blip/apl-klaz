package androidx.constraintlayout.core.widgets;

import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import androidx.constraintlayout.core.widgets.analyzer.q;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class g {
    public float A;
    public int B;
    public float C;
    public int[] D;
    public float E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public final d K;
    public final d L;
    public final d M;
    public final d N;
    public final d O;
    public final d P;
    public final d Q;
    public final d R;
    public final d[] S;
    public final ArrayList T;
    public final boolean[] U;
    public f[] V;
    public g W;
    public int X;
    public int Y;
    public float Z;
    public boolean a;
    public int a0;
    public androidx.constraintlayout.core.widgets.analyzer.d b;
    public int b0;
    public androidx.constraintlayout.core.widgets.analyzer.d c;
    public int c0;
    public androidx.constraintlayout.core.widgets.analyzer.n d;
    public int d0;
    public q e;
    public int e0;
    public final boolean[] f;
    public int f0;
    public boolean g;
    public float g0;
    public int h;
    public float h0;
    public int i;
    public Object i0;
    public final androidx.constraintlayout.core.state.n j;
    public int j0;
    public String k;
    public boolean k0;
    public boolean l;
    public String l0;
    public boolean m;
    public int m0;
    public boolean n;
    public int n0;
    public boolean o;
    public final float[] o0;
    public int p;
    public final g[] p0;
    public int q;
    public final g[] q0;
    public int r;
    public g r0;
    public int s;
    public g s0;
    public int t;
    public int t0;
    public final int[] u;
    public int u0;
    public int v;
    public int w;
    public float x;
    public int y;
    public int z;

    public g() {
        this.a = false;
        this.d = null;
        this.e = null;
        this.f = new boolean[]{true, true};
        this.g = true;
        this.h = -1;
        this.i = -1;
        this.j = new androidx.constraintlayout.core.state.n(this);
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = -1;
        this.q = -1;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = new int[2];
        this.v = 0;
        this.w = 0;
        this.x = 1.0f;
        this.y = 0;
        this.z = 0;
        this.A = 1.0f;
        this.B = -1;
        this.C = 1.0f;
        this.D = new int[]{Api.BaseClientBuilder.API_PRIORITY_OTHER, Api.BaseClientBuilder.API_PRIORITY_OTHER};
        this.E = Float.NaN;
        this.F = false;
        this.H = false;
        this.I = 0;
        this.J = 0;
        d dVar = new d(this, c.LEFT);
        this.K = dVar;
        d dVar2 = new d(this, c.TOP);
        this.L = dVar2;
        d dVar3 = new d(this, c.RIGHT);
        this.M = dVar3;
        d dVar4 = new d(this, c.BOTTOM);
        this.N = dVar4;
        d dVar5 = new d(this, c.BASELINE);
        this.O = dVar5;
        this.P = new d(this, c.CENTER_X);
        this.Q = new d(this, c.CENTER_Y);
        d dVar6 = new d(this, c.CENTER);
        this.R = dVar6;
        this.S = new d[]{dVar, dVar3, dVar2, dVar4, dVar5, dVar6};
        this.T = new ArrayList();
        this.U = new boolean[2];
        f fVar = f.FIXED;
        this.V = new f[]{fVar, fVar};
        this.W = null;
        this.X = 0;
        this.Y = 0;
        this.Z = BitmapDescriptorFactory.HUE_RED;
        this.a0 = -1;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = 0;
        this.g0 = 0.5f;
        this.h0 = 0.5f;
        this.j0 = 0;
        this.k0 = false;
        this.l0 = null;
        this.m0 = 0;
        this.n0 = 0;
        this.o0 = new float[]{-1.0f, -1.0f};
        this.p0 = new g[]{null, null};
        this.q0 = new g[]{null, null};
        this.r0 = null;
        this.s0 = null;
        this.t0 = -1;
        this.u0 = -1;
        a();
    }

    public static void I(StringBuilder sb, String str, float f, float f2) {
        if (f == f2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f);
        sb.append(",\n");
    }

    public static void J(StringBuilder sb, String str, int i, int i2) {
        if (i == i2) {
            return;
        }
        androidx.compose.material.c.w(sb, i, str, " :   ", ",\n");
    }

    public static void q(StringBuilder sb, String str, int i, int i2, int i3, int i4, int i5, float f, f fVar) {
        sb.append(str);
        sb.append(" :  {\n");
        String string = fVar.toString();
        if (!f.FIXED.toString().equals(string)) {
            androidx.compose.material.c.A(sb, "      behavior", " :   ", string, ",\n");
        }
        J(sb, "      size", i, 0);
        J(sb, "      min", i2, 0);
        J(sb, "      max", i3, Api.BaseClientBuilder.API_PRIORITY_OTHER);
        J(sb, "      matchMin", i4, 0);
        J(sb, "      matchDef", i5, 0);
        I(sb, "      matchPercent", f, 1.0f);
        sb.append("    },\n");
    }

    public static void r(StringBuilder sb, String str, d dVar) {
        if (dVar.f == null) {
            return;
        }
        androidx.compose.material.c.z(sb, "    ", str, " : [ '");
        sb.append(dVar.f);
        sb.append("'");
        if (dVar.h != Integer.MIN_VALUE || dVar.g != 0) {
            sb.append(",");
            sb.append(dVar.g);
            if (dVar.h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(dVar.h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    public final boolean A() {
        d dVar = this.L;
        d dVar2 = dVar.f;
        if (dVar2 != null && dVar2.f == dVar) {
            return true;
        }
        d dVar3 = this.N;
        d dVar4 = dVar3.f;
        return dVar4 != null && dVar4.f == dVar3;
    }

    public final boolean B() {
        return this.g && this.j0 != 8;
    }

    public boolean C() {
        if (this.l) {
            return true;
        }
        return this.K.c && this.M.c;
    }

    public boolean D() {
        if (this.m) {
            return true;
        }
        return this.L.c && this.N.c;
    }

    public void E() {
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.Q.j();
        this.R.j();
        this.W = null;
        this.E = Float.NaN;
        this.X = 0;
        this.Y = 0;
        this.Z = BitmapDescriptorFactory.HUE_RED;
        this.a0 = -1;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = 0;
        this.e0 = 0;
        this.f0 = 0;
        this.g0 = 0.5f;
        this.h0 = 0.5f;
        f[] fVarArr = this.V;
        f fVar = f.FIXED;
        fVarArr[0] = fVar;
        fVarArr[1] = fVar;
        this.i0 = null;
        this.j0 = 0;
        this.m0 = 0;
        this.n0 = 0;
        float[] fArr = this.o0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.p = -1;
        this.q = -1;
        int[] iArr = this.D;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.s = 0;
        this.t = 0;
        this.x = 1.0f;
        this.A = 1.0f;
        this.w = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.z = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.v = 0;
        this.y = 0;
        this.B = -1;
        this.C = 1.0f;
        boolean[] zArr = this.f;
        zArr[0] = true;
        zArr[1] = true;
        this.H = false;
        boolean[] zArr2 = this.U;
        zArr2[0] = false;
        zArr2[1] = false;
        this.g = true;
        int[] iArr2 = this.u;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.h = -1;
        this.i = -1;
    }

    public final void F() {
        g gVar = this.W;
        if (gVar != null && (gVar instanceof h)) {
            ((h) gVar).getClass();
        }
        ArrayList arrayList = this.T;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((d) arrayList.get(i)).j();
        }
    }

    public final void G() {
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        ArrayList arrayList = this.T;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            d dVar = (d) arrayList.get(i);
            dVar.c = false;
            dVar.b = 0;
        }
    }

    public void H(com.adyen.checkout.sessions.core.internal.p pVar) {
        this.K.k();
        this.L.k();
        this.M.k();
        this.N.k();
        this.O.k();
        this.R.k();
        this.P.k();
        this.Q.k();
    }

    public final void K(int i) {
        this.d0 = i;
        this.F = i > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0086 A[PHI: r0
      0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L90
            int r1 = r9.length()
            if (r1 != 0) goto Lb
            goto L90
        Lb:
            int r1 = r9.length()
            r2 = 44
            int r2 = r9.indexOf(r2)
            r3 = 0
            r4 = 1
            r5 = -1
            if (r2 <= 0) goto L39
            int r6 = r1 + (-1)
            if (r2 >= r6) goto L39
            java.lang.String r6 = r9.substring(r3, r2)
            java.lang.String r7 = "W"
            boolean r7 = r6.equalsIgnoreCase(r7)
            if (r7 == 0) goto L2b
            goto L36
        L2b:
            java.lang.String r3 = "H"
            boolean r3 = r6.equalsIgnoreCase(r3)
            if (r3 == 0) goto L35
            r3 = r4
            goto L36
        L35:
            r3 = r5
        L36:
            int r2 = r2 + r4
            r5 = r3
            r3 = r2
        L39:
            r2 = 58
            int r2 = r9.indexOf(r2)
            if (r2 < 0) goto L77
            int r1 = r1 - r4
            if (r2 >= r1) goto L77
            java.lang.String r1 = r9.substring(r3, r2)
            int r2 = r2 + r4
            java.lang.String r9 = r9.substring(r2)
            int r2 = r1.length()
            if (r2 <= 0) goto L86
            int r2 = r9.length()
            if (r2 <= 0) goto L86
            float r1 = java.lang.Float.parseFloat(r1)     // Catch: java.lang.NumberFormatException -> L86
            float r9 = java.lang.Float.parseFloat(r9)     // Catch: java.lang.NumberFormatException -> L86
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 <= 0) goto L86
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 <= 0) goto L86
            if (r5 != r4) goto L71
            float r9 = r9 / r1
            float r9 = java.lang.Math.abs(r9)     // Catch: java.lang.NumberFormatException -> L86
            goto L87
        L71:
            float r1 = r1 / r9
            float r9 = java.lang.Math.abs(r1)     // Catch: java.lang.NumberFormatException -> L86
            goto L87
        L77:
            java.lang.String r9 = r9.substring(r3)
            int r1 = r9.length()
            if (r1 <= 0) goto L86
            float r9 = java.lang.Float.parseFloat(r9)     // Catch: java.lang.NumberFormatException -> L86
            goto L87
        L86:
            r9 = r0
        L87:
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L8f
            r8.Z = r9
            r8.a0 = r5
        L8f:
            return
        L90:
            r8.Z = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.g.L(java.lang.String):void");
    }

    public final void M(int i, int i2) {
        if (this.l) {
            return;
        }
        this.K.l(i);
        this.M.l(i2);
        this.b0 = i;
        this.X = i2 - i;
        this.l = true;
    }

    public final void N(int i, int i2) {
        if (this.m) {
            return;
        }
        this.L.l(i);
        this.N.l(i2);
        this.c0 = i;
        this.Y = i2 - i;
        if (this.F) {
            this.O.l(i + this.d0);
        }
        this.m = true;
    }

    public final void O(int i) {
        this.Y = i;
        int i2 = this.f0;
        if (i < i2) {
            this.Y = i2;
        }
    }

    public final void P(f fVar) {
        this.V[0] = fVar;
    }

    public final void Q(float f, int i, int i2, int i3) {
        this.s = i;
        this.v = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.w = i3;
        this.x = f;
        if (f <= BitmapDescriptorFactory.HUE_RED || f >= 1.0f || i != 0) {
            return;
        }
        this.s = 2;
    }

    public final void R(f fVar) {
        this.V[1] = fVar;
    }

    public final void S(float f, int i, int i2, int i3) {
        this.t = i;
        this.y = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.z = i3;
        this.A = f;
        if (f <= BitmapDescriptorFactory.HUE_RED || f >= 1.0f || i != 0) {
            return;
        }
        this.t = 2;
    }

    public final void T(int i) {
        this.X = i;
        int i2 = this.e0;
        if (i < i2) {
            this.X = i2;
        }
    }

    public void U(boolean z, boolean z2) {
        int i;
        int i2;
        androidx.constraintlayout.core.widgets.analyzer.n nVar = this.d;
        boolean z3 = z & nVar.g;
        q qVar = this.e;
        boolean z4 = z2 & qVar.g;
        int i3 = nVar.h.g;
        int i4 = qVar.h.g;
        int i5 = nVar.i.g;
        int i6 = qVar.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i6 = 0;
            i3 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (z3) {
            this.b0 = i3;
        }
        if (z4) {
            this.c0 = i4;
        }
        if (this.j0 == 8) {
            this.X = 0;
            this.Y = 0;
            return;
        }
        if (z3) {
            if (this.V[0] == f.FIXED && i8 < (i2 = this.X)) {
                i8 = i2;
            }
            this.X = i8;
            int i10 = this.e0;
            if (i8 < i10) {
                this.X = i10;
            }
        }
        if (z4) {
            if (this.V[1] == f.FIXED && i9 < (i = this.Y)) {
                i9 = i;
            }
            this.Y = i9;
            int i11 = this.f0;
            if (i9 < i11) {
                this.Y = i11;
            }
        }
    }

    public void V(androidx.constraintlayout.core.c cVar, boolean z) {
        int i;
        int i2;
        q qVar;
        androidx.constraintlayout.core.widgets.analyzer.n nVar;
        cVar.getClass();
        int iN = androidx.constraintlayout.core.c.n(this.K);
        int iN2 = androidx.constraintlayout.core.c.n(this.L);
        int iN3 = androidx.constraintlayout.core.c.n(this.M);
        int iN4 = androidx.constraintlayout.core.c.n(this.N);
        if (z && (nVar = this.d) != null) {
            androidx.constraintlayout.core.widgets.analyzer.h hVar = nVar.h;
            if (hVar.j) {
                androidx.constraintlayout.core.widgets.analyzer.h hVar2 = nVar.i;
                if (hVar2.j) {
                    iN = hVar.g;
                    iN3 = hVar2.g;
                }
            }
        }
        if (z && (qVar = this.e) != null) {
            androidx.constraintlayout.core.widgets.analyzer.h hVar3 = qVar.h;
            if (hVar3.j) {
                androidx.constraintlayout.core.widgets.analyzer.h hVar4 = qVar.i;
                if (hVar4.j) {
                    iN2 = hVar3.g;
                    iN4 = hVar4.g;
                }
            }
        }
        int i3 = iN4 - iN2;
        if (iN3 - iN < 0 || i3 < 0 || iN == Integer.MIN_VALUE || iN == Integer.MAX_VALUE || iN2 == Integer.MIN_VALUE || iN2 == Integer.MAX_VALUE || iN3 == Integer.MIN_VALUE || iN3 == Integer.MAX_VALUE || iN4 == Integer.MIN_VALUE || iN4 == Integer.MAX_VALUE) {
            iN = 0;
            iN2 = 0;
            iN3 = 0;
            iN4 = 0;
        }
        int i4 = iN3 - iN;
        int i5 = iN4 - iN2;
        this.b0 = iN;
        this.c0 = iN2;
        if (this.j0 == 8) {
            this.X = 0;
            this.Y = 0;
            return;
        }
        f[] fVarArr = this.V;
        f fVar = fVarArr[0];
        f fVar2 = f.FIXED;
        if (fVar == fVar2 && i4 < (i2 = this.X)) {
            i4 = i2;
        }
        if (fVarArr[1] == fVar2 && i5 < (i = this.Y)) {
            i5 = i;
        }
        this.X = i4;
        this.Y = i5;
        int i6 = this.f0;
        if (i5 < i6) {
            this.Y = i6;
        }
        int i7 = this.e0;
        if (i4 < i7) {
            this.X = i7;
        }
        int i8 = this.w;
        if (i8 > 0 && fVar == f.MATCH_CONSTRAINT) {
            this.X = Math.min(this.X, i8);
        }
        int i9 = this.z;
        if (i9 > 0 && this.V[1] == f.MATCH_CONSTRAINT) {
            this.Y = Math.min(this.Y, i9);
        }
        int i10 = this.X;
        if (i4 != i10) {
            this.h = i10;
        }
        int i11 = this.Y;
        if (i5 != i11) {
            this.i = i11;
        }
    }

    public final void a() {
        d dVar = this.K;
        ArrayList arrayList = this.T;
        arrayList.add(dVar);
        arrayList.add(this.L);
        arrayList.add(this.M);
        arrayList.add(this.N);
        arrayList.add(this.P);
        arrayList.add(this.Q);
        arrayList.add(this.R);
        arrayList.add(this.O);
    }

    public final void b(h hVar, androidx.constraintlayout.core.c cVar, HashSet hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            n.b(hVar, cVar, this);
            hashSet.remove(this);
            c(cVar, hVar.d0(64));
        }
        if (i == 0) {
            HashSet hashSet2 = this.K.a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).d.b(hVar, cVar, hashSet, i, true);
                }
            }
            HashSet hashSet3 = this.M.a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((d) it2.next()).d.b(hVar, cVar, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.L.a;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((d) it3.next()).d.b(hVar, cVar, hashSet, i, true);
            }
        }
        HashSet hashSet5 = this.N.a;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((d) it4.next()).d.b(hVar, cVar, hashSet, i, true);
            }
        }
        HashSet hashSet6 = this.O.a;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((d) it5.next()).d.b(hVar, cVar, hashSet, i, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0104  */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r20v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r4v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r59v0, types: [androidx.constraintlayout.core.widgets.g] */
    /* JADX WARN: Type inference failed for: r9v15, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(androidx.constraintlayout.core.c r60, boolean r61) {
        /*
            Method dump skipped, instruction units count: 1936
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.g.c(androidx.constraintlayout.core.c, boolean):void");
    }

    public boolean d() {
        return this.j0 != 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:218:0x03b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0490 A[PHI: r0
      0x0490: PHI (r0v16 int) = (r0v15 int), (r0v20 int), (r0v20 int), (r0v20 int) binds: [B:281:0x0480, B:283:0x0486, B:284:0x0488, B:286:0x048c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x04d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:346:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(androidx.constraintlayout.core.c r30, boolean r31, boolean r32, boolean r33, boolean r34, androidx.constraintlayout.core.g r35, androidx.constraintlayout.core.g r36, androidx.constraintlayout.core.widgets.f r37, boolean r38, androidx.constraintlayout.core.widgets.d r39, androidx.constraintlayout.core.widgets.d r40, int r41, int r42, int r43, int r44, float r45, boolean r46, boolean r47, boolean r48, boolean r49, boolean r50, int r51, int r52, int r53, int r54, float r55, boolean r56) {
        /*
            Method dump skipped, instruction units count: 1322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.g.e(androidx.constraintlayout.core.c, boolean, boolean, boolean, boolean, androidx.constraintlayout.core.g, androidx.constraintlayout.core.g, androidx.constraintlayout.core.widgets.f, boolean, androidx.constraintlayout.core.widgets.d, androidx.constraintlayout.core.widgets.d, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    public final void f(c cVar, g gVar, c cVar2, int i) {
        c cVar3;
        c cVar4;
        boolean z;
        c cVar5 = c.CENTER;
        if (cVar == cVar5) {
            if (cVar2 != cVar5) {
                c cVar6 = c.LEFT;
                if (cVar2 == cVar6 || cVar2 == c.RIGHT) {
                    f(cVar6, gVar, cVar2, 0);
                    f(c.RIGHT, gVar, cVar2, 0);
                    k(cVar5).a(gVar.k(cVar2), 0);
                    return;
                }
                c cVar7 = c.TOP;
                if (cVar2 == cVar7 || cVar2 == c.BOTTOM) {
                    f(cVar7, gVar, cVar2, 0);
                    f(c.BOTTOM, gVar, cVar2, 0);
                    k(cVar5).a(gVar.k(cVar2), 0);
                    return;
                }
                return;
            }
            c cVar8 = c.LEFT;
            d dVarK = k(cVar8);
            c cVar9 = c.RIGHT;
            d dVarK2 = k(cVar9);
            c cVar10 = c.TOP;
            d dVarK3 = k(cVar10);
            c cVar11 = c.BOTTOM;
            d dVarK4 = k(cVar11);
            boolean z2 = true;
            if ((dVarK == null || !dVarK.h()) && (dVarK2 == null || !dVarK2.h())) {
                f(cVar8, gVar, cVar8, 0);
                f(cVar9, gVar, cVar9, 0);
                z = true;
            } else {
                z = false;
            }
            if ((dVarK3 == null || !dVarK3.h()) && (dVarK4 == null || !dVarK4.h())) {
                f(cVar10, gVar, cVar10, 0);
                f(cVar11, gVar, cVar11, 0);
            } else {
                z2 = false;
            }
            if (z && z2) {
                k(cVar5).a(gVar.k(cVar5), 0);
                return;
            }
            if (z) {
                c cVar12 = c.CENTER_X;
                k(cVar12).a(gVar.k(cVar12), 0);
                return;
            } else {
                if (z2) {
                    c cVar13 = c.CENTER_Y;
                    k(cVar13).a(gVar.k(cVar13), 0);
                    return;
                }
                return;
            }
        }
        c cVar14 = c.CENTER_X;
        if (cVar == cVar14 && (cVar2 == (cVar4 = c.LEFT) || cVar2 == c.RIGHT)) {
            d dVarK5 = k(cVar4);
            d dVarK6 = gVar.k(cVar2);
            d dVarK7 = k(c.RIGHT);
            dVarK5.a(dVarK6, 0);
            dVarK7.a(dVarK6, 0);
            k(cVar14).a(dVarK6, 0);
            return;
        }
        c cVar15 = c.CENTER_Y;
        if (cVar == cVar15 && (cVar2 == (cVar3 = c.TOP) || cVar2 == c.BOTTOM)) {
            d dVarK8 = gVar.k(cVar2);
            k(cVar3).a(dVarK8, 0);
            k(c.BOTTOM).a(dVarK8, 0);
            k(cVar15).a(dVarK8, 0);
            return;
        }
        if (cVar == cVar14 && cVar2 == cVar14) {
            c cVar16 = c.LEFT;
            k(cVar16).a(gVar.k(cVar16), 0);
            c cVar17 = c.RIGHT;
            k(cVar17).a(gVar.k(cVar17), 0);
            k(cVar14).a(gVar.k(cVar2), 0);
            return;
        }
        if (cVar == cVar15 && cVar2 == cVar15) {
            c cVar18 = c.TOP;
            k(cVar18).a(gVar.k(cVar18), 0);
            c cVar19 = c.BOTTOM;
            k(cVar19).a(gVar.k(cVar19), 0);
            k(cVar15).a(gVar.k(cVar2), 0);
            return;
        }
        d dVarK9 = k(cVar);
        d dVarK10 = gVar.k(cVar2);
        if (dVarK9.i(dVarK10)) {
            c cVar20 = c.BASELINE;
            if (cVar == cVar20) {
                d dVarK11 = k(c.TOP);
                d dVarK12 = k(c.BOTTOM);
                if (dVarK11 != null) {
                    dVarK11.j();
                }
                if (dVarK12 != null) {
                    dVarK12.j();
                }
            } else if (cVar == c.TOP || cVar == c.BOTTOM) {
                d dVarK13 = k(cVar20);
                if (dVarK13 != null) {
                    dVarK13.j();
                }
                d dVarK14 = k(cVar5);
                if (dVarK14.f != dVarK10) {
                    dVarK14.j();
                }
                d dVarF = k(cVar).f();
                d dVarK15 = k(cVar15);
                if (dVarK15.h()) {
                    dVarF.j();
                    dVarK15.j();
                }
            } else if (cVar == c.LEFT || cVar == c.RIGHT) {
                d dVarK16 = k(cVar5);
                if (dVarK16.f != dVarK10) {
                    dVarK16.j();
                }
                d dVarF2 = k(cVar).f();
                d dVarK17 = k(cVar14);
                if (dVarK17.h()) {
                    dVarF2.j();
                    dVarK17.j();
                }
            }
            dVarK9.a(dVarK10, i);
        }
    }

    public final void g(d dVar, d dVar2, int i) {
        if (dVar.d == this) {
            f(dVar.e, dVar2.d, dVar2.e, i);
        }
    }

    public void h(g gVar, HashMap map) {
        this.p = gVar.p;
        this.q = gVar.q;
        this.s = gVar.s;
        this.t = gVar.t;
        int[] iArr = gVar.u;
        int i = iArr[0];
        int[] iArr2 = this.u;
        iArr2[0] = i;
        iArr2[1] = iArr[1];
        this.v = gVar.v;
        this.w = gVar.w;
        this.y = gVar.y;
        this.z = gVar.z;
        this.A = gVar.A;
        this.B = gVar.B;
        this.C = gVar.C;
        int[] iArr3 = gVar.D;
        this.D = Arrays.copyOf(iArr3, iArr3.length);
        this.E = gVar.E;
        this.F = gVar.F;
        this.G = gVar.G;
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.Q.j();
        this.R.j();
        this.V = (f[]) Arrays.copyOf(this.V, 2);
        this.W = this.W == null ? null : (g) map.get(gVar.W);
        this.X = gVar.X;
        this.Y = gVar.Y;
        this.Z = gVar.Z;
        this.a0 = gVar.a0;
        this.b0 = gVar.b0;
        this.c0 = gVar.c0;
        this.d0 = gVar.d0;
        this.e0 = gVar.e0;
        this.f0 = gVar.f0;
        this.g0 = gVar.g0;
        this.h0 = gVar.h0;
        this.i0 = gVar.i0;
        this.j0 = gVar.j0;
        this.k0 = gVar.k0;
        this.l0 = gVar.l0;
        this.m0 = gVar.m0;
        this.n0 = gVar.n0;
        float[] fArr = gVar.o0;
        float f = fArr[0];
        float[] fArr2 = this.o0;
        fArr2[0] = f;
        fArr2[1] = fArr[1];
        g[] gVarArr = gVar.p0;
        g gVar2 = gVarArr[0];
        g[] gVarArr2 = this.p0;
        gVarArr2[0] = gVar2;
        gVarArr2[1] = gVarArr[1];
        g[] gVarArr3 = gVar.q0;
        g gVar3 = gVarArr3[0];
        g[] gVarArr4 = this.q0;
        gVarArr4[0] = gVar3;
        gVarArr4[1] = gVarArr3[1];
        g gVar4 = gVar.r0;
        this.r0 = gVar4 == null ? null : (g) map.get(gVar4);
        g gVar5 = gVar.s0;
        this.s0 = gVar5 != null ? (g) map.get(gVar5) : null;
    }

    public final void i(androidx.constraintlayout.core.c cVar) {
        cVar.k(this.K);
        cVar.k(this.L);
        cVar.k(this.M);
        cVar.k(this.N);
        if (this.d0 > 0) {
            cVar.k(this.O);
        }
    }

    public final void j() {
        if (this.d == null) {
            androidx.constraintlayout.core.widgets.analyzer.n nVar = new androidx.constraintlayout.core.widgets.analyzer.n(this);
            nVar.h.e = androidx.constraintlayout.core.widgets.analyzer.g.LEFT;
            nVar.i.e = androidx.constraintlayout.core.widgets.analyzer.g.RIGHT;
            nVar.f = 0;
            this.d = nVar;
        }
        if (this.e == null) {
            q qVar = new q(this);
            androidx.constraintlayout.core.widgets.analyzer.h hVar = new androidx.constraintlayout.core.widgets.analyzer.h(qVar);
            qVar.k = hVar;
            qVar.l = null;
            qVar.h.e = androidx.constraintlayout.core.widgets.analyzer.g.TOP;
            qVar.i.e = androidx.constraintlayout.core.widgets.analyzer.g.BOTTOM;
            hVar.e = androidx.constraintlayout.core.widgets.analyzer.g.BASELINE;
            qVar.f = 1;
            this.e = qVar;
        }
    }

    public d k(c cVar) {
        switch (e.a[cVar.ordinal()]) {
            case 1:
                return this.K;
            case 2:
                return this.L;
            case 3:
                return this.M;
            case 4:
                return this.N;
            case 5:
                return this.O;
            case 6:
                return this.R;
            case 7:
                return this.P;
            case 8:
                return this.Q;
            default:
                okhttp3.internal.f.f(cVar.name());
            case 9:
                return null;
        }
    }

    public final f l(int i) {
        if (i == 0) {
            return this.V[0];
        }
        if (i == 1) {
            return this.V[1];
        }
        return null;
    }

    public final int m() {
        if (this.j0 == 8) {
            return 0;
        }
        return this.Y;
    }

    public final g n(int i) {
        d dVar;
        d dVar2;
        if (i != 0) {
            if (i == 1 && (dVar2 = (dVar = this.N).f) != null && dVar2.f == dVar) {
                return dVar2.d;
            }
            return null;
        }
        d dVar3 = this.M;
        d dVar4 = dVar3.f;
        if (dVar4 == null || dVar4.f != dVar3) {
            return null;
        }
        return dVar4.d;
    }

    public final g o(int i) {
        d dVar;
        d dVar2;
        if (i != 0) {
            if (i == 1 && (dVar2 = (dVar = this.L).f) != null && dVar2.f == dVar) {
                return dVar2.d;
            }
            return null;
        }
        d dVar3 = this.K;
        d dVar4 = dVar3.f;
        if (dVar4 == null || dVar4.f != dVar3) {
            return null;
        }
        return dVar4.d;
    }

    public void p(StringBuilder sb) {
        sb.append("  " + this.k + ":{\n");
        StringBuilder sb2 = new StringBuilder("    actualWidth:");
        sb2.append(this.X);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.Y);
        sb.append("\n");
        sb.append("    actualLeft:" + this.b0);
        sb.append("\n");
        sb.append("    actualTop:" + this.c0);
        sb.append("\n");
        r(sb, "left", this.K);
        r(sb, "top", this.L);
        r(sb, "right", this.M);
        r(sb, "bottom", this.N);
        r(sb, "baseline", this.O);
        r(sb, "centerX", this.P);
        r(sb, "centerY", this.Q);
        int i = this.X;
        int i2 = this.e0;
        int i3 = this.D[0];
        int i4 = this.v;
        int i5 = this.s;
        float f = this.x;
        f fVar = this.V[0];
        float[] fArr = this.o0;
        float f2 = fArr[0];
        q(sb, "    width", i, i2, i3, i4, i5, f, fVar);
        int i6 = this.Y;
        int i7 = this.f0;
        int i8 = this.D[1];
        int i9 = this.y;
        int i10 = this.t;
        float f3 = this.A;
        f fVar2 = this.V[1];
        float f4 = fArr[1];
        q(sb, "    height", i6, i7, i8, i9, i10, f3, fVar2);
        float f5 = this.Z;
        int i11 = this.a0;
        if (f5 != BitmapDescriptorFactory.HUE_RED) {
            sb.append("    dimensionRatio");
            sb.append(" :  [");
            sb.append(f5);
            sb.append(",");
            sb.append(i11);
            sb.append("");
            sb.append("],\n");
        }
        I(sb, "    horizontalBias", this.g0, 0.5f);
        I(sb, "    verticalBias", this.h0, 0.5f);
        J(sb, "    horizontalChainStyle", this.m0, 0);
        J(sb, "    verticalChainStyle", this.n0, 0);
        sb.append("  }");
    }

    public final int s() {
        if (this.j0 == 8) {
            return 0;
        }
        return this.X;
    }

    public final int t() {
        g gVar = this.W;
        return (gVar == null || !(gVar instanceof h)) ? this.b0 : ((h) gVar).C0 + this.b0;
    }

    public String toString() {
        String strD = "";
        StringBuilder sbF = b0.f("");
        if (this.l0 != null) {
            strD = b0.d(this.l0, " ", new StringBuilder("id: "));
        }
        sbF.append(strD);
        sbF.append("(");
        sbF.append(this.b0);
        sbF.append(", ");
        sbF.append(this.c0);
        sbF.append(") - (");
        sbF.append(this.X);
        sbF.append(" x ");
        return s.n(this.Y, ")", sbF);
    }

    public final int u() {
        g gVar = this.W;
        return (gVar == null || !(gVar instanceof h)) ? this.c0 : ((h) gVar).D0 + this.c0;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x003a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean v(int r5) {
        /*
            r4 = this;
            r0 = 2
            r1 = 0
            r2 = 1
            if (r5 != 0) goto L1b
            androidx.constraintlayout.core.widgets.d r5 = r4.K
            androidx.constraintlayout.core.widgets.d r5 = r5.f
            if (r5 == 0) goto Ld
            r5 = r2
            goto Le
        Ld:
            r5 = r1
        Le:
            androidx.constraintlayout.core.widgets.d r4 = r4.M
            androidx.constraintlayout.core.widgets.d r4 = r4.f
            if (r4 == 0) goto L16
            r4 = r2
            goto L17
        L16:
            r4 = r1
        L17:
            int r5 = r5 + r4
            if (r5 >= r0) goto L3b
            goto L3a
        L1b:
            androidx.constraintlayout.core.widgets.d r5 = r4.L
            androidx.constraintlayout.core.widgets.d r5 = r5.f
            if (r5 == 0) goto L23
            r5 = r2
            goto L24
        L23:
            r5 = r1
        L24:
            androidx.constraintlayout.core.widgets.d r3 = r4.N
            androidx.constraintlayout.core.widgets.d r3 = r3.f
            if (r3 == 0) goto L2c
            r3 = r2
            goto L2d
        L2c:
            r3 = r1
        L2d:
            int r5 = r5 + r3
            androidx.constraintlayout.core.widgets.d r4 = r4.O
            androidx.constraintlayout.core.widgets.d r4 = r4.f
            if (r4 == 0) goto L36
            r4 = r2
            goto L37
        L36:
            r4 = r1
        L37:
            int r5 = r5 + r4
            if (r5 >= r0) goto L3b
        L3a:
            return r2
        L3b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.g.v(int):boolean");
    }

    public final boolean w(int i, int i2) {
        d dVar;
        d dVar2;
        d dVar3;
        d dVar4;
        if (i == 0) {
            d dVar5 = this.K;
            d dVar6 = dVar5.f;
            if (dVar6 == null || !dVar6.c || (dVar4 = (dVar3 = this.M).f) == null || !dVar4.c) {
                return false;
            }
            return (dVar4.d() - dVar3.e()) - (dVar5.e() + dVar5.f.d()) >= i2;
        }
        d dVar7 = this.L;
        d dVar8 = dVar7.f;
        if (dVar8 == null || !dVar8.c || (dVar2 = (dVar = this.N).f) == null || !dVar2.c) {
            return false;
        }
        return (dVar2.d() - dVar.e()) - (dVar7.e() + dVar7.f.d()) >= i2;
    }

    public final void x(c cVar, g gVar, c cVar2, int i, int i2) {
        k(cVar).b(gVar.k(cVar2), i, i2, true);
    }

    public final boolean y(int i) {
        d dVar;
        d dVar2;
        int i2 = i * 2;
        d[] dVarArr = this.S;
        d dVar3 = dVarArr[i2];
        d dVar4 = dVar3.f;
        return (dVar4 == null || dVar4.f == dVar3 || (dVar2 = (dVar = dVarArr[i2 + 1]).f) == null || dVar2.f != dVar) ? false : true;
    }

    public final boolean z() {
        d dVar = this.K;
        d dVar2 = dVar.f;
        if (dVar2 != null && dVar2.f == dVar) {
            return true;
        }
        d dVar3 = this.M;
        d dVar4 = dVar3.f;
        return dVar4 != null && dVar4.f == dVar3;
    }

    public g(int i, int i2) {
        this.a = false;
        this.d = null;
        this.e = null;
        this.f = new boolean[]{true, true};
        this.g = true;
        this.h = -1;
        this.i = -1;
        this.j = new androidx.constraintlayout.core.state.n(this);
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = -1;
        this.q = -1;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = new int[2];
        this.v = 0;
        this.w = 0;
        this.x = 1.0f;
        this.y = 0;
        this.z = 0;
        this.A = 1.0f;
        this.B = -1;
        this.C = 1.0f;
        this.D = new int[]{Api.BaseClientBuilder.API_PRIORITY_OTHER, Api.BaseClientBuilder.API_PRIORITY_OTHER};
        this.E = Float.NaN;
        this.F = false;
        this.H = false;
        this.I = 0;
        this.J = 0;
        d dVar = new d(this, c.LEFT);
        this.K = dVar;
        d dVar2 = new d(this, c.TOP);
        this.L = dVar2;
        d dVar3 = new d(this, c.RIGHT);
        this.M = dVar3;
        d dVar4 = new d(this, c.BOTTOM);
        this.N = dVar4;
        d dVar5 = new d(this, c.BASELINE);
        this.O = dVar5;
        this.P = new d(this, c.CENTER_X);
        this.Q = new d(this, c.CENTER_Y);
        d dVar6 = new d(this, c.CENTER);
        this.R = dVar6;
        this.S = new d[]{dVar, dVar3, dVar2, dVar4, dVar5, dVar6};
        this.T = new ArrayList();
        this.U = new boolean[2];
        f fVar = f.FIXED;
        this.V = new f[]{fVar, fVar};
        this.W = null;
        this.Z = BitmapDescriptorFactory.HUE_RED;
        this.a0 = -1;
        this.d0 = 0;
        this.g0 = 0.5f;
        this.h0 = 0.5f;
        this.j0 = 0;
        this.k0 = false;
        this.l0 = null;
        this.m0 = 0;
        this.n0 = 0;
        this.o0 = new float[]{-1.0f, -1.0f};
        this.p0 = new g[]{null, null};
        this.q0 = new g[]{null, null};
        this.r0 = null;
        this.s0 = null;
        this.t0 = -1;
        this.u0 = -1;
        this.b0 = 0;
        this.c0 = 0;
        this.X = i;
        this.Y = i2;
        a();
    }
}
