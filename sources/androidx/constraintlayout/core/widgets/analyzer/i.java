package androidx.constraintlayout.core.widgets.analyzer;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class i extends h {
    public int m;

    public i(u uVar) {
        super(uVar);
        if (uVar instanceof n) {
            this.e = g.HORIZONTAL_DIMENSION;
        } else {
            this.e = g.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (e eVar : this.k) {
            eVar.a(eVar);
        }
    }
}
