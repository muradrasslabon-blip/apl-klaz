package androidx.compose.ui.tooling;

import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.contract.ActivityResultContract;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends ActivityResultRegistry {
    @Override // androidx.activity.result.ActivityResultRegistry
    public final void b(int i, ActivityResultContract activityResultContract, Object obj) {
        throw new IllegalStateException("Calling launch() is not supported in Preview");
    }
}
