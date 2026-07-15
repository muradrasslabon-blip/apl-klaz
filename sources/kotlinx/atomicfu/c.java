package kotlinx.atomicfu;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final AtomicLongFieldUpdater b = AtomicLongFieldUpdater.newUpdater(c.class, "a");
    public volatile long a;

    public final String toString() {
        return String.valueOf(this.a);
    }
}
