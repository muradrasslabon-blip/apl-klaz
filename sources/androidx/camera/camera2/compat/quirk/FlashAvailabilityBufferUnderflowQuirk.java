package androidx.camera.camera2.compat.quirk;

import androidx.camera.core.impl.y1;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.t;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class FlashAvailabilityBufferUnderflowQuirk implements y1 {
    public static final Set a;

    static {
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = "sprd".toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = "lemp".toLowerCase(locale);
        lowerCase2.getClass();
        e eVar = new e(lowerCase, lowerCase2);
        locale.getClass();
        String lowerCase3 = "sprd".toLowerCase(locale);
        lowerCase3.getClass();
        String lowerCase4 = "DM20C".toLowerCase(locale);
        lowerCase4.getClass();
        a = t.M(new e[]{eVar, new e(lowerCase3, lowerCase4)});
    }
}
