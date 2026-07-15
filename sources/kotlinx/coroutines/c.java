package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends l1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_disposer$volatile");
    public static final /* synthetic */ long l = io.ktor.util.collections.b.a.objectFieldOffset(c.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;
    public final l h;
    public r0 i;
    public final /* synthetic */ e j;

    public c(e eVar, l lVar) {
        this.j = eVar;
        this.h = lVar;
    }

    @Override // kotlinx.coroutines.l1
    public final boolean r() {
        return false;
    }

    @Override // kotlinx.coroutines.l1
    public final void s(Throwable th) {
        l lVar = this.h;
        if (th != null) {
            com.auth0.android.util.a aVarH = lVar.H(new s(th, false), null);
            if (aVarH != null) {
                lVar.o(aVarH);
                d dVarT = t();
                if (dVarT != null) {
                    dVarT.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = e.b;
        e eVar = this.j;
        if (atomicIntegerFieldUpdater.decrementAndGet(eVar) == 0) {
            i0[] i0VarArr = eVar.a;
            ArrayList arrayList = new ArrayList(i0VarArr.length);
            for (i0 i0Var : i0VarArr) {
                arrayList.add(i0Var.m());
            }
            lVar.resumeWith(arrayList);
        }
    }

    public final d t() {
        k.getClass();
        return (d) io.ktor.util.collections.b.a.getObjectVolatile(this, l);
    }

    public final void u(d dVar) {
        k.getClass();
        io.ktor.util.collections.b.a.putObjectVolatile(this, l, dVar);
    }
}
