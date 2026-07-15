package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface y0 extends t {
    x0 H0(int i, int i2, Map map, Function1 function1, Function1 function12);

    default x0 m0(int i, int i2, Map map, Function1 function1) {
        return H0(i, i2, map, null, function1);
    }
}
