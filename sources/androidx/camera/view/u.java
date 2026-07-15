package androidx.camera.view;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class u {
    public final a a;
    public final Executor b;
    public final AtomicBoolean c = new AtomicBoolean(true);

    public u(a aVar, androidx.camera.core.impl.utils.executor.d dVar) {
        this.a = aVar;
        this.b = dVar;
    }
}
