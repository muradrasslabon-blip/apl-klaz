package com.zeotap.collect.consent;

import android.content.SharedPreferences;
import com.amazon.device.ads.DtbConstants;
import com.zeotap.collect.CollectOptions;
import com.zeotap.collect.Options;
import com.zeotap.collect.models.SDKCallback;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.platform.android.g;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public final SharedPreferences a;
    public final Options b = CollectOptions.getInstance().getOptions();
    public e c;

    public f(SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
    }

    public final void a(SDKCallback sDKCallback) {
        if ((this.a.getInt("IABTCF_PolicyVersion", 0) != 0) && !this.a.getString(DtbConstants.IABTCF_TC_STRING, "").isEmpty()) {
            b(sDKCallback);
        }
        g.q("registerConsentListener - Consent Listener to sharedPreference", new Object[0]);
        e eVar = new e(this, sDKCallback);
        this.c = eVar;
        this.a.registerOnSharedPreferenceChangeListener(eVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(com.zeotap.collect.models.SDKCallback r14) {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zeotap.collect.consent.f.b(com.zeotap.collect.models.SDKCallback):void");
    }

    public static Boolean a(List list, String str) {
        int length = str.length();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (length < ((Integer) it.next()).intValue() || str.charAt(r1.intValue() - 1) == '0') {
                return Boolean.FALSE;
            }
        }
        return Boolean.TRUE;
    }
}
