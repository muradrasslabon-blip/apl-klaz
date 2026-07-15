package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends Thread {
    public final /* synthetic */ int a = 0;

    public /* synthetic */ k(Runnable runnable, String str) {
        super(runnable, str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        ReentrantLock reentrantLock;
        okio.c cVarB;
        switch (this.a) {
            case 1:
                break;
            default:
                super.run();
                return;
        }
        while (true) {
            try {
                androidx.camera.camera2.pipe.p pVar = okio.c.h;
                reentrantLock = okio.c.j;
                reentrantLock.lock();
                try {
                    cVarB = io.ktor.events.a.b();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            } catch (InterruptedException unused) {
            }
            if (cVarB == okio.c.i) {
                okio.c.i = null;
                reentrantLock.unlock();
                return;
            } else {
                reentrantLock.unlock();
                if (cVarB != null) {
                    cVarB.k();
                }
            }
        }
    }

    public /* synthetic */ k(String str) {
        super(str);
    }
}
