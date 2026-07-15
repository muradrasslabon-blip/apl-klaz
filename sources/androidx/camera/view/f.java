package androidx.camera.view;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements androidx.camera.core.impl.utils.futures.a, androidx.arch.core.util.a {
    public final /* synthetic */ h a;

    @Override // androidx.camera.core.impl.utils.futures.a, androidx.arch.core.util.a
    public ListenableFuture apply(Object obj) {
        return this.a.d.h();
    }

    @Override // androidx.arch.core.util.a
    public Object apply(Object obj) {
        this.a.b(o.STREAMING);
        return null;
    }
}
