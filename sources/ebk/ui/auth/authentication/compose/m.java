package ebk.ui.auth.authentication.compose;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements ebk.util.extensions.m {
    public final /* synthetic */ int a;
    public final /* synthetic */ ebk.ui.auth.authentication.vm.u b;

    public /* synthetic */ m(ebk.ui.auth.authentication.vm.u uVar, int i) {
        this.a = i;
        this.b = uVar;
    }

    @Override // ebk.util.extensions.m
    public final void onPause() {
        switch (this.a) {
            case 0:
                this.b.D();
                break;
            default:
                this.b.D();
                break;
        }
    }
}
