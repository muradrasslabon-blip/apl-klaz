package ebk.ui.watchlist;

import android.os.Bundle;
import androidx.activity.compose.m;
import androidx.camera.core.impl.utils.r;
import ebk.ui.base.base_activity.EbkBaseActivity;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class WatchlistActivity extends EbkBaseActivity {
    @Override // ebk.ui.base.base_activity.EbkBaseActivity
    public final ebk.core.tracking.meridian.constants.f l() {
        return ebk.core.tracking.meridian.constants.f.None;
    }

    @Override // ebk.ui.base.base_activity.EbkBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        r.g0(getWindow(), false);
        m.a(this, a.a);
    }
}
