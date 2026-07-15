package kotlin.coroutines;

import com.braze.l1;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.n;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements Continuation, kotlin.coroutines.jvm.internal.d {
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "result");
    public static final /* synthetic */ long c = io.ktor.util.collections.b.a.objectFieldOffset(h.class.getDeclaredField("result"));
    public final Continuation a;
    private volatile Object result;

    public h(Continuation continuation, kotlin.coroutines.intrinsics.a aVar) {
        this.a = continuation;
        this.result = aVar;
    }

    public final Object b() {
        Object obj = this.result;
        kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.UNDECIDED;
        if (obj == aVar) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            kotlin.coroutines.intrinsics.a aVar2 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
            while (true) {
                atomicReferenceFieldUpdater.getClass();
                Unsafe unsafe = io.ktor.util.collections.b.a;
                long j = c;
                h hVar = this;
                if (unsafe.compareAndSwapObject(hVar, j, aVar, aVar2)) {
                    return kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
                }
                if (unsafe.getObjectVolatile(hVar, j) != aVar) {
                    obj = hVar.result;
                    break;
                }
                this = hVar;
            }
        }
        if (obj == kotlin.coroutines.intrinsics.a.RESUMED) {
            return kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
        }
        if (obj instanceof n) {
            throw ((n) obj).a;
        }
        return obj;
    }

    @Override // kotlin.coroutines.jvm.internal.d
    public final kotlin.coroutines.jvm.internal.d getCallerFrame() {
        Continuation continuation = this.a;
        if (continuation instanceof kotlin.coroutines.jvm.internal.d) {
            return (kotlin.coroutines.jvm.internal.d) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final f getContext() {
        return this.a.getContext();
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        h hVar;
        Object obj2;
        Unsafe unsafe;
        long j;
        while (true) {
            Object obj3 = this.result;
            kotlin.coroutines.intrinsics.a aVar = kotlin.coroutines.intrinsics.a.UNDECIDED;
            if (obj3 == aVar) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
                while (true) {
                    atomicReferenceFieldUpdater.getClass();
                    Unsafe unsafe2 = io.ktor.util.collections.b.a;
                    long j2 = c;
                    hVar = this;
                    obj2 = obj;
                    if (unsafe2.compareAndSwapObject(hVar, j2, aVar, obj2)) {
                        return;
                    }
                    if (unsafe2.getObjectVolatile(hVar, j2) != aVar) {
                        break;
                    }
                    this = hVar;
                    obj = obj2;
                }
            } else {
                hVar = this;
                obj2 = obj;
                kotlin.coroutines.intrinsics.a aVar2 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED;
                if (obj3 != aVar2) {
                    l1.a("Already resumed");
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = b;
                kotlin.coroutines.intrinsics.a aVar3 = kotlin.coroutines.intrinsics.a.RESUMED;
                do {
                    atomicReferenceFieldUpdater2.getClass();
                    unsafe = io.ktor.util.collections.b.a;
                    j = c;
                    if (unsafe.compareAndSwapObject(hVar, j, aVar2, aVar3)) {
                        hVar.a.resumeWith(obj2);
                        return;
                    }
                } while (unsafe.getObjectVolatile(hVar, j) == aVar2);
            }
            this = hVar;
            obj = obj2;
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.a;
    }
}
