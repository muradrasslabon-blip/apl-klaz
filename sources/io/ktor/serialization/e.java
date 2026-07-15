package io.ktor.serialization;

import io.ktor.utils.io.t;
import kotlin.c0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.i;
import kotlin.jvm.functions.Function2;
import kotlin.p;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends i implements Function2 {
    public final /* synthetic */ int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ t l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(t tVar, Continuation continuation, int i) {
        super(2, continuation);
        this.j = i;
        this.l = tVar;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.j) {
            case 0:
                e eVar = new e(this.l, continuation, 0);
                eVar.k = obj;
                return eVar;
            default:
                e eVar2 = new e(this.l, continuation, 1);
                eVar2.k = obj;
                return eVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.j;
        c0 c0Var = c0.a;
        Continuation continuation = (Continuation) obj2;
        switch (i) {
        }
        return ((e) create(obj, continuation)).invokeSuspend(c0Var);
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        int i = this.j;
        boolean z = true;
        t tVar = this.l;
        Object obj2 = this.k;
        switch (i) {
            case 0:
                p.n(obj);
                if (obj2 == null && !tVar.i()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                p.n(obj);
                if (obj2 == null && !tVar.i()) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
