package androidx.room.migration;

import androidx.sqlite.db.framework.b;
import kotlin.l;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public final int a;
    public final int b;

    public a(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public void a(androidx.sqlite.a aVar) {
        aVar.getClass();
        if (!(aVar instanceof androidx.sqlite.driver.a)) {
            throw new l("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
        }
        b(((androidx.sqlite.driver.a) aVar).a);
    }

    public void b(b bVar) {
        bVar.getClass();
        throw new l("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.");
    }
}
