package androidx.compose.foundation.lazy.layout;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends CancellationException {
    public final int a;
    public final androidx.compose.animation.core.j b;

    public h(int i, androidx.compose.animation.core.j jVar) {
        this.a = i;
        this.b = jVar;
    }
}
