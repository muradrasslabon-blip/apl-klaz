package kotlinx.coroutines.sync;

import com.braze.l1;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.f0;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends h implements a {
    public static final /* synthetic */ AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long k = io.ktor.util.collections.b.a.objectFieldOffset(c.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile;

    public c(boolean z) {
        super(1, z ? 1 : 0);
        this.owner$volatile = z ? null : d.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        r0.l(r1, r4.b);
     */
    @Override // kotlinx.coroutines.sync.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r4.tryLock()
            kotlin.c0 r1 = kotlin.c0.a
            if (r0 == 0) goto L9
            goto L3b
        L9:
            kotlin.coroutines.Continuation r5 = io.ktor.http.e0.f(r5)
            kotlinx.coroutines.l r5 = kotlinx.coroutines.f0.e(r5)
            kotlinx.coroutines.sync.b r0 = new kotlinx.coroutines.sync.b     // Catch: java.lang.Throwable -> L3c
            r0.<init>(r4, r5)     // Catch: java.lang.Throwable -> L3c
        L16:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = kotlinx.coroutines.sync.h.g     // Catch: java.lang.Throwable -> L3c
            int r2 = r2.getAndDecrement(r4)     // Catch: java.lang.Throwable -> L3c
            int r3 = r4.a     // Catch: java.lang.Throwable -> L3c
            if (r2 > r3) goto L16
            if (r2 <= 0) goto L28
            ebk.ui.plp.composables.e r4 = r4.b     // Catch: java.lang.Throwable -> L3c
            r0.l(r1, r4)     // Catch: java.lang.Throwable -> L3c
            goto L2e
        L28:
            boolean r2 = r4.c(r0)     // Catch: java.lang.Throwable -> L3c
            if (r2 == 0) goto L16
        L2e:
            java.lang.Object r4 = r5.s()
            kotlin.coroutines.intrinsics.a r5 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            if (r4 != r5) goto L37
            goto L38
        L37:
            r4 = r1
        L38:
            if (r4 != r5) goto L3b
            return r4
        L3b:
            return r1
        L3c:
            r4 = move-exception
            r5.C()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.c.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.sync.a
    public final boolean d() {
        return Math.max(h.g.get(this), 0) == 0;
    }

    @Override // kotlinx.coroutines.sync.a
    public final void e(Object obj) {
        while (this.d()) {
            j.getClass();
            Unsafe unsafe = io.ktor.util.collections.b.a;
            long j2 = k;
            Object objectVolatile = unsafe.getObjectVolatile(this, j2);
            com.auth0.android.util.a aVar = d.a;
            if (objectVolatile != aVar) {
                if (objectVolatile != obj && obj != null) {
                    com.google.gson.internal.b.p("This mutex is locked by ", objectVolatile, ", but ", obj, " is expected");
                    return;
                }
                while (true) {
                    Unsafe unsafe2 = io.ktor.util.collections.b.a;
                    c cVar = this;
                    if (unsafe2.compareAndSwapObject(cVar, k, objectVolatile, aVar)) {
                        cVar.f();
                        return;
                    } else {
                        if (unsafe2.getObjectVolatile(cVar, j2) != objectVolatile) {
                            this = cVar;
                            break;
                        }
                        this = cVar;
                    }
                }
            }
        }
        l1.a("This mutex is not locked");
    }

    public final int h() {
        int i;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h.g;
            int i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = this.a;
            if (i2 > i3) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i > i3) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i3));
            } else {
                if (i2 <= 0) {
                    return 1;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - 1)) {
                    j.getClass();
                    io.ktor.util.collections.b.a.putObjectVolatile(this, k, (Object) null);
                    return 0;
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(f0.d(this));
        sb.append("[isLocked=");
        sb.append(d());
        sb.append(",owner=");
        j.getClass();
        sb.append(io.ktor.util.collections.b.a.getObjectVolatile(this, k));
        sb.append(']');
        return sb.toString();
    }

    @Override // kotlinx.coroutines.sync.a
    public final boolean tryLock() {
        int iH = h();
        if (iH == 0) {
            return true;
        }
        if (iH == 1) {
            return false;
        }
        if (iH != 2) {
            l1.a("unexpected");
            return false;
        }
        com.google.gson.internal.b.j("This mutex is already locked by the specified owner: null");
        return false;
    }
}
