package atd.ad;

import atd.aj.BuildConfig;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AuthenticationRequestParameters {
    private static int AuthenticationRequestParameters = 1;
    private static int getSDKTransactionID;

    static {
        BuildConfig.getSDKTransactionID();
        int i = getSDKTransactionID;
        int i2 = i & FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD;
        int i3 = i | FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD;
        int i4 = ((i2 | i3) << 1) - (i3 ^ i2);
        AuthenticationRequestParameters = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public abstract String AuthenticationRequestParameters();
}
