package androidx.constraintlayout.core;

import com.adyen.checkout.sessions.core.internal.p;
import com.confiant.android.sdk.h5;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static boolean q = false;
    public final e d;
    public final p m;
    public b p;
    public int a = 1000;
    public boolean b = false;
    public int c = 0;
    public int e = 32;
    public int f = 32;
    public boolean h = false;
    public boolean[] i = new boolean[32];
    public int j = 1;
    public int k = 0;
    public int l = 32;
    public g[] n = new g[1000];
    public int o = 0;
    public b[] g = new b[32];

    public c() {
        s();
        p pVar = new p();
        pVar.a = new d();
        pVar.b = new d();
        pVar.c = new g[32];
        this.m = pVar;
        e eVar = new e(pVar);
        eVar.f = new g[UserVerificationMethods.USER_VERIFY_PATTERN];
        eVar.g = new g[UserVerificationMethods.USER_VERIFY_PATTERN];
        eVar.h = 0;
        eVar.i = new h5(eVar);
        this.d = eVar;
        this.p = new b(pVar);
    }

    public static int n(Object obj) {
        g gVar = ((androidx.constraintlayout.core.widgets.d) obj).i;
        if (gVar != null) {
            return (int) (gVar.e + 0.5f);
        }
        return 0;
    }

    public final g a(f fVar) {
        d dVar = (d) this.m.b;
        int i = dVar.b;
        Object obj = null;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = dVar.a;
            Object obj2 = objArr[i2];
            objArr[i2] = null;
            dVar.b = i2;
            obj = obj2;
        }
        g gVar = (g) obj;
        if (gVar == null) {
            gVar = new g(fVar);
            gVar.i = fVar;
        } else {
            gVar.c();
            gVar.i = fVar;
        }
        int i3 = this.o;
        int i4 = this.a;
        if (i3 >= i4) {
            int i5 = i4 * 2;
            this.a = i5;
            this.n = (g[]) Arrays.copyOf(this.n, i5);
        }
        g[] gVarArr = this.n;
        int i6 = this.o;
        this.o = i6 + 1;
        gVarArr[i6] = gVar;
        return gVar;
    }

    public final void b(g gVar, g gVar2, int i, float f, g gVar3, g gVar4, int i2, int i3) {
        b bVarL = l();
        if (gVar2 == gVar3) {
            bVarL.d.g(gVar, 1.0f);
            bVarL.d.g(gVar4, 1.0f);
            bVarL.d.g(gVar2, -2.0f);
        } else {
            a aVar = bVarL.d;
            if (f == 0.5f) {
                aVar.g(gVar, 1.0f);
                bVarL.d.g(gVar2, -1.0f);
                bVarL.d.g(gVar3, -1.0f);
                bVarL.d.g(gVar4, 1.0f);
                if (i > 0 || i2 > 0) {
                    bVarL.b = (-i) + i2;
                }
            } else if (f <= BitmapDescriptorFactory.HUE_RED) {
                aVar.g(gVar, -1.0f);
                bVarL.d.g(gVar2, 1.0f);
                bVarL.b = i;
            } else if (f >= 1.0f) {
                aVar.g(gVar4, -1.0f);
                bVarL.d.g(gVar3, 1.0f);
                bVarL.b = -i2;
            } else {
                float f2 = 1.0f - f;
                aVar.g(gVar, f2 * 1.0f);
                bVarL.d.g(gVar2, f2 * (-1.0f));
                bVarL.d.g(gVar3, (-1.0f) * f);
                bVarL.d.g(gVar4, 1.0f * f);
                if (i > 0 || i2 > 0) {
                    bVarL.b = (i2 * f) + ((-i) * f2);
                }
            }
        }
        if (i3 != 8) {
            bVarL.a(this, i3);
        }
        c(bVarL);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(androidx.constraintlayout.core.b r18) {
        /*
            Method dump skipped, instruction units count: 457
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.c.c(androidx.constraintlayout.core.b):void");
    }

    public final void d(g gVar, int i) {
        int i2 = gVar.c;
        if (i2 == -1) {
            gVar.d(this, i);
            for (int i3 = 0; i3 < this.c + 1; i3++) {
                g gVar2 = ((g[]) this.m.c)[i3];
            }
            return;
        }
        if (i2 == -1) {
            b bVarL = l();
            bVarL.a = gVar;
            float f = i;
            gVar.e = f;
            bVarL.b = f;
            bVarL.e = true;
            c(bVarL);
            return;
        }
        b bVar = this.g[i2];
        if (bVar.e) {
            bVar.b = i;
            return;
        }
        if (bVar.d.d() == 0) {
            bVar.e = true;
            bVar.b = i;
            return;
        }
        b bVarL2 = l();
        if (i < 0) {
            bVarL2.b = i * (-1);
            bVarL2.d.g(gVar, 1.0f);
        } else {
            bVarL2.b = i;
            bVarL2.d.g(gVar, -1.0f);
        }
        c(bVarL2);
    }

    public final void e(g gVar, g gVar2, int i, int i2) {
        if (i2 == 8 && gVar2.f && gVar.c == -1) {
            gVar.d(this, gVar2.e + i);
            return;
        }
        b bVarL = l();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            bVarL.b = i;
        }
        a aVar = bVarL.d;
        if (z) {
            aVar.g(gVar, 1.0f);
            bVarL.d.g(gVar2, -1.0f);
        } else {
            aVar.g(gVar, -1.0f);
            bVarL.d.g(gVar2, 1.0f);
        }
        if (i2 != 8) {
            bVarL.a(this, i2);
        }
        c(bVarL);
    }

    public final void f(g gVar, g gVar2, int i, int i2) {
        b bVarL = l();
        g gVarM = m();
        gVarM.d = 0;
        bVarL.b(gVar, gVar2, gVarM, i);
        if (i2 != 8) {
            bVarL.d.g(j(i2), (int) (bVarL.d.c(gVarM) * (-1.0f)));
        }
        c(bVarL);
    }

    public final void g(g gVar, g gVar2, int i, int i2) {
        b bVarL = l();
        g gVarM = m();
        gVarM.d = 0;
        bVarL.c(gVar, gVar2, gVarM, i);
        if (i2 != 8) {
            bVarL.d.g(j(i2), (int) (bVarL.d.c(gVarM) * (-1.0f)));
        }
        c(bVarL);
    }

    public final void h(b bVar) {
        int i;
        if (bVar.e) {
            bVar.a.d(this, bVar.b);
        } else {
            b[] bVarArr = this.g;
            int i2 = this.k;
            bVarArr[i2] = bVar;
            g gVar = bVar.a;
            gVar.c = i2;
            this.k = i2 + 1;
            gVar.e(this, bVar);
        }
        if (this.b) {
            int i3 = 0;
            while (i3 < this.k) {
                if (this.g[i3] == null) {
                    System.out.println("WTF");
                }
                b bVar2 = this.g[i3];
                if (bVar2 != null && bVar2.e) {
                    bVar2.a.d(this, bVar2.b);
                    ((d) this.m.a).b(bVar2);
                    this.g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.k;
                        if (i4 >= i) {
                            break;
                        }
                        b[] bVarArr2 = this.g;
                        int i6 = i4 - 1;
                        b bVar3 = bVarArr2[i4];
                        bVarArr2[i6] = bVar3;
                        g gVar2 = bVar3.a;
                        if (gVar2.c == i4) {
                            gVar2.c = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.g[i5] = null;
                    }
                    this.k = i - 1;
                    i3--;
                }
                i3++;
            }
            this.b = false;
        }
    }

    public final void i() {
        for (int i = 0; i < this.k; i++) {
            b bVar = this.g[i];
            bVar.a.e = bVar.b;
        }
    }

    public final g j(int i) {
        if (this.j + 1 >= this.f) {
            o();
        }
        g gVarA = a(f.ERROR);
        float[] fArr = gVarA.h;
        int i2 = this.c + 1;
        this.c = i2;
        this.j++;
        gVarA.b = i2;
        gVarA.d = i;
        ((g[]) this.m.c)[i2] = gVarA;
        e eVar = this.d;
        eVar.i.b = gVarA;
        Arrays.fill(fArr, BitmapDescriptorFactory.HUE_RED);
        fArr[gVarA.d] = 1.0f;
        eVar.j(gVarA);
        return gVarA;
    }

    public final g k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.j + 1 >= this.f) {
            o();
        }
        if (!(obj instanceof androidx.constraintlayout.core.widgets.d)) {
            return null;
        }
        androidx.constraintlayout.core.widgets.d dVar = (androidx.constraintlayout.core.widgets.d) obj;
        g gVar = dVar.i;
        if (gVar == null) {
            dVar.k();
            gVar = dVar.i;
        }
        int i = gVar.b;
        p pVar = this.m;
        if (i != -1 && i <= this.c && ((g[]) pVar.c)[i] != null) {
            return gVar;
        }
        if (i != -1) {
            gVar.c();
        }
        int i2 = this.c + 1;
        this.c = i2;
        this.j++;
        gVar.b = i2;
        gVar.i = f.UNRESTRICTED;
        ((g[]) pVar.c)[i2] = gVar;
        return gVar;
    }

    public final b l() {
        Object obj;
        p pVar = this.m;
        d dVar = (d) pVar.a;
        int i = dVar.b;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = dVar.a;
            obj = objArr[i2];
            objArr[i2] = null;
            dVar.b = i2;
        } else {
            obj = null;
        }
        b bVar = (b) obj;
        if (bVar == null) {
            return new b(pVar);
        }
        bVar.a = null;
        bVar.d.b();
        bVar.b = BitmapDescriptorFactory.HUE_RED;
        bVar.e = false;
        return bVar;
    }

    public final g m() {
        if (this.j + 1 >= this.f) {
            o();
        }
        g gVarA = a(f.SLACK);
        int i = this.c + 1;
        this.c = i;
        this.j++;
        gVarA.b = i;
        ((g[]) this.m.c)[i] = gVarA;
        return gVarA;
    }

    public final void o() {
        int i = this.e * 2;
        this.e = i;
        this.g = (b[]) Arrays.copyOf(this.g, i);
        p pVar = this.m;
        pVar.c = (g[]) Arrays.copyOf((g[]) pVar.c, this.e);
        int i2 = this.e;
        this.i = new boolean[i2];
        this.f = i2;
        this.l = i2;
    }

    public final void p() {
        e eVar = this.d;
        if (eVar.e()) {
            i();
            return;
        }
        if (!this.h) {
            q(eVar);
            return;
        }
        for (int i = 0; i < this.k; i++) {
            if (!this.g[i].e) {
                q(eVar);
                return;
            }
        }
        i();
    }

    public final void q(e eVar) {
        int i = 0;
        while (true) {
            if (i >= this.k) {
                break;
            }
            b bVar = this.g[i];
            if (bVar.a.i != f.UNRESTRICTED) {
                float f = bVar.b;
                float f2 = BitmapDescriptorFactory.HUE_RED;
                if (f < BitmapDescriptorFactory.HUE_RED) {
                    boolean z = false;
                    int i2 = 0;
                    while (!z) {
                        i2++;
                        float f3 = Float.MAX_VALUE;
                        int i3 = -1;
                        int i4 = -1;
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < this.k) {
                            b bVar2 = this.g[i5];
                            if (bVar2.a.i != f.UNRESTRICTED && !bVar2.e && bVar2.b < f2) {
                                int iD = bVar2.d.d();
                                int i7 = 0;
                                while (i7 < iD) {
                                    g gVarE = bVar2.d.e(i7);
                                    float fC = bVar2.d.c(gVarE);
                                    if (fC > f2) {
                                        for (int i8 = 0; i8 < 9; i8++) {
                                            float f4 = gVarE.g[i8] / fC;
                                            if ((f4 < f3 && i8 == i6) || i8 > i6) {
                                                i6 = i8;
                                                i4 = gVarE.b;
                                                i3 = i5;
                                                f3 = f4;
                                            }
                                        }
                                    }
                                    i7++;
                                    f2 = BitmapDescriptorFactory.HUE_RED;
                                }
                            }
                            i5++;
                            f2 = BitmapDescriptorFactory.HUE_RED;
                        }
                        if (i3 != -1) {
                            b bVar3 = this.g[i3];
                            bVar3.a.c = -1;
                            bVar3.g(((g[]) this.m.c)[i4]);
                            g gVar = bVar3.a;
                            gVar.c = i3;
                            gVar.e(this, bVar3);
                        } else {
                            z = true;
                        }
                        if (i2 > this.j / 2) {
                            z = true;
                        }
                        f2 = BitmapDescriptorFactory.HUE_RED;
                    }
                }
            }
            i++;
        }
        r(eVar);
        i();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0093 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(androidx.constraintlayout.core.b r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = 0
            r3 = r2
        L6:
            int r4 = r0.j
            if (r3 >= r4) goto L11
            boolean[] r4 = r0.i
            r4[r3] = r2
            int r3 = r3 + 1
            goto L6
        L11:
            r3 = r2
            r4 = r3
        L13:
            if (r3 != 0) goto Lb0
            r5 = 1
            int r4 = r4 + r5
            int r6 = r0.j
            int r6 = r6 * 2
            if (r4 < r6) goto L1f
            goto Lb0
        L1f:
            androidx.constraintlayout.core.g r6 = r1.a
            if (r6 == 0) goto L29
            boolean[] r7 = r0.i
            int r6 = r6.b
            r7[r6] = r5
        L29:
            boolean[] r6 = r0.i
            androidx.constraintlayout.core.g r6 = r1.d(r6)
            if (r6 == 0) goto L3d
            boolean[] r7 = r0.i
            int r8 = r6.b
            boolean r9 = r7[r8]
            if (r9 == 0) goto L3b
            goto Lb0
        L3b:
            r7[r8] = r5
        L3d:
            if (r6 == 0) goto Lac
            r7 = -1
            r8 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r9 = r2
            r10 = r7
        L45:
            int r11 = r0.k
            if (r9 >= r11) goto L97
            androidx.constraintlayout.core.b[] r11 = r0.g
            r11 = r11[r9]
            androidx.constraintlayout.core.g r12 = r11.a
            androidx.constraintlayout.core.f r12 = r12.i
            androidx.constraintlayout.core.f r13 = androidx.constraintlayout.core.f.UNRESTRICTED
            if (r12 != r13) goto L56
            goto L93
        L56:
            boolean r12 = r11.e
            if (r12 == 0) goto L5b
            goto L93
        L5b:
            androidx.constraintlayout.core.a r12 = r11.d
            int r13 = r12.h
            if (r13 != r7) goto L62
            goto L7b
        L62:
            r14 = r2
        L63:
            if (r13 == r7) goto L7b
            int r15 = r12.a
            if (r14 >= r15) goto L7b
            int[] r15 = r12.e
            r15 = r15[r13]
            int r2 = r6.b
            if (r15 != r2) goto L73
            r2 = r5
            goto L7c
        L73:
            int[] r2 = r12.f
            r13 = r2[r13]
            int r14 = r14 + 1
            r2 = 0
            goto L63
        L7b:
            r2 = 0
        L7c:
            if (r2 == 0) goto L93
            androidx.constraintlayout.core.a r2 = r11.d
            float r2 = r2.c(r6)
            r12 = 0
            int r12 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r12 >= 0) goto L93
            float r11 = r11.b
            float r11 = -r11
            float r11 = r11 / r2
            int r2 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r2 >= 0) goto L93
            r10 = r9
            r8 = r11
        L93:
            int r9 = r9 + 1
            r2 = 0
            goto L45
        L97:
            if (r10 <= r7) goto Lad
            androidx.constraintlayout.core.b[] r2 = r0.g
            r2 = r2[r10]
            androidx.constraintlayout.core.g r5 = r2.a
            r5.c = r7
            r2.g(r6)
            androidx.constraintlayout.core.g r5 = r2.a
            r5.c = r10
            r5.e(r0, r2)
            goto Lad
        Lac:
            r3 = r5
        Lad:
            r2 = 0
            goto L13
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.c.r(androidx.constraintlayout.core.b):void");
    }

    public final void s() {
        for (int i = 0; i < this.k; i++) {
            b bVar = this.g[i];
            if (bVar != null) {
                ((d) this.m.a).b(bVar);
            }
            this.g[i] = null;
        }
    }

    public final void t() {
        p pVar;
        int i = 0;
        while (true) {
            pVar = this.m;
            g[] gVarArr = (g[]) pVar.c;
            if (i >= gVarArr.length) {
                break;
            }
            g gVar = gVarArr[i];
            if (gVar != null) {
                gVar.c();
            }
            i++;
        }
        d dVar = (d) pVar.b;
        g[] gVarArr2 = this.n;
        int length = this.o;
        dVar.getClass();
        if (length > gVarArr2.length) {
            length = gVarArr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            g gVar2 = gVarArr2[i2];
            int i3 = dVar.b;
            Object[] objArr = dVar.a;
            if (i3 < objArr.length) {
                objArr[i3] = gVar2;
                dVar.b = i3 + 1;
            }
        }
        this.o = 0;
        Arrays.fill((g[]) pVar.c, (Object) null);
        this.c = 0;
        e eVar = this.d;
        eVar.h = 0;
        eVar.b = BitmapDescriptorFactory.HUE_RED;
        this.j = 1;
        for (int i4 = 0; i4 < this.k; i4++) {
            b bVar = this.g[i4];
        }
        s();
        this.k = 0;
        this.p = new b(pVar);
    }
}
