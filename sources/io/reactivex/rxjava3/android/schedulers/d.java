package io.reactivex.rxjava3.android.schedulers;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements Runnable, io.reactivex.rxjava3.disposables.b {
    public final Handler a;
    public final Runnable b;

    public d(Handler handler, Runnable runnable) {
        this.a = handler;
        this.b = runnable;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void b() {
        this.a.removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.run();
        } catch (Throwable th) {
            io.reactivex.rxjava3.plugins.a.g(th);
        }
    }
}
