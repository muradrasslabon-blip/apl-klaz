package androidx.compose.foundation.gestures;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface k3 {
    boolean a();

    default boolean b() {
        return true;
    }

    Object c(androidx.compose.foundation.s1 s1Var, Function2 function2, Continuation continuation);

    default boolean d() {
        return true;
    }

    float e(float f);
}
