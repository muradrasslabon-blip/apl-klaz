package androidx.camera.camera2.pipe.core;

import java.util.concurrent.ThreadFactory;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements ThreadFactory {
    public final /* synthetic */ ThreadFactory a;
    public final /* synthetic */ String b;
    public final /* synthetic */ kotlinx.atomicfu.b c;

    public /* synthetic */ b(ThreadFactory threadFactory, String str, kotlinx.atomicfu.b bVar) {
        this.a = threadFactory;
        this.b = str;
        this.c = bVar;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.a.newThread(runnable);
        threadNewThread.getClass();
        threadNewThread.setName(this.b + x.P(2, String.valueOf(kotlinx.atomicfu.b.b.incrementAndGet(this.c))));
        return threadNewThread;
    }
}
