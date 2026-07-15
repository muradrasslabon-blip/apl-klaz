package androidx.compose.ui.graphics;

import android.graphics.RenderEffect;
import android.graphics.Shader;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {
    public static RenderEffect a(float f, float f2, int i) {
        return (f == BitmapDescriptorFactory.HUE_RED && f2 == BitmapDescriptorFactory.HUE_RED) ? RenderEffect.createOffsetEffect(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) : RenderEffect.createBlurEffect(f, f2, d0.z(i));
    }

    public static Shader.TileMode b() {
        return Shader.TileMode.DECAL;
    }
}
