package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import com.adjust.sdk.Constants;
import kotlin.text.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class PreviewBlackScreenQuirk implements SurfaceProcessingQuirk {
    public static final boolean a;
    public static final boolean b;

    static {
        String str = Build.BRAND;
        a = w.s(str, "motorola", true) && w.s(Build.MODEL, "motorola edge 20 fusion", true);
        b = w.s(str, Constants.REFERRER_API_SAMSUNG, true) && w.s(Build.MODEL, "sm-t580", true);
    }
}
