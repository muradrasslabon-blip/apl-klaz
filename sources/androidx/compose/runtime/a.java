package androidx.compose.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements d {
    public final Object a;
    public final ArrayList b = new ArrayList();
    public Object c;

    public a(Object obj) {
        this.a = obj;
        this.c = obj;
    }

    public final void a() {
        this.b.clear();
        this.c = this.a;
        b();
    }

    public abstract void b();

    @Override // androidx.compose.runtime.d
    public final Object j() {
        return this.c;
    }

    @Override // androidx.compose.runtime.d
    public final void o(Object obj) {
        this.b.add(this.c);
        this.c = obj;
    }

    @Override // androidx.compose.runtime.d
    public final void w() {
        this.c = this.b.remove(r0.size() - 1);
    }
}
