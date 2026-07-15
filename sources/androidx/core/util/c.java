package androidx.core.util;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends androidx.constraintlayout.core.d {
    public final Object c;

    public c(int i) {
        super(i);
        this.c = new Object();
    }

    @Override // androidx.constraintlayout.core.d
    public final Object a() {
        Object objA;
        synchronized (this.c) {
            objA = super.a();
        }
        return objA;
    }

    @Override // androidx.constraintlayout.core.d
    public final boolean c(Object obj) {
        boolean zC;
        synchronized (this.c) {
            zC = super.c(obj);
        }
        return zC;
    }
}
