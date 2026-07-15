package androidx.room.coroutines;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements androidx.sqlite.c {
    public final androidx.sqlite.c a;

    public g(androidx.sqlite.c cVar) {
        this.a = cVar;
    }

    @Override // androidx.sqlite.c
    public final boolean R0() {
        return this.a.R0();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        androidx.sqlite.c cVar = this.a;
        cVar.reset();
        cVar.n();
    }

    @Override // androidx.sqlite.c
    public final byte[] getBlob(int i) {
        return this.a.getBlob(i);
    }

    @Override // androidx.sqlite.c
    public final int getColumnCount() {
        return this.a.getColumnCount();
    }

    @Override // androidx.sqlite.c
    public final String getColumnName(int i) {
        return this.a.getColumnName(i);
    }

    @Override // androidx.sqlite.c
    public final long getLong(int i) {
        return this.a.getLong(i);
    }

    @Override // androidx.sqlite.c
    public final void i(int i, long j) {
        this.a.i(i, j);
    }

    @Override // androidx.sqlite.c
    public final boolean i0() {
        return this.a.i0();
    }

    @Override // androidx.sqlite.c
    public final boolean isNull(int i) {
        return this.a.isNull(i);
    }

    @Override // androidx.sqlite.c
    public final void j(int i, byte[] bArr) {
        this.a.j(i, bArr);
    }

    @Override // androidx.sqlite.c
    public final void k(int i) {
        this.a.k(i);
    }

    @Override // androidx.sqlite.c
    public final void n() {
        this.a.n();
    }

    @Override // androidx.sqlite.c
    public final void reset() {
        this.a.reset();
    }

    @Override // androidx.sqlite.c
    public final String s0(int i) {
        return this.a.s0(i);
    }

    @Override // androidx.sqlite.c
    public final void t(int i, String str) {
        str.getClass();
        this.a.t(i, str);
    }
}
