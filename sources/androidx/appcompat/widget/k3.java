package androidx.appcompat.widget;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Toolbar b;

    public /* synthetic */ k3(Toolbar toolbar, int i) {
        this.a = i;
        this.b = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Toolbar toolbar = this.b;
        switch (i) {
            case 0:
                m3 m3Var = toolbar.N;
                androidx.appcompat.view.menu.r rVar = m3Var == null ? null : m3Var.b;
                if (rVar != null) {
                    rVar.collapseActionView();
                }
                break;
            default:
                toolbar.n();
                break;
        }
    }
}
