package androidx.compose.foundation.text.handwriting;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.c0;
import androidx.compose.ui.node.n;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final n a = new n();

    public static final Modifier a(Modifier modifier, boolean z, boolean z2, Function0 function0) {
        if (!z || !d.a) {
            return modifier;
        }
        if (z2) {
            modifier = modifier.j0(new c0(a));
        }
        return modifier.j0(new a(function0));
    }
}
