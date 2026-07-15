package androidx.activity.compose;

import androidx.activity.result.ActivityResultLauncher;
import com.braze.l1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends ActivityResultLauncher {
    public final a a;

    public r(a aVar) {
        this.a = aVar;
    }

    @Override // androidx.activity.result.ActivityResultLauncher
    public final void a(Object obj) {
        androidx.activity.result.d dVar = this.a.a;
        if (dVar != null) {
            dVar.a(obj);
        } else {
            l1.a("Launcher has not been initialized");
        }
    }
}
