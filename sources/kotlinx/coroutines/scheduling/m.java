package kotlinx.coroutines.scheduling;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.j0;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m {
    public final AtomicReferenceArray a = new AtomicReferenceArray(UserVerificationMethods.USER_VERIFY_PATTERN);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "lastScheduledTask$volatile");
    public static final /* synthetic */ long f = io.ktor.util.collections.b.a.objectFieldOffset(m.class.getDeclaredField("lastScheduledTask$volatile"));
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(m.class, "producerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(m.class, "consumerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(m.class, "blockingTasksInBuffer$volatile");

    public final i a(i iVar, boolean z) {
        if (z) {
            return b(iVar);
        }
        b.getClass();
        i iVar2 = (i) io.ktor.util.collections.b.a.getAndSetObject(this, f, iVar);
        if (iVar2 == null) {
            return null;
        }
        return b(iVar2);
    }

    public final i b(i iVar) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = c;
        if (atomicIntegerFieldUpdater.get(this) - d.get(this) == 127) {
            return iVar;
        }
        if (iVar.b) {
            e.incrementAndGet(this);
        }
        int i = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            if (atomicReferenceArray.get(i) == null) {
                atomicReferenceArray.lazySet(i, iVar);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final int c() {
        b.getClass();
        Object objectVolatile = io.ktor.util.collections.b.a.getObjectVolatile(this, f);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = d;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = c;
        return objectVolatile != null ? (atomicIntegerFieldUpdater2.get(this) - atomicIntegerFieldUpdater.get(this)) + 1 : atomicIntegerFieldUpdater2.get(this) - atomicIntegerFieldUpdater.get(this);
    }

    public final void d(g gVar) {
        b.getClass();
        i iVar = (i) io.ktor.util.collections.b.a.getAndSetObject(this, f, (Object) null);
        if (iVar != null) {
            gVar.a(iVar);
        }
        while (true) {
            i iVarF = f();
            if (iVarF == null) {
                return;
            } else {
                gVar.a(iVarF);
            }
        }
    }

    public final i e() {
        b.getClass();
        i iVar = (i) io.ktor.util.collections.b.a.getAndSetObject(this, f, (Object) null);
        return iVar == null ? f() : iVar;
    }

    public final i f() {
        i iVar;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = d;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i - c.get(this) == 0) {
                return null;
            }
            int i2 = i & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1) && (iVar = (i) this.a.getAndSet(i2, null)) != null) {
                if (iVar.b) {
                    e.decrementAndGet(this);
                }
                return iVar;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        r9 = kotlinx.coroutines.scheduling.m.d.get(r4);
        r1 = kotlinx.coroutines.scheduling.m.c.get(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        if (r9 == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
    
        if (kotlinx.coroutines.scheduling.m.e.get(r4) != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        r1 = r1 - 1;
        r2 = r4.h(r1, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        if (r2 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:
    
        r4 = r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlinx.coroutines.scheduling.i g() {
        /*
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.scheduling.m.b
            r0.getClass()
            sun.misc.Unsafe r0 = io.ktor.util.collections.b.a
            long r1 = kotlinx.coroutines.scheduling.m.f
            java.lang.Object r0 = r0.getObjectVolatile(r9, r1)
            r7 = r0
            kotlinx.coroutines.scheduling.i r7 = (kotlinx.coroutines.scheduling.i) r7
            r0 = 1
            if (r7 != 0) goto L15
        L13:
            r4 = r9
            goto L30
        L15:
            boolean r3 = r7.b
            if (r3 != r0) goto L13
        L19:
            sun.misc.Unsafe r3 = io.ktor.util.collections.b.a
            long r5 = kotlinx.coroutines.scheduling.m.f
            r8 = 0
            r4 = r9
            boolean r9 = r3.compareAndSwapObject(r4, r5, r7, r8)
            if (r9 == 0) goto L26
            return r7
        L26:
            java.lang.Object r9 = r3.getObjectVolatile(r4, r1)
            if (r9 == r7) goto L2e
            r9 = r4
            goto L0
        L2e:
            r9 = r4
            goto L19
        L30:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r9 = kotlinx.coroutines.scheduling.m.d
            int r9 = r9.get(r4)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = kotlinx.coroutines.scheduling.m.c
            int r1 = r1.get(r4)
        L3c:
            if (r9 == r1) goto L50
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = kotlinx.coroutines.scheduling.m.e
            int r2 = r2.get(r4)
            if (r2 != 0) goto L47
            goto L50
        L47:
            int r1 = r1 + (-1)
            kotlinx.coroutines.scheduling.i r2 = r4.h(r1, r0)
            if (r2 == 0) goto L3c
            return r2
        L50:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.m.g():kotlinx.coroutines.scheduling.i");
    }

    public final i h(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        i iVar = (i) atomicReferenceArray.get(i2);
        if (iVar != null && iVar.b == z) {
            while (!atomicReferenceArray.compareAndSet(i2, iVar, null)) {
                if (atomicReferenceArray.get(i2) != iVar) {
                }
            }
            if (z) {
                e.decrementAndGet(this);
            }
            return iVar;
        }
        return null;
    }

    public final long i(int i, j0 j0Var) {
        m mVar;
        while (true) {
            b.getClass();
            Unsafe unsafe = io.ktor.util.collections.b.a;
            long j = f;
            i iVar = (i) unsafe.getObjectVolatile(this, j);
            if (iVar == null) {
                return -2L;
            }
            if (((iVar.b ? 1 : 2) & i) == 0) {
                return -2L;
            }
            k.f.getClass();
            long jNanoTime = System.nanoTime() - iVar.a;
            long j2 = k.b;
            if (jNanoTime < j2) {
                return j2 - jNanoTime;
            }
            while (true) {
                Unsafe unsafe2 = io.ktor.util.collections.b.a;
                mVar = this;
                if (unsafe2.compareAndSwapObject(mVar, f, iVar, (Object) null)) {
                    j0Var.a = iVar;
                    return -1L;
                }
                if (unsafe2.getObjectVolatile(mVar, j) != iVar) {
                    break;
                }
                this = mVar;
            }
            this = mVar;
        }
    }
}
