package ebk.ui.user_profile.public_profile.vm;

import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ p b;

    public /* synthetic */ h(p pVar, int i) {
        this.a = i;
        this.b = pVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        p pVar = this.b;
        switch (i) {
            case 0:
                pVar.q6(true);
                break;
            case 1:
                pVar.q6(false);
                break;
            case 2:
                pVar.r6(true);
                break;
            default:
                pVar.r6(false);
                break;
        }
        return c0Var;
    }
}
