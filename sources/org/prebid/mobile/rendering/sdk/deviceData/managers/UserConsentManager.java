package org.prebid.mobile.rendering.sdk.deviceData.managers;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import com.amazon.aps.ads.privacy.a;
import com.amazon.device.ads.DtbConstants;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.sdk.BaseManager;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class UserConsentManager extends BaseManager {
    public static Boolean i;
    public static final String[] j = {DtbConstants.IABTCF_GDPR_APPLIES, DtbConstants.IABTCF_TC_STRING, "IABTCF_PurposeConsents", "IABUSPrivacy_String", "IABGPP_HDR_GppString", "IABGPP_GppSID"};
    public int b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public final SharedPreferences h;

    public UserConsentManager(Context context) {
        super(context);
        this.b = -1;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(a());
        this.h = defaultSharedPreferences;
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(new a(this, 1));
    }

    public final boolean b() {
        int i2 = this.b;
        Boolean bool = null;
        Boolean bool2 = i2 == 0 ? Boolean.FALSE : i2 == 1 ? Boolean.TRUE : null;
        String str = this.d;
        if (str != null && str.length() > 0) {
            char cCharAt = str.charAt(0);
            if (cCharAt == '1') {
                bool = Boolean.TRUE;
            } else if (cCharAt == '0') {
                bool = Boolean.FALSE;
            } else {
                LogUtil.e(5, "PrebidMobile", "Can't get GDPR purpose consent, unsupported char: " + cCharAt);
            }
        }
        if ((bool == null && bool2 == null) || (bool == null && Boolean.FALSE.equals(bool2))) {
            return true;
        }
        return Boolean.TRUE.equals(bool);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void c(SharedPreferences sharedPreferences, String str) {
        if (str == null) {
            return;
        }
        try {
            switch (str.hashCode()) {
                case -2004976699:
                    if (str.equals("IABTCF_PurposeConsents")) {
                        this.d = sharedPreferences.getString("IABTCF_PurposeConsents", null);
                    }
                    break;
                case 83641339:
                    if (str.equals(DtbConstants.IABTCF_GDPR_APPLIES)) {
                        this.b = sharedPreferences.getInt(DtbConstants.IABTCF_GDPR_APPLIES, -1);
                    }
                    break;
                case 126060329:
                    if (str.equals("IABGPP_GppSID")) {
                        this.g = sharedPreferences.getString("IABGPP_GppSID", null);
                    }
                    break;
                case 743443760:
                    if (str.equals("IABUSPrivacy_String")) {
                        this.e = sharedPreferences.getString("IABUSPrivacy_String", null);
                    }
                    break;
                case 1218895378:
                    if (str.equals(DtbConstants.IABTCF_TC_STRING)) {
                        this.c = sharedPreferences.getString(DtbConstants.IABTCF_TC_STRING, null);
                    }
                    break;
                case 2023018157:
                    if (str.equals("IABGPP_HDR_GppString")) {
                        this.f = sharedPreferences.getString("IABGPP_HDR_GppString", null);
                    }
                    break;
            }
        } catch (Exception e) {
            LogUtil.b("Failed to update " + str + " " + Log.getStackTraceString(e));
        }
    }
}
