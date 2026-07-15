package androidx.camera.video.internal.encoder;

import android.media.MediaFormat;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ f b;

    public /* synthetic */ o(f fVar, MediaFormat mediaFormat) {
        this.a = 1;
        this.b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.getClass();
                break;
            case 1:
                this.b.n(new androidx.camera.core.internal.c(10));
                break;
            default:
                this.b.b();
                break;
        }
    }

    public /* synthetic */ o(f fVar, int i) {
        this.a = i;
        this.b = fVar;
    }
}
