package ebk.ui.msgbox.conversations.ui;

import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;
    public final /* synthetic */ ebk.ui.msgbox.conversations.entities.view.a c;

    public /* synthetic */ j(b bVar, ebk.ui.msgbox.conversations.entities.view.a aVar, int i) {
        this.a = i;
        this.b = bVar;
        this.c = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        ebk.ui.msgbox.conversations.entities.view.a aVar = this.c;
        b bVar = this.b;
        switch (i) {
            case 0:
                bVar.K5(aVar.a);
                break;
            default:
                bVar.H3(aVar.a);
                break;
        }
        return c0Var;
    }
}
