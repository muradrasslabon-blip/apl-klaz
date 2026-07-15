package androidx.window.layout.adapter.extensions;

import android.content.Context;
import androidx.camera.core.processing.r;
import androidx.core.util.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class MulticastConsumer implements Consumer<WindowLayoutInfo> {
    public final Context a;
    public androidx.window.layout.h c;
    public final ReentrantLock b = new ReentrantLock();
    public final LinkedHashSet d = new LinkedHashSet();

    public MulticastConsumer(Context context) {
        this.a = context;
    }

    public final void a(r rVar) {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            androidx.window.layout.h hVar = this.c;
            if (hVar != null) {
                rVar.accept(hVar);
            }
            this.d.add(rVar);
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // androidx.core.util.Consumer
    public void accept(WindowLayoutInfo windowLayoutInfo) {
        windowLayoutInfo.getClass();
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            androidx.window.layout.h hVarB = g.b(this.a, windowLayoutInfo);
            this.c = hVarB;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((Consumer) it.next()).accept(hVarB);
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
