package androidx.camera.video.internal.encoder;

import android.util.Range;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface u {
    boolean a();

    Range b(int i);

    int c();

    boolean d(int i, int i2);

    default boolean e(int i, int i2) {
        if (d(i, i2)) {
            return true;
        }
        return a() && d(i2, i);
    }

    int f();

    Range g();

    Range h(int i);

    Range i();

    Range j();
}
