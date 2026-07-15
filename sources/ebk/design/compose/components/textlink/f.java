package ebk.design.compose.components.textlink;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public final ArrayList a = new ArrayList();

    public static void b(f fVar, String str, boolean z, Function0 function0, int i) {
        if ((i & 2) != 0) {
            z = true;
        }
        fVar.getClass();
        str.getClass();
        function0.getClass();
        fVar.a.add(new h(str, g.Default, z, false, function0));
    }

    public final void a(String str) {
        str.getClass();
        this.a.add(new i(str));
    }
}
