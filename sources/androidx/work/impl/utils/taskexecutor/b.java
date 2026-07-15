package androidx.work.impl.utils.taskexecutor;

import android.os.Handler;
import android.os.Looper;
import androidx.camera.core.impl.utils.executor.f;
import androidx.room.y;
import java.util.concurrent.ExecutorService;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements a {
    public final y a;
    public final w b;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final f d = new f(this, 2);

    public b(ExecutorService executorService) {
        y yVar = new y(executorService, 1);
        this.a = yVar;
        this.b = f0.c(yVar);
    }
}
