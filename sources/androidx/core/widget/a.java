package androidx.core.widget;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public int a;
    public int b;
    public float c;
    public float d;
    public long e;
    public long f;
    public long g;
    public float h;
    public int i;

    public final float a(long j) {
        if (j < this.e) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        long j2 = this.g;
        if (j2 < 0 || j < j2) {
            return d.b((j - r0) / this.a, BitmapDescriptorFactory.HUE_RED, 1.0f) * 0.5f;
        }
        float f = this.h;
        return (d.b((j - j2) / this.i, BitmapDescriptorFactory.HUE_RED, 1.0f) * f) + (1.0f - f);
    }
}
