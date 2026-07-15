package androidx.work;

import com.braze.l1;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends kotlin.coroutines.jvm.internal.i implements Function2 {
    public final /* synthetic */ int j;
    public int k;
    public final /* synthetic */ CoroutineWorker l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(CoroutineWorker coroutineWorker, Continuation continuation, int i) {
        super(2, continuation);
        this.j = i;
        this.l = coroutineWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation create(Object obj, Continuation continuation) {
        int i = this.j;
        CoroutineWorker coroutineWorker = this.l;
        switch (i) {
            case 0:
                return new g(coroutineWorker, continuation, 0);
            default:
                return new g(coroutineWorker, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.j;
        kotlin.c0 c0Var = kotlin.c0.a;
        kotlinx.coroutines.a0 a0Var = (kotlinx.coroutines.a0) obj;
        Continuation continuation = (Continuation) obj2;
        switch (i) {
            case 0:
                ((g) create(a0Var, continuation)).invokeSuspend(c0Var);
                return c0Var;
            default:
                return ((g) create(a0Var, continuation)).invokeSuspend(c0Var);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        switch (this.j) {
            case 0:
                int i = this.k;
                if (i == 0) {
                    kotlin.p.n(obj);
                    this.k = 1;
                    l1.a("Not implemented");
                } else {
                    if (i == 1) {
                        kotlin.p.n(obj);
                        return obj;
                    }
                    l1.a("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            default:
                kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
                int i2 = this.k;
                if (i2 == 0) {
                    kotlin.p.n(obj);
                    this.k = 1;
                    Object objA = this.l.a(this);
                    return objA == aVar ? aVar : objA;
                }
                if (i2 == 1) {
                    kotlin.p.n(obj);
                    return obj;
                }
                l1.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
