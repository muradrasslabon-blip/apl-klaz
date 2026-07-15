package io.ktor.util.pipeline;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.a0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e implements a0 {
    public final Object a;

    public e(Object obj) {
        obj.getClass();
        this.a = obj;
    }

    public abstract Object a(Object obj, kotlin.coroutines.jvm.internal.c cVar);

    public abstract Object b();

    public abstract Object c(Continuation continuation);

    public abstract Object d(Object obj, Continuation continuation);
}
