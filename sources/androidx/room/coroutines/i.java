package androidx.room.coroutines;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements androidx.sqlite.a, kotlinx.coroutines.sync.a {
    public final androidx.sqlite.a a;
    public final kotlinx.coroutines.sync.a b;
    public kotlin.coroutines.f c;
    public Throwable d;
    public final h e;

    public i(androidx.sqlite.a aVar) {
        kotlinx.coroutines.sync.c cVarA = kotlinx.coroutines.sync.d.a();
        aVar.getClass();
        this.a = aVar;
        this.b = cVarA;
        this.e = new h(this);
    }

    @Override // androidx.sqlite.a
    public final androidx.sqlite.c S0(String str) {
        str.getClass();
        h hVar = this.e;
        if (hVar == null) {
            return this.a.S0(str);
        }
        Object obj = hVar.get(str);
        obj.getClass();
        return new g((androidx.sqlite.c) obj);
    }

    @Override // kotlinx.coroutines.sync.a
    public final Object a(Continuation continuation) {
        return this.b.a(continuation);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        h hVar = this.e;
        if (hVar != null) {
            hVar.evictAll();
        }
        this.a.close();
    }

    @Override // kotlinx.coroutines.sync.a
    public final boolean d() {
        return this.b.d();
    }

    @Override // kotlinx.coroutines.sync.a
    public final void e(Object obj) {
        this.b.e(null);
    }

    public final void g(StringBuilder sb) {
        if (this.c == null && this.d == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
        } else {
            sb.append("\t\tStatus: Acquired connection");
            sb.append('\n');
            kotlin.coroutines.f fVar = this.c;
            if (fVar != null) {
                sb.append("\t\tCoroutine: " + fVar);
                sb.append('\n');
            }
            Throwable th = this.d;
            if (th != null) {
                sb.append("\t\tAcquired:");
                sb.append('\n');
                Iterator it = kotlin.collections.e0.F(1, kotlin.text.x.N(kotlin.d.e(th))).iterator();
                while (it.hasNext()) {
                    f.A("\t\t", (String) it.next(), sb, '\n');
                }
            }
        }
        h hVar = this.e;
        if (hVar != null) {
            sb.append("\t\tPrepared Statement Cache Size: " + hVar.size());
            sb.append('\n');
        }
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override // kotlinx.coroutines.sync.a
    public final boolean tryLock() {
        return this.b.tryLock();
    }

    @Override // androidx.sqlite.a
    public final boolean z0() {
        return this.a.z0();
    }
}
