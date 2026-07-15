package ebk.data.remote.remote_config;

import kotlin.c0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.i;
import kotlin.jvm.functions.Function2;
import kotlin.p;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends i implements Function2 {
    public final /* synthetic */ int j;
    public /* synthetic */ boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i, int i2, Continuation continuation) {
        super(i, continuation);
        this.j = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.j) {
            case 0:
                a aVar = new a(2, 0, continuation);
                aVar.k = ((Boolean) obj).booleanValue();
                return aVar;
            case 1:
                a aVar2 = new a(2, 1, continuation);
                aVar2.k = ((Boolean) obj).booleanValue();
                return aVar2;
            default:
                a aVar3 = new a(2, 2, continuation);
                aVar3.k = ((Boolean) obj).booleanValue();
                return aVar3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.j;
        c0 c0Var = c0.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        Continuation continuation = (Continuation) obj2;
        switch (i) {
        }
        return ((a) create(bool, continuation)).invokeSuspend(c0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        int i = this.j;
        boolean z = this.k;
        switch (i) {
            case 0:
                p.n(obj);
                break;
            case 1:
                p.n(obj);
                break;
            default:
                p.n(obj);
                break;
        }
        return Boolean.valueOf(z);
    }
}
