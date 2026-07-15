package okhttp3.internal.platform;

import android.content.Context;
import java.util.List;
import kotlin.collections.g0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class PlatformInitializer implements androidx.startup.b {
    @Override // androidx.startup.b
    public final Object create(Context context) {
        context.getClass();
        e eVar = e.a;
        Object obj = e.a;
        d dVar = obj != null ? (d) obj : null;
        if (dVar != null) {
            dVar.b(context);
        }
        return e.a;
    }

    @Override // androidx.startup.b
    public final List dependencies() {
        return g0.a;
    }
}
