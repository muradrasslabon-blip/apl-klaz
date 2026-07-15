package tSRLqt;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes5.dex */
public final class m1 implements ThreadFactory {
    public static String a = j1.a("bD^\"fgOPE[");

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, a);
        thread.setDaemon(true);
        return thread;
    }
}
