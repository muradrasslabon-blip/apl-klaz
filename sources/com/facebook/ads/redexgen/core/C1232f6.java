package com.facebook.ads.redexgen.core;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.f6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1232f6 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ C01093r A00;

    public C1232f6(C01093r c01093r) {
        this.A00 = c01093r;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        new Handler(Looper.getMainLooper()).post(new C0344Dl(this, i));
    }
}
