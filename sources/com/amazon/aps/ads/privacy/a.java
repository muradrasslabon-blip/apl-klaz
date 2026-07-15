package com.amazon.aps.ads.privacy;

import android.content.SharedPreferences;
import org.prebid.mobile.rendering.sdk.deviceData.managers.UserConsentManager;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ApsPrivacyManager.prefChangeListener$lambda$0((ApsPrivacyManager) obj, sharedPreferences, str);
                break;
            default:
                ((UserConsentManager) obj).c(sharedPreferences, str);
                break;
        }
    }
}
