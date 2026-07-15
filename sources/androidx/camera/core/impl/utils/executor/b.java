package androidx.camera.core.impl.utils.executor;

import android.os.Binder;
import android.os.Process;
import androidx.core.os.OperationCanceledException;
import com.adjust.sdk.AdjustFactory;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import tSRLqt.k0;
import tSRLqt.n;
import tSRLqt.n0;
import tSRLqt.o0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        Object objOnLoadInBackground = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((Runnable) obj).run();
                return null;
            case 1:
                androidx.loader.content.a aVar = (androidx.loader.content.a) obj;
                AtomicBoolean atomicBoolean = aVar.d;
                aVar.e.set(true);
                try {
                    Process.setThreadPriority(10);
                    try {
                        objOnLoadInBackground = aVar.h.onLoadInBackground();
                        break;
                    } catch (OperationCanceledException e) {
                        if (!atomicBoolean.get()) {
                            throw e;
                        }
                    }
                    Binder.flushPendingCommands();
                    return objOnLoadInBackground;
                } catch (Throwable th) {
                    try {
                        atomicBoolean.set(true);
                        throw th;
                    } finally {
                        aVar.a(null);
                    }
                }
            case 2:
                try {
                    return ((Callable) obj).call();
                } catch (Throwable th2) {
                    AdjustFactory.getLogger().error("Callable error [%s] of type [%s]", th2.getMessage(), th2.getClass().getCanonicalName());
                    return null;
                }
            case 3:
                return ((FirebaseAnalytics) obj).a.zzG();
            case 4:
                try {
                    return Integer.valueOf(((Process) obj).waitFor());
                } catch (InterruptedException unused) {
                    return -1;
                }
            case 5:
                return ((n) obj).a();
            case 6:
                return ((k0) obj).a();
            case 7:
                return ((n0) obj).a();
            default:
                return ((o0) obj).a();
        }
    }
}
