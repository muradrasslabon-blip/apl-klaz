package androidx.arch.core.internal;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends f {
    public final HashMap e = new HashMap();

    @Override // androidx.arch.core.internal.f
    public final c b(Object obj) {
        return (c) this.e.get(obj);
    }

    @Override // androidx.arch.core.internal.f
    public final Object c(Object obj) {
        Object objC = super.c(obj);
        this.e.remove(obj);
        return objC;
    }
}
