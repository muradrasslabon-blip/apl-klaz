package androidx.work.impl.utils;

import androidx.work.impl.WorkDatabase;
import androidx.work.v;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {
    public static final String c = v.d("WorkProgressUpdater");
    public final WorkDatabase a;
    public final androidx.work.impl.utils.taskexecutor.b b;

    public p(WorkDatabase workDatabase, androidx.work.impl.utils.taskexecutor.b bVar) {
        this.a = workDatabase;
        this.b = bVar;
    }
}
