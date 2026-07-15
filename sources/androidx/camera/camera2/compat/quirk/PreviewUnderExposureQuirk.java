package androidx.camera.camera2.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.y1;
import kotlin.text.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class PreviewUnderExposureQuirk implements y1 {
    public static final PreviewUnderExposureQuirk a = new PreviewUnderExposureQuirk();
    public static final boolean b = w.s(Build.BRAND, "TCL", true);
}
