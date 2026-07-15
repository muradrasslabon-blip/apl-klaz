package androidx.compose.ui.tooling.data;

import androidx.compose.ui.unit.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends d {
    public final Object h;
    public final List i;

    public e(Object obj, Object obj2, k kVar, ArrayList arrayList, List list, ArrayList arrayList2) {
        super(obj, null, null, null, kVar, arrayList, arrayList2);
        this.h = obj2;
        this.i = list;
    }

    @Override // androidx.compose.ui.tooling.data.d
    public final List a() {
        return this.i;
    }
}
