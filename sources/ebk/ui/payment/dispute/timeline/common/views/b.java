package ebk.ui.payment.dispute.timeline.common.views;

import kotlin.c0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Function0 {
    public final /* synthetic */ Function2 a;
    public final /* synthetic */ kotlinx.collections.immutable.b b;
    public final /* synthetic */ int c;

    public b(Function2 function2, kotlinx.collections.immutable.b bVar, int i) {
        this.a = function2;
        this.b = bVar;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.a.invoke(this.b, Integer.valueOf(this.c));
        return c0.a;
    }
}
