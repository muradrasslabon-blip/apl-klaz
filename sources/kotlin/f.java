package kotlin;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements h, Serializable {
    public final Object a;

    public f(Object obj) {
        this.a = obj;
    }

    @Override // kotlin.h
    public final Object getValue() {
        return this.a;
    }

    @Override // kotlin.h
    public final boolean isInitialized() {
        return true;
    }

    public final String toString() {
        return String.valueOf(this.a);
    }
}
