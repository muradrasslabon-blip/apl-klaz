package androidx.camera.core.impl.utils.executor;

import androidx.appcompat.app.t;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Executor {
    public final Executor b;
    public final ArrayDeque a = new ArrayDeque();
    public final t c = new t(this, 5);
    public i d = i.IDLE;
    public long e = 0;

    public j(Executor executor) {
        executor.getClass();
        this.b = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        i iVar;
        runnable.getClass();
        synchronized (this.a) {
            i iVar2 = this.d;
            if (iVar2 != i.RUNNING && iVar2 != (iVar = i.QUEUED)) {
                long j = this.e;
                int i = 0;
                h hVar = new h(runnable, i);
                this.a.add(hVar);
                i iVar3 = i.QUEUING;
                this.d = iVar3;
                try {
                    this.b.execute(this.c);
                    if (this.d != iVar3) {
                        return;
                    }
                    synchronized (this.a) {
                        try {
                            if (this.e == j && this.d == iVar3) {
                                this.d = iVar;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.a) {
                        try {
                            i iVar4 = this.d;
                            if (iVar4 == i.IDLE || iVar4 == i.QUEUING) {
                                if (this.a.removeLastOccurrence(hVar)) {
                                    i = 1;
                                }
                            }
                            if (!(e instanceof RejectedExecutionException) || i != 0) {
                                throw e;
                            }
                        } finally {
                        }
                    }
                    return;
                }
            }
            this.a.add(runnable);
        }
    }
}
