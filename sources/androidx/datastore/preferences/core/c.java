package androidx.datastore.preferences.core;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements androidx.datastore.core.e {
    public final androidx.datastore.core.e a;

    public c(androidx.datastore.core.e eVar) {
        this.a = eVar;
    }

    @Override // androidx.datastore.core.e
    public final Object a(Function2 function2, Continuation continuation) {
        return this.a.a(new b(function2, null, 0), continuation);
    }

    @Override // androidx.datastore.core.e
    public final kotlinx.coroutines.flow.h getData() {
        return this.a.getData();
    }
}
