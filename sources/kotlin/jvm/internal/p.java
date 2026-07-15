package kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class p implements i, Serializable {
    public final int a;

    public p(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.internal.i
    public final int getArity() {
        return this.a;
    }

    public final String toString() {
        k0.a.getClass();
        return l0.a(this);
    }
}
