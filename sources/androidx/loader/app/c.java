package androidx.loader.app;

import androidx.lifecycle.n0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements n0 {
    public final androidx.loader.content.e a;
    public final a b;
    public boolean c = false;

    public c(androidx.loader.content.e eVar, a aVar) {
        this.a = eVar;
        this.b = aVar;
    }

    @Override // androidx.lifecycle.n0
    public final void a(Object obj) {
        this.b.onLoadFinished(this.a, obj);
        this.c = true;
    }

    public final String toString() {
        return this.b.toString();
    }
}
