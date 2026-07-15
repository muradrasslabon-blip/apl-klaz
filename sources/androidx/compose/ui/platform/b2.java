package androidx.compose.ui.platform;

import android.view.MotionEvent;
import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b2 {
    public static final b2 a = new b2();

    public final boolean a(MotionEvent motionEvent, int i) {
        return (Float.floatToRawIntBits(motionEvent.getRawX(i)) & Api.BaseClientBuilder.API_PRIORITY_OTHER) < 2139095040 && (Float.floatToRawIntBits(motionEvent.getRawY(i)) & Api.BaseClientBuilder.API_PRIORITY_OTHER) < 2139095040;
    }
}
