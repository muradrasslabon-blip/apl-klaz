package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.i;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements com.google.android.datatransport.runtime.synchronization.a, com.google.firebase.concurrent.f {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ g(androidx.constraintlayout.core.motion.utils.f fVar, Iterable iterable, i iVar, long j) {
        this.a = 0;
        this.c = fVar;
        this.d = iterable;
        this.e = iVar;
        this.b = j;
    }

    @Override // com.google.firebase.concurrent.f
    public ScheduledFuture a(androidx.webkit.internal.i iVar) {
        int i = this.a;
        int i2 = 1;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        com.google.firebase.concurrent.e eVar = (com.google.firebase.concurrent.e) this.c;
        switch (i) {
            case 1:
                return eVar.b.schedule(new com.google.firebase.concurrent.d(eVar, (Runnable) obj2, iVar, i2), j, (TimeUnit) obj);
            default:
                return eVar.b.schedule(new androidx.work.impl.c(eVar, (Callable) obj2, iVar, i2), j, (TimeUnit) obj);
        }
    }

    @Override // com.google.android.datatransport.runtime.synchronization.a
    public Object d() {
        androidx.constraintlayout.core.motion.utils.f fVar = (androidx.constraintlayout.core.motion.utils.f) this.c;
        Iterable iterable = (Iterable) this.d;
        i iVar = (i) this.e;
        com.google.android.datatransport.runtime.scheduling.persistence.f fVar2 = (com.google.android.datatransport.runtime.scheduling.persistence.f) fVar.c;
        fVar2.getClass();
        if (iterable.iterator().hasNext()) {
            String strConcat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(com.google.android.datatransport.runtime.scheduling.persistence.f.r(iterable));
            SQLiteDatabase sQLiteDatabaseA = fVar2.a();
            sQLiteDatabaseA.beginTransaction();
            try {
                sQLiteDatabaseA.compileStatement(strConcat).execute();
                Cursor cursorRawQuery = sQLiteDatabaseA.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        fVar2.m(cursorRawQuery.getInt(0), com.google.android.datatransport.runtime.firebase.transport.c.MAX_RETRIES_REACHED, cursorRawQuery.getString(1));
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                }
                cursorRawQuery.close();
                sQLiteDatabaseA.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                sQLiteDatabaseA.setTransactionSuccessful();
            } finally {
                sQLiteDatabaseA.endTransaction();
            }
        }
        fVar2.e(new com.google.android.datatransport.runtime.scheduling.persistence.c(((com.google.android.datatransport.runtime.time.a) fVar.g).b() + this.b, iVar));
        return null;
    }

    public /* synthetic */ g(com.google.firebase.concurrent.e eVar, Object obj, long j, TimeUnit timeUnit, int i) {
        this.a = i;
        this.c = eVar;
        this.d = obj;
        this.b = j;
        this.e = timeUnit;
    }
}
