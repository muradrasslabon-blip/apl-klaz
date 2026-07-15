package com.pierfrancescosoffritti.androidyoutubeplayer.core.player;

import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import com.google.android.exoplayer2.audio.j;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public final Handler a = new Handler(Looper.getMainLooper());
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public i() {
        new AtomicLong(0L);
    }

    @JavascriptInterface
    public final void sendBooleanValue(long j, boolean z) {
        this.a.post(new j(this, j, z));
    }
}
