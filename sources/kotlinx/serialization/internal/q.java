package kotlinx.serialization.internal;

import java.lang.ref.SoftReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends ClassValue {
    @Override // java.lang.ClassValue
    public final Object computeValue(Class cls) {
        cls.getClass();
        s0 s0Var = new s0();
        s0Var.a = new SoftReference(null);
        return s0Var;
    }
}
