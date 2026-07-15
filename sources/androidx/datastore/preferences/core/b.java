package androidx.datastore.preferences.core;

import com.braze.l1;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.c0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.i;
import kotlin.jvm.functions.Function2;
import kotlin.p;
import kotlinx.coroutines.a0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends i implements Function2 {
    public final /* synthetic */ int j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Function2 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Function2 function2, Continuation continuation, int i) {
        super(2, continuation);
        this.j = i;
        this.m = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation create(Object obj, Continuation continuation) {
        int i = this.j;
        Function2 function2 = this.m;
        switch (i) {
            case 0:
                b bVar = new b(function2, continuation, 0);
                bVar.l = obj;
                return bVar;
            case 1:
                b bVar2 = new b(function2, continuation, 1);
                bVar2.l = obj;
                return bVar2;
            case 2:
                b bVar3 = new b(function2, continuation, 2);
                bVar3.l = obj;
                return bVar3;
            default:
                b bVar4 = new b(function2, continuation, 3);
                bVar4.l = obj;
                return bVar4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.j;
        c0 c0Var = c0.a;
        switch (i) {
        }
        return ((b) create((a0) obj, (Continuation) obj2)).invokeSuspend(c0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        int i = this.j;
        Function2 function2 = this.m;
        switch (i) {
            case 0:
                kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
                int i2 = this.k;
                if (i2 == 0) {
                    p.n(obj);
                    f fVar = (f) this.l;
                    this.k = 1;
                    obj = function2.invoke(fVar, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i2 != 1) {
                        l1.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    p.n(obj);
                }
                f fVar2 = (f) obj;
                fVar2.getClass();
                ((AtomicBoolean) ((a) fVar2).b.b).set(true);
                return fVar2;
            case 1:
                kotlin.coroutines.intrinsics.a aVar2 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
                int i3 = this.k;
                if (i3 == 0) {
                    p.n(obj);
                    a aVarC = ((f) this.l).c();
                    this.l = aVarC;
                    this.k = 1;
                    return function2.invoke(aVarC, this) == aVar2 ? aVar2 : aVarC;
                }
                if (i3 != 1) {
                    l1.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                a aVar3 = (a) this.l;
                p.n(obj);
                return aVar3;
            case 2:
                kotlin.coroutines.intrinsics.a aVar4 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
                int i4 = this.k;
                if (i4 == 0) {
                    p.n(obj);
                    a0 a0Var = (a0) this.l;
                    this.k = 1;
                    if (function2.invoke(a0Var, this) == aVar4) {
                        return aVar4;
                    }
                } else {
                    if (i4 != 1) {
                        l1.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    p.n(obj);
                }
                return c0.a;
            default:
                a0 a0Var2 = (a0) this.l;
                kotlin.coroutines.intrinsics.a aVar5 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
                int i5 = this.k;
                if (i5 != 0) {
                    if (i5 == 1) {
                        p.n(obj);
                        return obj;
                    }
                    l1.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                p.n(obj);
                this.l = null;
                this.k = 1;
                Object objInvoke = function2.invoke(a0Var2, this);
                return objInvoke == aVar5 ? aVar5 : objInvoke;
        }
    }
}
