package androidx.lifecycle.viewmodel;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends CreationExtras {
    public e(CreationExtras creationExtras) {
        creationExtras.getClass();
        LinkedHashMap linkedHashMap = creationExtras.a;
        linkedHashMap.getClass();
        this.a.putAll(linkedHashMap);
    }

    @Override // androidx.lifecycle.viewmodel.CreationExtras
    public final Object a(b bVar) {
        return this.a.get(bVar);
    }

    public /* synthetic */ e(int i) {
        this(a.b);
    }
}
