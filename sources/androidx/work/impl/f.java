package androidx.work.impl;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends androidx.room.migration.a {
    public final /* synthetic */ int c = 1;
    public final Context d;

    public f(Context context) {
        super(9, 10);
        this.d = context;
    }

    @Override // androidx.room.migration.a
    public final void b(androidx.sqlite.db.framework.b bVar) {
        int i = this.c;
        Context context = this.d;
        bVar.getClass();
        switch (i) {
            case 0:
                if (this.b >= 10) {
                    bVar.p(new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    context.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                bVar.m("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    long j2 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                    bVar.a();
                    try {
                        bVar.p(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                        bVar.p(new Object[]{"reschedule_needed", Long.valueOf(j2)});
                        sharedPreferences.edit().clear().apply();
                        bVar.r();
                    } finally {
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i2 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i3 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    bVar.a();
                    try {
                        bVar.p(new Object[]{"next_job_scheduler_id", Integer.valueOf(i2)});
                        bVar.p(new Object[]{"next_alarm_manager_id", Integer.valueOf(i3)});
                        sharedPreferences2.edit().clear().apply();
                        bVar.r();
                        return;
                    } finally {
                    }
                }
                return;
        }
    }

    public f(Context context, int i, int i2) {
        super(i, i2);
        this.d = context;
    }
}
