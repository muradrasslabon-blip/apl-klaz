package androidx.compose.material3.internal;

import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements androidx.lifecycle.a0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ b(Function1 function1, int i) {
        this.a = i;
        this.b = function1;
    }

    @Override // androidx.lifecycle.a0
    public final void e(LifecycleOwner lifecycleOwner, androidx.lifecycle.t tVar) {
        int i = this.a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                function1.invoke(tVar);
                break;
            case 1:
                function1.invoke(tVar);
                break;
            default:
                function1.invoke(tVar);
                break;
        }
    }
}
