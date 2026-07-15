package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements Iterator, kotlin.jvm.internal.markers.a {
    public final /* synthetic */ int a;
    public final Iterator b;
    public int c;
    public Object d;
    public final /* synthetic */ h e;

    public e(kotlin.io.i iVar) {
        this.a = 2;
        this.e = iVar;
        this.b = ((h) iVar.b).iterator();
        this.c = -1;
    }

    public void a() {
        Object next;
        f fVar = (f) this.e;
        do {
            Iterator it = this.b;
            if (!it.hasNext()) {
                this.c = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) fVar.c.invoke(next)).booleanValue() != fVar.b);
        this.d = next;
        this.c = 1;
    }

    public void b() {
        Iterator it = this.b;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((Function1) ((kotlin.io.i) this.e).c).invoke(next)).booleanValue()) {
                this.c = 1;
                this.d = next;
                return;
            }
        }
        this.c = 0;
    }

    public boolean c() {
        Iterator it;
        Iterator it2 = (Iterator) this.d;
        if (it2 != null && it2.hasNext()) {
            this.c = 1;
            return true;
        }
        do {
            Iterator it3 = this.b;
            if (!it3.hasNext()) {
                this.c = 2;
                this.d = null;
                return false;
            }
            Object next = it3.next();
            g gVar = (g) this.e;
            it = (Iterator) gVar.c.invoke(gVar.b.invoke(next));
        } while (!it.hasNext());
        this.d = it;
        this.c = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                if (this.c == -1) {
                    a();
                }
                return this.c == 1;
            case 1:
                int i = this.c;
                if (i == 1) {
                    return true;
                }
                if (i == 2) {
                    return false;
                }
                return c();
            default:
                if (this.c == -1) {
                    b();
                }
                return this.c == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.a) {
            case 0:
                if (this.c == -1) {
                    a();
                }
                if (this.c == 0) {
                    q0.a();
                } else {
                    Object obj = this.d;
                    this.d = null;
                    this.c = -1;
                }
                break;
            case 1:
                int i = this.c;
                if (i == 2) {
                    q0.a();
                } else if (i == 0 && !c()) {
                    q0.a();
                } else {
                    this.c = 0;
                    Iterator it = (Iterator) this.d;
                    it.getClass();
                }
                break;
            default:
                if (this.c == -1) {
                    b();
                }
                if (this.c == 0) {
                    q0.a();
                } else {
                    Object obj2 = this.d;
                    this.d = null;
                    this.c = -1;
                }
                break;
        }
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public e(g gVar) {
        this.a = 1;
        this.e = gVar;
        this.b = gVar.a.iterator();
    }

    public e(f fVar) {
        this.a = 0;
        this.e = fVar;
        this.b = fVar.a.iterator();
        this.c = -1;
    }
}
