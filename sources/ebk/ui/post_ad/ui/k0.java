package ebk.ui.post_ad.ui;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ j0 b;

    public /* synthetic */ k0(j0 j0Var, int i) {
        this.a = i;
        this.b = j0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        kotlin.c0 c0Var = kotlin.c0.a;
        j0 j0Var = this.b;
        switch (i) {
            case 0:
                j0Var.P3();
                break;
            case 1:
                j0Var.Y2(ebk.data.entities.models.ad.u0.OFFERED);
                break;
            case 2:
                j0Var.Y2(ebk.data.entities.models.ad.u0.WANTED);
                break;
            default:
                j0Var.Y0();
                break;
        }
        return c0Var;
    }
}
