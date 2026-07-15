package ebk.data.local.db.msgbox;

import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ k b;
    public final /* synthetic */ androidx.sqlite.a c;

    public /* synthetic */ c(k kVar, androidx.sqlite.a aVar, int i) {
        this.a = i;
        this.b = kVar;
        this.c = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        c0 c0Var = c0.a;
        androidx.sqlite.a aVar = this.c;
        k kVar = this.b;
        androidx.collection.f fVar = (androidx.collection.f) obj;
        switch (i) {
            case 0:
                fVar.getClass();
                kVar.o(aVar, fVar);
                break;
            default:
                fVar.getClass();
                kVar.n(aVar, fVar);
                break;
        }
        return c0Var;
    }
}
