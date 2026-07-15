package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import androidx.compose.ui.text.input.b0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements androidx.startup.b {
    @Override // androidx.startup.b
    public final Object create(Context context) {
        Choreographer.getInstance().postFrameCallback(new b0(this, context.getApplicationContext()));
        return new com.google.firebase.heartbeatinfo.e(11);
    }

    @Override // androidx.startup.b
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
