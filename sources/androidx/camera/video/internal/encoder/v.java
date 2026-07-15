package androidx.camera.video.internal.encoder;

import com.google.firebase.crashlytics.internal.model.t1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v {
    public static u a(String str) {
        str.getClass();
        try {
            return t1.A(new w(androidx.camera.video.internal.utils.a.a(str), str), null);
        } catch (InvalidConfigException e) {
            androidx.camera.core.c.X("VideoEncoderInfoImpl", "Unable to find a VideoEncoderInfoImpl", e);
            return null;
        }
    }
}
