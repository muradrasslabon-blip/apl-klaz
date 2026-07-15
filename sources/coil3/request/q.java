package coil3.request;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.j0;
import tSRLqt.m1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements c {
    public static int b = 9513;
    public volatile Object a;

    public static com.google.firebase.analytics.d a() {
        return new com.google.firebase.analytics.d(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new m1());
    }

    @Override // coil3.request.c
    public i0 b() {
        return (j0) this.a;
    }
}
