package ebk.util;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public volatile int a;
    public volatile long b;

    public final long a() {
        int i = 1 << (this.a - 1);
        long jF = kotlin.random.d.b.f(500L);
        timber.log.c.a.a("Backoff timer will block runs for " + i + "." + String.format("%03d", Arrays.copyOf(new Object[]{Long.valueOf(jF)}, 1)) + " seconds.", new Object[0]);
        return ((long) (i * 1000)) + jF;
    }

    public final synchronized void b() {
        this.a = 0;
        this.b = 0L;
        timber.log.c.a.a("Backoff timer is reset.", new Object[0]);
    }
}
