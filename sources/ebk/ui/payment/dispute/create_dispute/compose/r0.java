package ebk.ui.payment.dispute.create_dispute.compose;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ kotlinx.collections.immutable.b b;

    public /* synthetic */ r0(int i, kotlinx.collections.immutable.b bVar) {
        this.a = i;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        kotlinx.collections.immutable.b bVar = this.b;
        switch (i) {
            case 0:
                bVar.get(((Number) obj).intValue());
                break;
            default:
                bVar.get(((Number) obj).intValue());
                break;
        }
        return null;
    }
}
