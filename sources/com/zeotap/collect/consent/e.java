package com.zeotap.collect.consent;

import android.content.SharedPreferences;
import com.amazon.device.ads.DtbConstants;
import com.zeotap.collect.models.SDKCallback;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final /* synthetic */ SDKCallback a;
    public final /* synthetic */ f b;

    public e(f fVar, SDKCallback sDKCallback) {
        this.b = fVar;
        this.a = sDKCallback;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str.equals(DtbConstants.IABTCF_TC_STRING)) {
            new d(this).start();
        }
    }
}
