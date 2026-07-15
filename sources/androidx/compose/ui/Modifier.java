package androidx.compose.ui;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface Modifier {
    Object a(Object obj, Function2 function2);

    boolean b(Function1 function1);

    boolean h(Function1 function1);

    default Modifier j0(Modifier modifier) {
        return modifier == o.a ? this : new l(this, modifier);
    }
}
