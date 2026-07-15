package okio;

import com.braze.l1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public a0 f;
    public a0 g;

    public a0(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        bArr.getClass();
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final a0 a() {
        a0 a0Var = this.f;
        if (a0Var == this) {
            a0Var = null;
        }
        a0 a0Var2 = this.g;
        a0Var2.getClass();
        a0Var2.f = this.f;
        a0 a0Var3 = this.f;
        a0Var3.getClass();
        a0Var3.g = this.g;
        this.f = null;
        this.g = null;
        return a0Var;
    }

    public final void b(a0 a0Var) {
        a0Var.getClass();
        a0Var.g = this;
        a0Var.f = this.f;
        a0 a0Var2 = this.f;
        a0Var2.getClass();
        a0Var2.g = a0Var;
        this.f = a0Var;
    }

    public final a0 c() {
        this.d = true;
        return new a0(this.a, this.b, this.c, true, false);
    }

    public final void d(a0 a0Var, int i) {
        a0Var.getClass();
        byte[] bArr = a0Var.a;
        if (!a0Var.e) {
            l1.a("only owner can write");
            return;
        }
        int i2 = a0Var.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (a0Var.d) {
                okhttp3.internal.f.m();
                return;
            }
            int i4 = a0Var.b;
            if (i3 - i4 > 8192) {
                okhttp3.internal.f.m();
                return;
            } else {
                kotlin.collections.q.e(0, i4, i2, bArr, bArr);
                a0Var.c -= a0Var.b;
                a0Var.b = 0;
            }
        }
        int i5 = a0Var.c;
        int i6 = this.b;
        kotlin.collections.q.e(i5, i6, i6 + i, this.a, bArr);
        a0Var.c += i;
        this.b += i;
    }

    public a0() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }
}
