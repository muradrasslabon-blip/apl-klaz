package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class i implements androidx.sqlite.db.d {
    public final SQLiteProgram a;

    public i(SQLiteProgram sQLiteProgram) {
        sQLiteProgram.getClass();
        this.a = sQLiteProgram;
    }

    @Override // androidx.sqlite.db.d
    public final void W(int i, String str) {
        str.getClass();
        this.a.bindString(i, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // androidx.sqlite.db.d
    public final void i(int i, long j) {
        this.a.bindLong(i, j);
    }

    @Override // androidx.sqlite.db.d
    public final void j(int i, byte[] bArr) {
        this.a.bindBlob(i, bArr);
    }

    @Override // androidx.sqlite.db.d
    public final void k(int i) {
        this.a.bindNull(i);
    }

    @Override // androidx.sqlite.db.d
    public final void n() {
        this.a.clearBindings();
    }

    @Override // androidx.sqlite.db.d
    public final void u0(double d, int i) {
        this.a.bindDouble(i, d);
    }
}
