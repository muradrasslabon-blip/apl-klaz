package atd.t;

import android.app.Application;
import android.provider.Settings;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKTransactionID implements getSDKReferenceNumber {
    private static int getSDKAppID = 1;
    private static int getSDKTransactionID;
    private final Application getSDKReferenceNumber;

    public getSDKTransactionID(Application application) {
        application.getClass();
        this.getSDKReferenceNumber = application;
    }

    @Override // atd.t.getSDKReferenceNumber
    public final String AuthenticationRequestParameters(String str) {
        int i = getSDKAppID;
        int i2 = (i & (-50)) | ((~i) & 49);
        int i3 = -(-((i & 49) << 1));
        int i4 = (i2 ^ i3) + ((i3 & i2) << 1);
        getSDKTransactionID = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i4 % 2 != 0) {
            str.getClass();
            Settings.Secure.getString(this.getSDKReferenceNumber.getContentResolver(), str);
            throw null;
        }
        str.getClass();
        String string = Settings.Secure.getString(this.getSDKReferenceNumber.getContentResolver(), str);
        int i5 = getSDKTransactionID + FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION;
        getSDKAppID = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i5 % 2 != 0) {
            return string;
        }
        throw null;
    }
}
