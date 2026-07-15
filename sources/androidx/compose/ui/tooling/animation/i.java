package androidx.compose.ui.tooling.animation;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public final Function1 a;
    public final LinkedHashSet b = new LinkedHashSet();

    public i(Function1 function1) {
        this.a = function1;
    }

    public abstract void a(ArrayList arrayList);

    public abstract boolean b(androidx.compose.ui.tooling.data.d dVar);
}
