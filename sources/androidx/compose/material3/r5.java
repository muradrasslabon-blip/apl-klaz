package androidx.compose.material3;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r5 extends ViewOutlineProvider {
    public final /* synthetic */ int a;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Outline outline2;
        switch (this.a) {
            case 0:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(BitmapDescriptorFactory.HUE_RED);
                return;
            case 1:
                if (!(view instanceof androidx.compose.ui.graphics.layer.k) || (outline2 = ((androidx.compose.ui.graphics.layer.k) view).e) == null) {
                    return;
                }
                outline.set(outline2);
                return;
            case 2:
                view.getClass();
                throw new ClassCastException();
            case 3:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(BitmapDescriptorFactory.HUE_RED);
                return;
            default:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(BitmapDescriptorFactory.HUE_RED);
                return;
        }
    }
}
