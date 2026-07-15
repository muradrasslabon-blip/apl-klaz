package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.params.SessionConfiguration;
import android.media.session.MediaSessionManager;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class w {
    public static /* synthetic */ SessionConfiguration a(int i, ArrayList arrayList, Executor executor, k kVar) {
        return new SessionConfiguration(i, arrayList, executor, kVar);
    }

    public static /* synthetic */ void b(int i, int i2, String str) {
        new MediaSessionManager.RemoteUserInfo(str, i, i2);
    }
}
