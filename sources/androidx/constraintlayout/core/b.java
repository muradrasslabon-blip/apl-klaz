package androidx.constraintlayout.core;

import com.adyen.checkout.sessions.core.internal.p;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public final a d;
    public g a = null;
    public float b = BitmapDescriptorFactory.HUE_RED;
    public final ArrayList c = new ArrayList();
    public boolean e = false;

    public b(p pVar) {
        this.d = new a(this, pVar);
    }

    public final void a(c cVar, int i) {
        g gVarJ = cVar.j(i);
        a aVar = this.d;
        aVar.g(gVarJ, 1.0f);
        aVar.g(cVar.j(i), -1.0f);
    }

    public final void b(g gVar, g gVar2, g gVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        a aVar = this.d;
        if (z) {
            aVar.g(gVar, 1.0f);
            aVar.g(gVar2, -1.0f);
            aVar.g(gVar3, -1.0f);
        } else {
            aVar.g(gVar, -1.0f);
            aVar.g(gVar2, 1.0f);
            aVar.g(gVar3, 1.0f);
        }
    }

    public final void c(g gVar, g gVar2, g gVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        a aVar = this.d;
        if (z) {
            aVar.g(gVar, 1.0f);
            aVar.g(gVar2, -1.0f);
            aVar.g(gVar3, 1.0f);
        } else {
            aVar.g(gVar, -1.0f);
            aVar.g(gVar2, 1.0f);
            aVar.g(gVar3, -1.0f);
        }
    }

    public g d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.a == null && this.b == BitmapDescriptorFactory.HUE_RED && this.d.d() == 0;
    }

    public final g f(boolean[] zArr, g gVar) {
        f fVar;
        a aVar = this.d;
        int iD = aVar.d();
        g gVar2 = null;
        float f = 0.0f;
        for (int i = 0; i < iD; i++) {
            float f2 = aVar.f(i);
            if (f2 < BitmapDescriptorFactory.HUE_RED) {
                g gVarE = aVar.e(i);
                if ((zArr == null || !zArr[gVarE.b]) && gVarE != gVar && (((fVar = gVarE.i) == f.SLACK || fVar == f.ERROR) && f2 < f)) {
                    f = f2;
                    gVar2 = gVarE;
                }
            }
        }
        return gVar2;
    }

    public final void g(g gVar) {
        g gVar2 = this.a;
        a aVar = this.d;
        if (gVar2 != null) {
            aVar.g(gVar2, -1.0f);
            this.a.c = -1;
            this.a = null;
        }
        float fH = aVar.h(gVar, true) * (-1.0f);
        this.a = gVar;
        if (fH == 1.0f) {
            return;
        }
        this.b /= fH;
        int i = aVar.h;
        for (int i2 = 0; i != -1 && i2 < aVar.a; i2++) {
            float[] fArr = aVar.g;
            fArr[i] = fArr[i] / fH;
            i = aVar.f[i];
        }
    }

    public final void h(c cVar, g gVar, boolean z) {
        if (gVar.f) {
            a aVar = this.d;
            float fC = aVar.c(gVar);
            this.b = (gVar.e * fC) + this.b;
            aVar.h(gVar, z);
            if (z) {
                gVar.b(this);
            }
            if (aVar.d() == 0) {
                this.e = true;
                cVar.b = true;
            }
        }
    }

    public void i(c cVar, b bVar, boolean z) {
        a aVar = this.d;
        aVar.getClass();
        float fC = aVar.c(bVar.a);
        aVar.h(bVar.a, z);
        a aVar2 = bVar.d;
        int iD = aVar2.d();
        for (int i = 0; i < iD; i++) {
            g gVarE = aVar2.e(i);
            aVar.a(gVarE, aVar2.c(gVarE) * fC, z);
        }
        this.b = (bVar.b * fC) + this.b;
        if (z) {
            bVar.a.b(this);
        }
        if (this.a == null || aVar.d() != 0) {
            return;
        }
        this.e = true;
        cVar.b = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r10 = this;
            androidx.constraintlayout.core.g r0 = r10.a
            if (r0 != 0) goto L7
            java.lang.String r0 = "0"
            goto L17
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            androidx.constraintlayout.core.g r1 = r10.a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L17:
            java.lang.String r1 = " = "
            java.lang.String r0 = r0.concat(r1)
            float r1 = r10.b
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L35
            java.lang.StringBuilder r0 = androidx.camera.camera2.adapter.b0.f(r0)
            float r1 = r10.b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = r4
            goto L36
        L35:
            r1 = r3
        L36:
            androidx.constraintlayout.core.a r10 = r10.d
            int r5 = r10.d()
        L3c:
            if (r3 >= r5) goto L98
            androidx.constraintlayout.core.g r6 = r10.e(r3)
            if (r6 != 0) goto L45
            goto L95
        L45:
            float r7 = r10.f(r3)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L4e
            goto L95
        L4e:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L62
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L72
            java.lang.String r1 = "- "
            java.lang.String r0 = r0.concat(r1)
        L60:
            float r7 = r7 * r9
            goto L72
        L62:
            if (r8 <= 0) goto L6b
            java.lang.String r1 = " + "
            java.lang.String r0 = r0.concat(r1)
            goto L72
        L6b:
            java.lang.String r1 = " - "
            java.lang.String r0 = r0.concat(r1)
            goto L60
        L72:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L7d
            java.lang.String r0 = r0.concat(r6)
            goto L94
        L7d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L94:
            r1 = r4
        L95:
            int r3 = r3 + 1
            goto L3c
        L98:
            if (r1 != 0) goto La1
            java.lang.String r10 = "0.0"
            java.lang.String r10 = r0.concat(r10)
            return r10
        La1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.b.toString():java.lang.String");
    }
}
