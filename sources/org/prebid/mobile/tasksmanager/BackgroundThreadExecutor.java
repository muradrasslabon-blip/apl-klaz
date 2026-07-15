package org.prebid.mobile.tasksmanager;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class BackgroundThreadExecutor implements Executor {
    public Handler a;
    public boolean b;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (this.b) {
            this.a.post(runnable);
        }
    }
}
