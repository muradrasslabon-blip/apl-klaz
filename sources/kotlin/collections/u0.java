package kotlin.collections;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class u0 extends b {
    public int c;
    public int d;
    public final /* synthetic */ v0 e;

    public u0(v0 v0Var) {
        this.e = v0Var;
        this.c = v0Var.d;
        this.d = v0Var.c;
    }

    @Override // kotlin.collections.b
    public final void a() {
        int i = this.c;
        if (i == 0) {
            this.a = 2;
            return;
        }
        v0 v0Var = this.e;
        Object[] objArr = v0Var.a;
        int i2 = this.d;
        this.b = objArr[i2];
        this.a = 1;
        this.d = (i2 + 1) % v0Var.b;
        this.c = i - 1;
    }
}
