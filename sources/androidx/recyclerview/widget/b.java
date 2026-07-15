package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements s0 {
    public final Object a;

    public /* synthetic */ b(Object obj) {
        this.a = obj;
    }

    @Override // androidx.recyclerview.widget.s0
    public void a(int i, int i2) {
        ((a1) this.a).notifyItemRangeInserted(i, i2);
    }

    @Override // androidx.recyclerview.widget.s0
    public void b(int i, int i2) {
        ((a1) this.a).notifyItemRangeRemoved(i, i2);
    }

    @Override // androidx.recyclerview.widget.s0
    public void c(int i, int i2, Object obj) {
        ((a1) this.a).notifyItemRangeChanged(i, i2, obj);
    }

    @Override // androidx.recyclerview.widget.s0
    public void d(int i, int i2) {
        ((a1) this.a).notifyItemMoved(i, i2);
    }
}
