package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final int a;
    public final c[] b;
    public long c;

    public b(int i, ThreadFactory threadFactory) {
        this.a = i;
        this.b = new c[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.b[i2] = new c(threadFactory);
        }
    }
}
