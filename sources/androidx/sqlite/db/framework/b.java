package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import androidx.compose.runtime.c0;
import java.io.Closeable;
import kotlin.k;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Closeable {
    public static final String[] b = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] c = new String[0];
    public static final kotlin.h d;
    public static final kotlin.h e;
    public final SQLiteDatabase a;

    static {
        k kVar = k.PUBLICATION;
        d = kotlin.j.e(kVar, new c0(18));
        e = kotlin.j.e(kVar, new c0(19));
    }

    public b(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    public final void a() {
        this.a.beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    public final void d() {
        this.a.beginTransactionNonExclusive();
    }

    public final j e(String str) {
        str.getClass();
        SQLiteStatement sQLiteStatementCompileStatement = this.a.compileStatement(str);
        sQLiteStatementCompileStatement.getClass();
        return new j(sQLiteStatementCompileStatement);
    }

    public final void g() {
        this.a.endTransaction();
    }

    public final boolean isOpen() {
        return this.a.isOpen();
    }

    public final void m(String str) {
        this.a.execSQL(str);
    }

    public final void p(Object[] objArr) {
        this.a.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }

    public final void r() {
        this.a.setTransactionSuccessful();
    }

    public final boolean z0() {
        return this.a.inTransaction();
    }
}
