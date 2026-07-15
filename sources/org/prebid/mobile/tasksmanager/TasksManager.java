package org.prebid.mobile.tasksmanager;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class TasksManager {
    public static TasksManager b;
    public final BackgroundThreadExecutor a;

    public TasksManager() {
        new MainThreadExecutor();
        BackgroundThreadExecutor backgroundThreadExecutor = new BackgroundThreadExecutor();
        backgroundThreadExecutor.b = false;
        HandlerThread handlerThread = new HandlerThread("BackgroundThread");
        handlerThread.start();
        backgroundThreadExecutor.a = new Handler(handlerThread.getLooper());
        backgroundThreadExecutor.b = true;
        this.a = backgroundThreadExecutor;
    }
}
