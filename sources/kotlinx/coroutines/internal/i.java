package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class i {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_cur$volatile");
    public static final /* synthetic */ long b = io.ktor.util.collections.b.a.objectFieldOffset(i.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new k(8, false);

    public final boolean a(Runnable runnable) {
        i iVar;
        while (true) {
            a.getClass();
            Unsafe unsafe = io.ktor.util.collections.b.a;
            long j = b;
            k kVar = (k) unsafe.getObjectVolatile(this, j);
            int iA = kVar.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                k kVarD = kVar.d();
                while (true) {
                    Unsafe unsafe2 = io.ktor.util.collections.b.a;
                    iVar = this;
                    if (!unsafe2.compareAndSwapObject(iVar, b, kVar, kVarD) && unsafe2.getObjectVolatile(iVar, j) == kVar) {
                        this = iVar;
                    }
                }
            } else {
                if (iA == 2) {
                    return false;
                }
                iVar = this;
            }
            this = iVar;
        }
    }

    public final void b() {
        i iVar;
        while (true) {
            a.getClass();
            Unsafe unsafe = io.ktor.util.collections.b.a;
            long j = b;
            k kVar = (k) unsafe.getObjectVolatile(this, j);
            if (kVar.c()) {
                return;
            }
            k kVarD = kVar.d();
            while (true) {
                Unsafe unsafe2 = io.ktor.util.collections.b.a;
                iVar = this;
                if (!unsafe2.compareAndSwapObject(iVar, b, kVar, kVarD) && unsafe2.getObjectVolatile(iVar, j) == kVar) {
                    this = iVar;
                }
            }
            this = iVar;
        }
    }

    public final int c() {
        a.getClass();
        k kVar = (k) io.ktor.util.collections.b.a.getObjectVolatile(this, b);
        kVar.getClass();
        long j = k.f.get(kVar);
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j)));
    }

    public final Object d() {
        i iVar;
        while (true) {
            a.getClass();
            Unsafe unsafe = io.ktor.util.collections.b.a;
            long j = b;
            k kVar = (k) unsafe.getObjectVolatile(this, j);
            Object objE = kVar.e();
            if (objE != k.g) {
                return objE;
            }
            k kVarD = kVar.d();
            while (true) {
                Unsafe unsafe2 = io.ktor.util.collections.b.a;
                iVar = this;
                if (!unsafe2.compareAndSwapObject(iVar, b, kVar, kVarD) && unsafe2.getObjectVolatile(iVar, j) == kVar) {
                    this = iVar;
                }
            }
            this = iVar;
        }
    }
}
