package ebk.ui.notification_center;

import android.os.Bundle;
import androidx.activity.compose.m;
import ebk.core.tracking.meridian.constants.f;
import ebk.ui.base.base_activity.EbkBaseActivity;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class NotificationCenterActivity extends EbkBaseActivity {
    @Override // ebk.ui.base.base_activity.EbkBaseActivity
    public final f l() {
        return f.NotificationCenter;
    }

    @Override // ebk.ui.base.base_activity.EbkBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m.a(this, a.b);
    }
}
