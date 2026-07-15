package androidx.collection;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c1 extends kotlin.collections.l0 {
    public int a;
    public final /* synthetic */ b1 b;

    public c1(b1 b1Var) {
        this.b = b1Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b.f();
    }

    @Override // kotlin.collections.l0
    public final int nextInt() {
        int i = this.a;
        this.a = i + 1;
        return this.b.d(i);
    }
}
