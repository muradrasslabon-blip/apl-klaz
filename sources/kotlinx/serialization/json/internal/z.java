package kotlinx.serialization.json.internal;

import com.braze.l1;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends kotlin.coroutines.jvm.internal.h implements kotlin.jvm.functions.n {
    public int k;
    public /* synthetic */ kotlin.b l;
    public final /* synthetic */ androidx.appcompat.widget.a m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(androidx.appcompat.widget.a aVar, Continuation continuation) {
        super(3, continuation);
        this.m = aVar;
    }

    @Override // kotlin.jvm.functions.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        z zVar = new z(this.m, (Continuation) obj3);
        zVar.l = (kotlin.b) obj;
        return zVar.invokeSuspend(kotlin.c0.a);
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) {
        androidx.appcompat.widget.a aVar = this.m;
        androidx.compose.runtime.snapshots.z zVar = (androidx.compose.runtime.snapshots.z) aVar.c;
        kotlin.b bVar = this.l;
        kotlin.coroutines.intrinsics.a aVar2 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        int i = this.k;
        if (i == 0) {
            kotlin.p.n(obj);
            byte bX = zVar.x();
            if (bX == 1) {
                return aVar.g(true);
            }
            if (bX == 0) {
                return aVar.g(false);
            }
            if (bX != 6) {
                if (bX == 8) {
                    return aVar.f();
                }
                androidx.compose.runtime.snapshots.z.s(zVar, "Can't begin reading element, unexpected token", 0, null, 6);
                throw null;
            }
            this.l = null;
            this.k = 1;
            obj = androidx.appcompat.widget.a.c(aVar, bVar, this);
            if (obj == aVar2) {
                return aVar2;
            }
        } else {
            if (i != 1) {
                l1.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.p.n(obj);
        }
        return (kotlinx.serialization.json.n) obj;
    }
}
