package androidx.compose.ui;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements Modifier {
    public static final /* synthetic */ o a = new o();

    @Override // androidx.compose.ui.Modifier
    public final boolean b(Function1 function1) {
        return true;
    }

    @Override // androidx.compose.ui.Modifier
    public final boolean h(Function1 function1) {
        return false;
    }

    public final String toString() {
        return "Modifier";
    }

    @Override // androidx.compose.ui.Modifier
    public final Modifier j0(Modifier modifier) {
        return modifier;
    }

    @Override // androidx.compose.ui.Modifier
    public final Object a(Object obj, Function2 function2) {
        return obj;
    }
}
