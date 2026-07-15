package androidx.compose.foundation.text;

import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends ContentObserver {
    public final /* synthetic */ p a;
    public final /* synthetic */ androidx.compose.runtime.b1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(p pVar, androidx.compose.runtime.b1 b1Var, Handler handler) {
        super(handler);
        this.a = pVar;
        this.b = b1Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        p pVar = this.a;
        pVar.getClass();
        boolean z2 = true;
        try {
            if (Settings.System.getInt(pVar.a, "show_password") <= 0) {
                z2 = false;
            }
        } catch (Exception e) {
            Log.w("BasicSecureTextField", "Failed to fetch show password setting, using value: true", e);
        }
        this.b.setValue(Boolean.valueOf(z2));
    }
}
