package org.prebid.mobile.rendering.utils.device;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import org.prebid.mobile.rendering.sdk.c;
import org.prebid.mobile.rendering.views.webview.mraid.JsExecutor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class DeviceVolumeObserver extends ContentObserver {
    public final Context a;
    public final AudioManager b;
    public final c c;
    public Float d;

    public DeviceVolumeObserver(Context context, Handler handler, c cVar) {
        super(handler);
        this.a = context;
        this.b = (AudioManager) context.getSystemService("audio");
        this.c = cVar;
    }

    public final Float a() {
        AudioManager audioManager = this.b;
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        if (streamMaxVolume < 0 || streamVolume < 0) {
            return null;
        }
        float f = streamVolume / streamMaxVolume;
        if (f > 1.0f) {
            f = 1.0f;
        }
        return Float.valueOf(f * 100.0f);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        Float fA = a();
        if (fA == null || !fA.equals(this.d)) {
            this.d = fA;
            ((JsExecutor) this.c.a).c("mraid.onAudioVolumeChange(" + fA + ");");
        }
    }
}
