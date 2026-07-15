package ebk.data.services.followed_users;

import kotlin.c0;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements kotlinx.coroutines.flow.h {
    public final /* synthetic */ int a;
    public final /* synthetic */ kotlinx.coroutines.flow.h b;
    public final /* synthetic */ String c;

    public /* synthetic */ e(kotlinx.coroutines.flow.h hVar, String str, int i) {
        this.a = i;
        this.b = hVar;
        this.c = str;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object collect(kotlinx.coroutines.flow.i iVar, Continuation continuation) {
        int i = this.a;
        c0 c0Var = c0.a;
        String str = this.c;
        kotlinx.coroutines.flow.h hVar = this.b;
        switch (i) {
            case 0:
                Object objCollect = hVar.collect(new ebk.core.navigator.d(iVar, str, 1), continuation);
                return objCollect == kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED ? objCollect : c0Var;
            case 1:
                Object objCollect2 = hVar.collect(new ebk.core.navigator.d(iVar, str, 2), continuation);
                return objCollect2 == kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED ? objCollect2 : c0Var;
            case 2:
                Object objCollect3 = hVar.collect(new ebk.core.navigator.d(iVar, str, 3), continuation);
                return objCollect3 == kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED ? objCollect3 : c0Var;
            default:
                Object objCollect4 = hVar.collect(new ebk.core.navigator.d(iVar, str, 4), continuation);
                return objCollect4 == kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED ? objCollect4 : c0Var;
        }
    }
}
