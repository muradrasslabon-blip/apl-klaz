package androidx.loader.content;

import android.util.Log;
import androidx.transition.l0;
import com.airbnb.lottie.d0;
import com.airbnb.lottie.e0;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends FutureTask {
    public final /* synthetic */ int a = 0;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(a aVar, androidx.camera.core.impl.utils.executor.b bVar) {
        super(bVar);
        this.b = aVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        switch (this.a) {
            case 0:
                a aVar = (a) this.b;
                AtomicBoolean atomicBoolean = aVar.e;
                try {
                    Object obj = get();
                    if (atomicBoolean.get()) {
                        return;
                    }
                    aVar.a(obj);
                    return;
                } catch (InterruptedException e) {
                    Log.w("AsyncTask", e);
                    return;
                } catch (CancellationException unused) {
                    if (atomicBoolean.get()) {
                        return;
                    }
                    aVar.a(null);
                    return;
                } catch (ExecutionException e2) {
                    l0.n("An error occurred while executing doInBackground()", e2.getCause());
                    return;
                } catch (Throwable th) {
                    l0.n("An error occurred while executing doInBackground()", th);
                    return;
                }
            default:
                try {
                    if (!isCancelled()) {
                        try {
                            ((e0) this.b).d((d0) get());
                        } catch (InterruptedException | ExecutionException e3) {
                            ((e0) this.b).d(new d0(e3));
                        }
                        break;
                    }
                    return;
                } finally {
                    this.b = null;
                }
        }
    }

    public /* synthetic */ f(Callable callable) {
        super(callable);
    }
}
