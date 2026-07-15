package kotlinx.atomicfu;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "a");
    public static final /* synthetic */ long c = io.ktor.util.collections.b.a.objectFieldOffset(d.class.getDeclaredField("a"));
    public volatile Object a;

    public final boolean a(Object obj, Object obj2) {
        while (true) {
            b.getClass();
            Unsafe unsafe = io.ktor.util.collections.b.a;
            long j = c;
            d dVar = this;
            Object obj3 = obj;
            Object obj4 = obj2;
            if (unsafe.compareAndSwapObject(dVar, j, obj3, obj4)) {
                return true;
            }
            if (unsafe.getObjectVolatile(dVar, j) != obj3) {
                return false;
            }
            this = dVar;
            obj = obj3;
            obj2 = obj4;
        }
    }

    public final Object b(Object obj) {
        b.getClass();
        return io.ktor.util.collections.b.a.getAndSetObject(this, c, obj);
    }

    public final String toString() {
        return String.valueOf(this.a);
    }
}
