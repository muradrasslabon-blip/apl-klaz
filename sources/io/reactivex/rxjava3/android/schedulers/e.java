package io.reactivex.rxjava3.android.schedulers;

import android.os.Handler;
import android.os.Message;
import com.braze.models.r;
import io.reactivex.rxjava3.core.i;
import io.reactivex.rxjava3.core.j;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends j {
    public final Handler a;

    public e(Handler handler) {
        this.a = handler;
    }

    @Override // io.reactivex.rxjava3.core.j
    public final i a() {
        return new c(this.a);
    }

    @Override // io.reactivex.rxjava3.core.j
    public final io.reactivex.rxjava3.disposables.b c(Runnable runnable, long j, TimeUnit timeUnit) {
        if (timeUnit == null) {
            r.c("unit == null");
            return null;
        }
        Handler handler = this.a;
        d dVar = new d(handler, runnable);
        Message messageObtain = Message.obtain(handler, dVar);
        messageObtain.setAsynchronous(true);
        handler.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
        return dVar;
    }
}
