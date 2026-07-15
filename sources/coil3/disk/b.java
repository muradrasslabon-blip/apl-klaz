package coil3.disk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements AutoCloseable {
    public final a a;
    public boolean b;
    public final /* synthetic */ d c;

    public b(d dVar, a aVar) {
        this.c = dVar;
        this.a = aVar;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        this.b = true;
        d dVar = this.c;
        synchronized (dVar.h) {
            a aVar = this.a;
            int i = aVar.h - 1;
            aVar.h = i;
            if (i == 0 && aVar.f) {
                dVar.w(aVar);
            }
        }
    }
}
