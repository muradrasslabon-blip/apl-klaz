package androidx.loader.content;

import android.os.Looper;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {
    public static final ThreadPoolExecutor i;
    public static i j;
    public static volatile ThreadPoolExecutor k;
    public final androidx.camera.core.impl.utils.executor.b a;
    public final f b;
    public volatile j c = j.PENDING;
    public final AtomicBoolean d = new AtomicBoolean();
    public final AtomicBoolean e = new AtomicBoolean();
    public final CountDownLatch f;
    public boolean g;
    public final /* synthetic */ b h;

    static {
        androidx.arch.core.executor.c cVar = new androidx.arch.core.executor.c(3);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, UserVerificationMethods.USER_VERIFY_PATTERN, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(10), cVar);
        i = threadPoolExecutor;
        k = threadPoolExecutor;
    }

    public a(b bVar) {
        this.h = bVar;
        androidx.camera.core.impl.utils.executor.b bVar2 = new androidx.camera.core.impl.utils.executor.b(this, 1);
        this.a = bVar2;
        this.b = new f(this, bVar2);
        this.f = new CountDownLatch(1);
    }

    public final void a(Object obj) {
        i iVar;
        synchronized (a.class) {
            try {
                if (j == null) {
                    j = new i(Looper.getMainLooper());
                }
                iVar = j;
            } catch (Throwable th) {
                throw th;
            }
        }
        iVar.obtainMessage(1, new h(this, obj)).sendToTarget();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.g = false;
        this.h.executePendingTask();
    }
}
