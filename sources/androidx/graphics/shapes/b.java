package androidx.graphics.shapes;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final b c = new b(3);
    public final float a;
    public final float b;

    public /* synthetic */ b(int i) {
        this((i & 1) != 0 ? 0.0f : 1.0f, BitmapDescriptorFactory.HUE_RED);
    }

    public b(float f, float f2) {
        this.a = f;
        this.b = f2;
    }
}
