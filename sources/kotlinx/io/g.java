package kotlinx.io;

import com.braze.l1;
import kotlin.collections.q;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g {
    public final byte[] a;
    public int b;
    public int c;
    public f d;
    public boolean e;
    public g f;
    public g g;

    public g() {
        this.a = new byte[8192];
        this.e = true;
        this.d = null;
    }

    public final int a() {
        return this.a.length - this.c;
    }

    public final int b() {
        return this.c - this.b;
    }

    public final byte c(int i) {
        return this.a[this.b + i];
    }

    public final g d() {
        g gVar = this.f;
        g gVar2 = this.g;
        if (gVar2 != null) {
            gVar2.getClass();
            gVar2.f = this.f;
        }
        g gVar3 = this.f;
        if (gVar3 != null) {
            gVar3.getClass();
            gVar3.g = this.g;
        }
        this.f = null;
        this.g = null;
        return gVar;
    }

    public final void e(g gVar) {
        gVar.getClass();
        gVar.g = this;
        gVar.f = this.f;
        g gVar2 = this.f;
        if (gVar2 != null) {
            gVar2.g = gVar;
        }
        this.f = gVar;
    }

    public final g f() {
        f fVar = this.d;
        if (fVar == null) {
            g gVar = h.a;
            fVar = new f();
            this.d = fVar;
        }
        int i = this.b;
        int i2 = this.c;
        f.b.incrementAndGet(fVar);
        return new g(this.a, i, i2, fVar);
    }

    public final void g(g gVar, int i) {
        gVar.getClass();
        if (!gVar.e) {
            l1.a("only owner can write");
            return;
        }
        if (gVar.c + i > 8192) {
            f fVar = gVar.d;
            if (fVar != null && fVar.a > 0) {
                okhttp3.internal.f.m();
                return;
            }
            int i2 = gVar.c;
            int i3 = gVar.b;
            if ((i2 + i) - i3 > 8192) {
                okhttp3.internal.f.m();
                return;
            }
            byte[] bArr = gVar.a;
            q.e(0, i3, i2, bArr, bArr);
            gVar.c -= gVar.b;
            gVar.b = 0;
        }
        byte[] bArr2 = this.a;
        byte[] bArr3 = gVar.a;
        int i4 = gVar.c;
        int i5 = this.b;
        q.e(i4, i5, i5 + i, bArr2, bArr3);
        gVar.c += i;
        this.b += i;
    }

    public g(byte[] bArr, int i, int i2, f fVar) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = fVar;
        this.e = false;
    }
}
