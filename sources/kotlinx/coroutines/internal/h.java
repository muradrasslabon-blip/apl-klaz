package kotlinx.coroutines.internal;

import androidx.transition.l0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.f0;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class h {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b;
    public static final /* synthetic */ AtomicReferenceFieldUpdater c;
    public static final /* synthetic */ long d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = io.ktor.util.collections.b.a;
        d = unsafe.objectFieldOffset(h.class.getDeclaredField("_next$volatile"));
        b = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_prev$volatile");
        e = unsafe.objectFieldOffset(h.class.getDeclaredField("_prev$volatile"));
        c = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_removedRef$volatile");
        f = unsafe.objectFieldOffset(h.class.getDeclaredField("_removedRef$volatile"));
    }

    public static h i(h hVar) {
        while (hVar.n()) {
            b.getClass();
            hVar = (h) io.ktor.util.collections.b.a.getObjectVolatile(hVar, e);
        }
        return hVar;
    }

    public final boolean e(h hVar, int i) {
        h hVarM;
        do {
            hVarM = m();
            if (hVarM instanceof g) {
                return (((g) hVarM).g & i) == 0 && hVarM.e(hVar, i);
            }
        } while (!hVarM.f(hVar, this));
        return true;
    }

    public final boolean f(h hVar, h hVar2) {
        b.getClass();
        Unsafe unsafe = io.ktor.util.collections.b.a;
        unsafe.putObjectVolatile(hVar, e, this);
        a.getClass();
        long j = d;
        unsafe.putObjectVolatile(hVar, j, hVar2);
        while (true) {
            Unsafe unsafe2 = io.ktor.util.collections.b.a;
            h hVar3 = this;
            h hVar4 = hVar;
            h hVar5 = hVar2;
            if (unsafe2.compareAndSwapObject(hVar3, d, hVar5, hVar4)) {
                hVar4.j(hVar5);
                return true;
            }
            if (unsafe2.getObjectVolatile(hVar3, j) != hVar5) {
                return false;
            }
            this = hVar3;
            hVar2 = hVar5;
            hVar = hVar4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        r9 = r4;
        r10 = r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(kotlinx.coroutines.x1 r10) {
        /*
            r9 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.internal.h.b
            r0.getClass()
            sun.misc.Unsafe r0 = io.ktor.util.collections.b.a
            long r1 = kotlinx.coroutines.internal.h.e
            r0.putObjectVolatile(r10, r1, r9)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.internal.h.a
            r1.getClass()
            long r1 = kotlinx.coroutines.internal.h.d
            r0.putObjectVolatile(r10, r1, r9)
        L16:
            java.lang.Object r0 = r9.k()
            if (r0 == r9) goto L1d
            return
        L1d:
            sun.misc.Unsafe r3 = io.ktor.util.collections.b.a
            long r5 = kotlinx.coroutines.internal.h.d
            r7 = r9
            r4 = r9
            r8 = r10
            boolean r9 = r3.compareAndSwapObject(r4, r5, r7, r8)
            if (r9 == 0) goto L2e
            r8.j(r4)
            return
        L2e:
            java.lang.Object r9 = r3.getObjectVolatile(r4, r1)
            if (r9 == r4) goto L37
            r9 = r4
            r10 = r8
            goto L16
        L37:
            r9 = r4
            r10 = r8
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.h.g(kotlinx.coroutines.x1):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlinx.coroutines.internal.h h() {
        /*
            r15 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.internal.h.b
            r0.getClass()
            sun.misc.Unsafe r0 = io.ktor.util.collections.b.a
            long r1 = kotlinx.coroutines.internal.h.e
            java.lang.Object r0 = r0.getObjectVolatile(r15, r1)
            r7 = r0
            kotlinx.coroutines.internal.h r7 = (kotlinx.coroutines.internal.h) r7
            r0 = 0
            r9 = r0
            r8 = r7
        L13:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = kotlinx.coroutines.internal.h.a
            r3.getClass()
            if (r8 == 0) goto L85
            sun.misc.Unsafe r3 = io.ktor.util.collections.b.a
            long r4 = kotlinx.coroutines.internal.h.d
            java.lang.Object r6 = r3.getObjectVolatile(r8, r4)
            if (r6 != r15) goto L40
            if (r7 != r8) goto L27
            goto L34
        L27:
            sun.misc.Unsafe r3 = io.ktor.util.collections.b.a
            long r5 = kotlinx.coroutines.internal.h.e
            r4 = r15
            boolean r15 = r3.compareAndSwapObject(r4, r5, r7, r8)
            r14 = r7
            r7 = r4
            if (r15 == 0) goto L35
        L34:
            return r8
        L35:
            java.lang.Object r15 = r3.getObjectVolatile(r7, r1)
            if (r15 == r14) goto L3d
        L3b:
            r15 = r7
            goto L0
        L3d:
            r15 = r7
            r7 = r14
            goto L27
        L40:
            r14 = r7
            r7 = r15
            boolean r15 = r7.n()
            if (r15 == 0) goto L49
            return r0
        L49:
            boolean r15 = r6 instanceof kotlinx.coroutines.internal.m
            if (r15 == 0) goto L7c
            if (r9 == 0) goto L6c
            kotlinx.coroutines.internal.m r6 = (kotlinx.coroutines.internal.m) r6
            kotlinx.coroutines.internal.h r13 = r6.a
        L53:
            r12 = r8
            sun.misc.Unsafe r8 = io.ktor.util.collections.b.a
            long r10 = kotlinx.coroutines.internal.h.d
            boolean r15 = r8.compareAndSwapObject(r9, r10, r12, r13)
            r3 = r8
            r8 = r12
            if (r15 == 0) goto L65
            r15 = r7
            r8 = r9
            r7 = r14
            r9 = r0
            goto L13
        L65:
            java.lang.Object r15 = r3.getObjectVolatile(r9, r4)
            if (r15 == r8) goto L53
            goto L3b
        L6c:
            if (r8 == 0) goto L78
            java.lang.Object r15 = r3.getObjectVolatile(r8, r1)
            r8 = r15
            kotlinx.coroutines.internal.h r8 = (kotlinx.coroutines.internal.h) r8
        L75:
            r15 = r7
            r7 = r14
            goto L13
        L78:
            androidx.transition.l0.o()
            return r0
        L7c:
            r6.getClass()
            r15 = r6
            kotlinx.coroutines.internal.h r15 = (kotlinx.coroutines.internal.h) r15
            r9 = r8
            r8 = r15
            goto L75
        L85:
            androidx.transition.l0.o()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.h.h():kotlinx.coroutines.internal.h");
    }

    public final void j(h hVar) {
        h hVar2;
        while (true) {
            b.getClass();
            if (hVar == null) {
                l0.o();
                return;
            }
            Unsafe unsafe = io.ktor.util.collections.b.a;
            long j = e;
            h hVar3 = (h) unsafe.getObjectVolatile(hVar, j);
            if (this.k() != hVar) {
                return;
            }
            while (hVar != null) {
                Unsafe unsafe2 = io.ktor.util.collections.b.a;
                hVar2 = this;
                h hVar4 = hVar;
                if (unsafe2.compareAndSwapObject(hVar4, e, hVar3, hVar2)) {
                    if (hVar2.n()) {
                        hVar4.h();
                        return;
                    }
                    return;
                } else {
                    if (hVar4 == null) {
                        l0.o();
                        return;
                    }
                    hVar = hVar4;
                    if (unsafe2.getObjectVolatile(hVar4, j) != hVar3) {
                        break;
                    } else {
                        this = hVar2;
                    }
                }
            }
            l0.o();
            return;
            this = hVar2;
        }
    }

    public final Object k() {
        a.getClass();
        return io.ktor.util.collections.b.a.getObjectVolatile(this, d);
    }

    public final h l() {
        Object objK = k();
        m mVar = objK instanceof m ? (m) objK : null;
        if (mVar != null) {
            return mVar.a;
        }
        objK.getClass();
        return (h) objK;
    }

    public final h m() {
        h hVarH = h();
        if (hVarH != null) {
            return hVarH;
        }
        b.getClass();
        return i((h) io.ktor.util.collections.b.a.getObjectVolatile(this, e));
    }

    public boolean n() {
        return k() instanceof m;
    }

    public final h o() {
        h hVar;
        while (true) {
            Object objK = this.k();
            if (objK instanceof m) {
                return ((m) objK).a;
            }
            if (objK == this) {
                return (h) objK;
            }
            objK.getClass();
            h hVar2 = (h) objK;
            m mVarP = hVar2.p();
            while (true) {
                a.getClass();
                Unsafe unsafe = io.ktor.util.collections.b.a;
                long j = d;
                hVar = this;
                if (unsafe.compareAndSwapObject(hVar, j, objK, mVarP)) {
                    hVar2.h();
                    return null;
                }
                if (unsafe.getObjectVolatile(hVar, j) != objK) {
                    break;
                }
                this = hVar;
            }
            this = hVar;
        }
    }

    public final m p() {
        c.getClass();
        Unsafe unsafe = io.ktor.util.collections.b.a;
        long j = f;
        m mVar = (m) unsafe.getObjectVolatile(this, j);
        if (mVar != null) {
            return mVar;
        }
        m mVar2 = new m(this);
        unsafe.putObjectVolatile(this, j, mVar2);
        return mVar2;
    }

    public String toString() {
        return new androidx.compose.foundation.lazy.p(1, 6, f0.class, this, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;") + '@' + f0.d(this);
    }
}
