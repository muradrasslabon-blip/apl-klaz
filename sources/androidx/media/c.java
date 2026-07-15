package androidx.media;

import androidx.camera.camera2.pipe.compat.e4;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class c extends e4 {
    public final /* synthetic */ MediaBrowserServiceCompat i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        super(mediaBrowserServiceCompat);
        this.i = mediaBrowserServiceCompat;
    }

    @Override // androidx.camera.camera2.pipe.compat.e4
    public final void E() {
        b bVar = new b(this, this.i);
        this.c = bVar;
        bVar.onCreate();
    }
}
