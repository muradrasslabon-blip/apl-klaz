package coil3.fetch;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements i {
    public final Bitmap a;

    public c(Bitmap bitmap) {
        this.a = bitmap;
    }

    @Override // coil3.fetch.i
    public final Object a(coil3.intercept.d dVar) {
        return new j(new coil3.a(this.a), false, coil3.decode.h.MEMORY);
    }
}
