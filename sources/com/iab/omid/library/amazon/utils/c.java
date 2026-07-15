package com.iab.omid.library.amazon.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.iab.omid.library.amazon.adsession.j;
import com.iab.omid.library.prebidorg.adsession.f;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends BroadcastReceiver {
    public final /* synthetic */ int a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        j jVar;
        f fVar;
        switch (this.a) {
            case 0:
                if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                    int intExtra = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                    if (intExtra == 0) {
                        jVar = j.NOT_DETECTED;
                    } else if (intExtra == 1) {
                        jVar = j.UNKNOWN;
                    }
                    d.a = jVar;
                }
                break;
            default:
                if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                    int intExtra2 = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                    if (intExtra2 == 0) {
                        fVar = f.NOT_DETECTED;
                    } else if (intExtra2 == 1) {
                        fVar = f.UNKNOWN;
                    }
                    com.iab.omid.library.prebidorg.utils.c.a = fVar;
                }
                break;
        }
    }
}
