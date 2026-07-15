package io.reactivex.rxjava3.android.schedulers;

import android.os.Handler;
import android.os.Message;
import com.braze.models.r;
import io.reactivex.rxjava3.core.i;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends i {
    public final Handler a;
    public volatile boolean b;

    public c(Handler handler) {
        this.a = handler;
    }

    @Override // io.reactivex.rxjava3.core.i
    public final io.reactivex.rxjava3.disposables.b a(Runnable runnable, long j, TimeUnit timeUnit) {
        if (timeUnit == null) {
            r.c("unit == null");
            return null;
        }
        if (this.b) {
            return io.reactivex.rxjava3.internal.disposables.c.INSTANCE;
        }
        Handler handler = this.a;
        d dVar = new d(handler, runnable);
        Message messageObtain = Message.obtain(handler, dVar);
        messageObtain.obj = this;
        messageObtain.setAsynchronous(true);
        this.a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
        if (!this.b) {
            return dVar;
        }
        this.a.removeCallbacks(dVar);
        return io.reactivex.rxjava3.internal.disposables.c.INSTANCE;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void b() {
        this.b = true;
        this.a.removeCallbacksAndMessages(this);
    }
}
