package ebk.ui.payment.status.track_and_trace;

import kotlin.c0;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ d b;

    public /* synthetic */ a(d dVar, int i) {
        this.a = i;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        d dVar = this.b;
        switch (i) {
            case 0:
                i[] iVarArr = d.d;
                return new g(dVar);
            default:
                i[] iVarArr2 = d.d;
                ((g) dVar.b.getValue()).a.dismissAllowingStateLoss();
                return c0.a;
        }
    }
}
