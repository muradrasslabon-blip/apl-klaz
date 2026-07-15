package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b;
    public static final /* synthetic */ long c;
    public static final /* synthetic */ long d;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = io.ktor.util.collections.b.a;
        c = unsafe.objectFieldOffset(c.class.getDeclaredField("_next$volatile"));
        b = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_prev$volatile");
        d = unsafe.objectFieldOffset(c.class.getDeclaredField("_prev$volatile"));
    }

    public c(p pVar) {
        this._prev$volatile = pVar;
    }

    public final void b() {
        b.getClass();
        io.ktor.util.collections.b.a.putObjectVolatile(this, d, (Object) null);
    }

    public final c c() {
        c cVarF = f();
        while (cVarF != null && cVarF.g()) {
            b.getClass();
            cVarF = (c) io.ktor.util.collections.b.a.getObjectVolatile(cVarF, d);
        }
        return cVarF;
    }

    public final c d() {
        Object objE = e();
        if (objE == b.a) {
            return null;
        }
        return (c) objE;
    }

    public final Object e() {
        a.getClass();
        return io.ktor.util.collections.b.a.getObjectVolatile(this, c);
    }

    public final c f() {
        b.getClass();
        return (c) io.ktor.util.collections.b.a.getObjectVolatile(this, d);
    }

    public abstract boolean g();

    public final boolean h() {
        com.auth0.android.util.a aVar = b.a;
        while (true) {
            a.getClass();
            Unsafe unsafe = io.ktor.util.collections.b.a;
            long j = c;
            c cVar = this;
            if (unsafe.compareAndSwapObject(cVar, j, (Object) null, aVar)) {
                return true;
            }
            if (unsafe.getObjectVolatile(cVar, j) != null) {
                return false;
            }
            this = cVar;
        }
    }

    public final void i() {
        c cVar;
        Unsafe unsafe;
        if (d() == null) {
            return;
        }
        while (true) {
            c cVarC = c();
            c cVarD = d();
            cVarD.getClass();
            do {
                cVar = cVarD;
                if (!cVar.g()) {
                    break;
                } else {
                    cVarD = cVar.d();
                }
            } while (cVarD != null);
            while (true) {
                b.getClass();
                Unsafe unsafe2 = io.ktor.util.collections.b.a;
                long j = d;
                Object objectVolatile = unsafe2.getObjectVolatile(cVar, j);
                c cVar2 = ((c) objectVolatile) == null ? null : cVarC;
                do {
                    unsafe = io.ktor.util.collections.b.a;
                    if (unsafe.compareAndSwapObject(cVar, d, objectVolatile, cVar2)) {
                        break;
                    }
                } while (unsafe.getObjectVolatile(cVar, j) == objectVolatile);
            }
            if (cVarC != null) {
                a.getClass();
                unsafe.putObjectVolatile(cVarC, c, cVar);
            }
            if (!cVar.g() || cVar.d() == null) {
                if (cVarC == null || !cVarC.g()) {
                    return;
                }
            }
        }
    }

    public final boolean j(p pVar) {
        while (true) {
            a.getClass();
            Unsafe unsafe = io.ktor.util.collections.b.a;
            long j = c;
            c cVar = this;
            p pVar2 = pVar;
            if (unsafe.compareAndSwapObject(cVar, j, (Object) null, pVar2)) {
                return true;
            }
            if (unsafe.getObjectVolatile(cVar, j) != null) {
                return false;
            }
            this = cVar;
            pVar = pVar2;
        }
    }
}
