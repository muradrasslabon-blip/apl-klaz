package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements s0 {
    public final s0 a;
    public int b = 0;
    public int c = -1;
    public int d = -1;
    public Object e = null;

    public h(s0 s0Var) {
        this.a = s0Var;
    }

    @Override // androidx.recyclerview.widget.s0
    public final void a(int i, int i2) {
        int i3;
        if (this.b == 1 && i >= (i3 = this.c)) {
            int i4 = this.d;
            if (i <= i3 + i4) {
                this.d = i4 + i2;
                this.c = Math.min(i, i3);
                return;
            }
        }
        e();
        this.c = i;
        this.d = i2;
        this.b = 1;
    }

    @Override // androidx.recyclerview.widget.s0
    public final void b(int i, int i2) {
        int i3;
        if (this.b == 2 && (i3 = this.c) >= i && i3 <= i + i2) {
            this.d += i2;
            this.c = i;
        } else {
            e();
            this.c = i;
            this.d = i2;
            this.b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.s0
    public final void c(int i, int i2, Object obj) {
        int i3;
        int i4;
        int i5;
        if (this.b == 3 && i <= (i4 = this.d + (i3 = this.c)) && (i5 = i + i2) >= i3 && this.e == obj) {
            this.c = Math.min(i, i3);
            this.d = Math.max(i4, i5) - this.c;
            return;
        }
        e();
        this.c = i;
        this.d = i2;
        this.e = obj;
        this.b = 3;
    }

    @Override // androidx.recyclerview.widget.s0
    public final void d(int i, int i2) {
        e();
        this.a.d(i, i2);
    }

    public final void e() {
        int i = this.b;
        if (i == 0) {
            return;
        }
        s0 s0Var = this.a;
        if (i == 1) {
            s0Var.a(this.c, this.d);
        } else if (i == 2) {
            s0Var.b(this.c, this.d);
        } else if (i == 3) {
            s0Var.c(this.c, this.d, this.e);
        }
        this.e = null;
        this.b = 0;
    }
}
