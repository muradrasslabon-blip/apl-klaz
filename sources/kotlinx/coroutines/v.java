package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class v implements kotlin.coroutines.e {
    public final Function1 a;
    public final kotlin.coroutines.e b;

    public v(kotlin.coroutines.e eVar, Function1 function1) {
        eVar.getClass();
        this.a = function1;
        this.b = eVar instanceof v ? ((v) eVar).b : eVar;
    }
}
