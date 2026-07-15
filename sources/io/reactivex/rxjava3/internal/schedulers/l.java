package io.reactivex.rxjava3.internal.schedulers;

import androidx.camera.camera2.adapter.b0;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends AtomicLong implements ThreadFactory {
    public final String a;
    public final int b;
    public final boolean c;

    public l(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.a + '-' + incrementAndGet();
        Thread kVar = this.c ? new k(runnable, str) : new Thread(runnable, str);
        kVar.setPriority(this.b);
        kVar.setDaemon(true);
        return kVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return b0.d(this.a, "]", new StringBuilder("RxThreadFactory["));
    }

    public l(String str) {
        this(str, 5, false);
    }
}
