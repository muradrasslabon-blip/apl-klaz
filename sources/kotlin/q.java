package kotlin;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function0;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q implements h, Serializable {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "b");
    public static final /* synthetic */ long d = io.ktor.util.collections.b.a.objectFieldOffset(q.class.getDeclaredField("b"));
    public volatile Function0 a;
    public volatile Object b;

    @Override // kotlin.h
    public final Object getValue() {
        q qVar;
        Object obj = this.b;
        z zVar = z.a;
        if (obj != zVar) {
            return obj;
        }
        Function0 function0 = this.a;
        if (function0 != null) {
            Object objInvoke = function0.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            while (true) {
                atomicReferenceFieldUpdater.getClass();
                Unsafe unsafe = io.ktor.util.collections.b.a;
                long j = d;
                qVar = this;
                if (unsafe.compareAndSwapObject(qVar, j, zVar, objInvoke)) {
                    qVar.a = null;
                    return objInvoke;
                }
                if (unsafe.getObjectVolatile(qVar, j) != zVar) {
                    break;
                }
                this = qVar;
            }
        } else {
            qVar = this;
        }
        return qVar.b;
    }

    @Override // kotlin.h
    public final boolean isInitialized() {
        return this.b != z.a;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
