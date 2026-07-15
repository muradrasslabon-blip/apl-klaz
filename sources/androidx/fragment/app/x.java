package androidx.fragment.app;

import androidx.activity.result.ActivityResultLauncher;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class x extends ActivityResultLauncher {
    public final /* synthetic */ AtomicReference a;

    public x(AtomicReference atomicReference) {
        this.a = atomicReference;
    }

    @Override // androidx.activity.result.ActivityResultLauncher
    public final void a(Object obj) {
        ActivityResultLauncher activityResultLauncher = (ActivityResultLauncher) this.a.get();
        if (activityResultLauncher != null) {
            activityResultLauncher.a(obj);
        } else {
            com.braze.l1.a("Operation cannot be started before fragment is in created state");
        }
    }
}
