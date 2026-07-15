package ebk.ui.search2.srp.compose;

import ebk.data.entities.models.messagebox.v;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Set b;

    public /* synthetic */ h(int i, Set set) {
        this.a = i;
        this.b = set;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        Set set = this.b;
        switch (i) {
            case 0:
                return Boolean.valueOf(!set.contains((String) obj));
            default:
                v vVar = (v) obj;
                vVar.getClass();
                return set.contains(vVar.a) ? v.a(vVar, null, null, true, 0, 536862719) : vVar;
        }
    }
}
