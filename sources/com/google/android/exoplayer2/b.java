package com.google.android.exoplayer2;

import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements AudioManager.OnAudioFocusChangeListener {
    public final Handler a;
    public final /* synthetic */ c b;

    public b(c cVar, Handler handler) {
        this.b = cVar;
        this.a = handler;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        this.a.post(new androidx.camera.camera2.impl.h(this, i, 8));
    }
}
