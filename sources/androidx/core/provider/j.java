package androidx.core.provider;

import android.os.Handler;
import android.util.Log;
import androidx.camera.camera2.impl.k0;
import androidx.compose.foundation.lazy.layout.k1;
import androidx.room.s;
import androidx.room.t;
import com.adjust.sdk.scheduler.AsyncTaskExecutor;
import com.android.volley.VolleyError;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.util.concurrent.p0;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.l;
import tSRLqt.h1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Runnable {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    public j(AsyncTaskExecutor asyncTaskExecutor, Object[] objArr, Handler handler) {
        this.a = 2;
        this.c = asyncTaskExecutor;
        this.b = objArr;
        this.d = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        com.android.volley.g gVar;
        switch (this.a) {
            case 0:
                try {
                    objCall = ((e) this.b).call();
                    break;
                } catch (Exception unused) {
                    objCall = null;
                }
                ((Handler) this.d).post(new androidx.camera.core.impl.utils.futures.f(4, (androidx.camera.core.processing.g) this.c, objCall));
                return;
            case 1:
                l lVar = (l) this.b;
                try {
                    b0.y(lVar.e.minusKey(kotlin.coroutines.c.a), new k0((s) this.c, lVar, (t) this.d, (Continuation) null, 14));
                    return;
                } catch (Throwable th) {
                    lVar.a(th);
                    return;
                }
            case 2:
                ((Handler) this.d).post(new p0(this, z, ((AsyncTaskExecutor) this.c).doInBackground((Object[]) this.b), 6));
                return;
            case 3:
                synchronized (((com.android.volley.f) this.b).d) {
                    break;
                }
                k1 k1Var = (k1) this.c;
                VolleyError volleyError = (VolleyError) k1Var.d;
                z = volleyError == null;
                com.android.volley.f fVar = (com.android.volley.f) this.b;
                if (z) {
                    fVar.b(k1Var.b);
                } else {
                    synchronized (fVar.d) {
                        gVar = fVar.e;
                        break;
                    }
                    if (gVar != null) {
                        gVar.i(volleyError);
                    }
                }
                boolean z = ((k1) this.c).a;
                com.android.volley.f fVar2 = (com.android.volley.f) this.b;
                if (z) {
                    fVar2.a("intermediate-response");
                } else {
                    fVar2.c("done");
                }
                Runnable runnable = (Runnable) this.d;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                ((h1) this.b).D((String) this.c, (String) this.d);
                return;
            default:
                com.google.firebase.crashlytics.internal.send.c cVar = (com.google.firebase.crashlytics.internal.send.c) this.d;
                cVar.b((com.google.firebase.crashlytics.internal.common.b) this.b, (TaskCompletionSource) this.c);
                ((AtomicInteger) cVar.i.c).set(0);
                double dMin = Math.min(3600000.0d, Math.pow(cVar.b, cVar.a()) * (60000.0d / cVar.a));
                String.format(Locale.US, "%.2f", Double.valueOf(dMin / 1000.0d));
                Log.isLoggable("FirebaseCrashlytics", 3);
                try {
                    Thread.sleep((long) dMin);
                    return;
                } catch (InterruptedException unused2) {
                    return;
                }
        }
    }

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ j() {
        this.a = 0;
    }

    public j(com.google.firebase.crashlytics.internal.send.c cVar, com.google.firebase.crashlytics.internal.common.b bVar, TaskCompletionSource taskCompletionSource) {
        this.a = 5;
        this.d = cVar;
        this.b = bVar;
        this.c = taskCompletionSource;
    }
}
