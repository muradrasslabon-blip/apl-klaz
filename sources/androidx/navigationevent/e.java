package androidx.navigationevent;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public g a;
    public boolean b;
    public c c;

    public abstract void a();

    public abstract void b();

    public abstract void c(b bVar);

    public abstract void d(b bVar);

    public final void e() {
        c cVar = this.c;
        if (cVar == null || !cVar.c.remove(this)) {
            return;
        }
        i iVar = cVar.b;
        iVar.getClass();
        if (equals(iVar.f)) {
            if (iVar.g == -1) {
                a();
            }
            iVar.f = null;
            iVar.g = 0;
            iVar.h = null;
        }
        iVar.d.remove(this);
        iVar.e.remove(this);
        this.c = null;
        iVar.b();
    }

    public final void f(boolean z) {
        i iVar;
        if (this.b == z) {
            return;
        }
        this.b = z;
        c cVar = this.c;
        if (cVar == null || (iVar = cVar.b) == null) {
            return;
        }
        iVar.b();
    }
}
