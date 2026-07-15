package androidx.compose.foundation.text.input;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import androidx.compose.foundation.text.input.internal.e0;
import androidx.compose.foundation.text.input.internal.n0;
import androidx.compose.foundation.text.input.internal.o0;
import androidx.compose.ui.text.t;
import androidx.compose.ui.text.z0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Appendable {
    public final c a;
    public final n0 b;
    public final o0 c;
    public e0 d;
    public long e;
    public z0 f;
    public androidx.compose.runtime.collection.b g;
    public kotlin.m h;

    public b(c cVar, e0 e0Var, c cVar2, n0 n0Var, int i) {
        androidx.compose.runtime.collection.b bVar = null;
        e0Var = (i & 2) != 0 ? null : e0Var;
        cVar2 = (i & 4) != 0 ? cVar : cVar2;
        n0Var = (i & 8) != 0 ? null : n0Var;
        this.a = cVar2;
        this.b = n0Var;
        o0 o0Var = new o0();
        o0Var.d = cVar;
        o0Var.b = -1;
        o0Var.c = -1;
        this.c = o0Var;
        this.d = e0Var != null ? new e0(e0Var) : null;
        long j = cVar.d;
        List list = cVar.a;
        this.e = j;
        this.f = cVar.e;
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            androidx.compose.ui.text.f[] fVarArr = new androidx.compose.ui.text.f[size];
            for (int i2 = 0; i2 < size; i2++) {
                fVarArr[i2] = (androidx.compose.ui.text.f) list.get(i2);
            }
            bVar = new androidx.compose.runtime.collection.b(fVarArr, size);
        }
        this.g = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.compose.foundation.text.input.c h(androidx.compose.foundation.text.input.b r9, long r10, androidx.compose.ui.text.z0 r12, int r13) {
        /*
            r0 = r13 & 1
            if (r0 == 0) goto L6
            long r10 = r9.e
        L6:
            r2 = r10
            r10 = r13 & 2
            if (r10 == 0) goto Ld
            androidx.compose.ui.text.z0 r12 = r9.f
        Ld:
            r4 = r12
            androidx.compose.runtime.collection.b r10 = r9.g
            r11 = 0
            if (r10 == 0) goto L22
            java.util.List r10 = r10.f()
            r12 = r10
            androidx.collection.k0 r12 = (androidx.collection.k0) r12
            boolean r12 = r12.isEmpty()
            if (r12 != 0) goto L22
            r6 = r10
            goto L23
        L22:
            r6 = r11
        L23:
            androidx.compose.foundation.text.input.c r0 = new androidx.compose.foundation.text.input.c
            androidx.compose.foundation.text.input.internal.o0 r9 = r9.c
            java.lang.String r1 = r9.toString()
            r5 = 0
            r8 = 8
            r7 = 0
            r0.<init>(r1, r2, r4, r5, r6, r7, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.b.h(androidx.compose.foundation.text.input.b, long, androidx.compose.ui.text.z0, int):androidx.compose.foundation.text.input.c");
    }

    public final e0 a() {
        e0 e0Var = this.d;
        if (e0Var != null) {
            return e0Var;
        }
        e0 e0Var2 = new e0((e0) null);
        this.d = e0Var2;
        return e0Var2;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence != null) {
            o0 o0Var = this.c;
            b(o0Var.length(), o0Var.length(), charSequence.length());
            o0Var.a(o0Var.length(), o0Var.length(), charSequence.length(), charSequence);
        }
        return this;
    }

    public final void b(int i, int i2, int i3) {
        int i4;
        e0 e0VarA = a();
        if (i != i2 || i3 != 0) {
            int iMin = Math.min(i, i2);
            int iMax = Math.max(i, i2);
            int i5 = i3 - (iMax - iMin);
            int i6 = 0;
            androidx.compose.foundation.text.input.internal.k kVar = null;
            boolean z = false;
            while (true) {
                androidx.compose.runtime.collection.b bVar = (androidx.compose.runtime.collection.b) e0VarA.b;
                if (i6 >= bVar.c) {
                    break;
                }
                androidx.compose.foundation.text.input.internal.k kVar2 = (androidx.compose.foundation.text.input.internal.k) bVar.a[i6];
                int i7 = kVar2.a;
                if ((iMin > i7 || i7 > iMax) && ((iMin > (i4 = kVar2.b) || i4 > iMax) && ((iMin > i4 || i7 > iMin) && (iMax > i4 || i7 > iMax)))) {
                    if (i7 > iMax && !z) {
                        e0VarA.q(kVar, iMin, iMax, i5);
                        z = true;
                    }
                    if (z) {
                        kVar2.a += i5;
                        kVar2.b += i5;
                    }
                    ((androidx.compose.runtime.collection.b) e0VarA.c).b(kVar2);
                } else if (kVar == null) {
                    kVar = kVar2;
                } else {
                    kVar.b = kVar2.b;
                    kVar.d = kVar2.d;
                }
                i6++;
            }
            if (!z) {
                e0VarA.q(kVar, iMin, iMax, i5);
            }
            androidx.compose.runtime.collection.b bVar2 = (androidx.compose.runtime.collection.b) e0VarA.b;
            e0VarA.b = (androidx.compose.runtime.collection.b) e0VarA.c;
            e0VarA.c = bVar2;
            bVar2.g();
        }
        n0 n0Var = this.b;
        if (n0Var != null) {
            n0Var.i(i, i2, i3);
        }
        this.e = n.b(i, i2, i3, this.e);
    }

    public final void c(int i, int i2, CharSequence charSequence) {
        int length = charSequence.length();
        if (i > i2) {
            androidx.compose.foundation.internal.a.a("Expected start=" + i + " <= end=" + i2);
        }
        if (length < 0) {
            androidx.compose.foundation.internal.a.a("Expected textStart=0 <= textEnd=" + length);
        }
        b(i, i2, length);
        this.c.a(i, i2, length, charSequence);
        f(null);
        this.h = null;
    }

    public final void d() {
        int length = this.c.length();
        c cVar = this.a;
        c(0, length, cVar.c.toString());
        g(cVar.d);
        a().r();
    }

    public final void e(int i, int i2, List list) {
        o0 o0Var = this.c;
        if (i < 0 || i > o0Var.length()) {
            com.google.gson.internal.b.i(o0Var.length(), s.z(i, "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > o0Var.length()) {
            com.google.gson.internal.b.i(o0Var.length(), s.z(i2, "end (", ") offset is outside of text region "));
            return;
        }
        if (i >= i2) {
            com.google.gson.internal.b.n(g1.m(i, i2, "Do not set reversed or empty range: ", " > "));
            return;
        }
        f(new z0(t.b(i, i2)));
        androidx.compose.runtime.collection.b bVar = this.g;
        if (bVar != null) {
            bVar.g();
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        if (this.g == null) {
            this.g = new androidx.compose.runtime.collection.b(new androidx.compose.ui.text.f[16], 0);
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            androidx.compose.ui.text.f fVar = (androidx.compose.ui.text.f) list.get(i3);
            androidx.compose.runtime.collection.b bVar2 = this.g;
            if (bVar2 != null) {
                bVar2.b(androidx.compose.ui.text.f.a(fVar, null, fVar.b + i, fVar.c + i, 9));
            }
        }
    }

    public final void f(z0 z0Var) {
        if (z0Var != null && !z0.d(z0Var.a)) {
            this.f = z0Var;
            return;
        }
        this.f = null;
        androidx.compose.runtime.collection.b bVar = this.g;
        if (bVar != null) {
            bVar.g();
        }
    }

    public final void g(long j) {
        long jB = t.b(0, this.c.length());
        if (!z0.a(jB, j)) {
            androidx.compose.foundation.internal.a.a("Expected " + ((Object) z0.i(j)) + " to be in " + ((Object) z0.i(jB)));
        }
        this.e = j;
        this.h = null;
    }

    public final String toString() {
        return this.c.toString();
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        o0 o0Var = this.c;
        b(o0Var.length(), o0Var.length(), 1);
        int length = o0Var.length();
        int length2 = o0Var.length();
        String strValueOf = String.valueOf(c);
        o0Var.a(length, length2, strValueOf.length(), strValueOf);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        if (charSequence != null) {
            o0 o0Var = this.c;
            b(o0Var.length(), o0Var.length(), i2 - i);
            int length = o0Var.length();
            int length2 = o0Var.length();
            CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
            o0Var.a(length, length2, charSequenceSubSequence.length(), charSequenceSubSequence);
        }
        return this;
    }
}
