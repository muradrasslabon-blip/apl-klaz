package androidx.loader.content;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends Handler {
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        h hVar = (h) message.obj;
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            a aVar = hVar.a;
            return;
        }
        a aVar2 = hVar.a;
        Object obj = hVar.b[0];
        boolean z = aVar2.d.get();
        CountDownLatch countDownLatch = aVar2.f;
        b bVar = aVar2.h;
        if (z) {
            try {
                bVar.dispatchOnCancelled(aVar2, obj);
                countDownLatch.countDown();
            } finally {
            }
        } else {
            try {
                bVar.dispatchOnLoadComplete(aVar2, obj);
            } finally {
            }
        }
        aVar2.c = j.FINISHED;
    }
}
