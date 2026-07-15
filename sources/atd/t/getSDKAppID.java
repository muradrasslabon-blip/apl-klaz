package atd.t;

import android.app.Application;
import android.provider.Settings;
import androidx.room.coroutines.f;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKAppID implements getSDKReferenceNumber {
    private static int AuthenticationRequestParameters = 1;
    private static int getSDKAppID;
    private final Application getDeviceData;

    public getSDKAppID(Application application) {
        application.getClass();
        this.getDeviceData = application;
    }

    @Override // atd.t.getSDKReferenceNumber
    public final String AuthenticationRequestParameters(String str) {
        getSDKAppID = (AuthenticationRequestParameters + 25) % UserVerificationMethods.USER_VERIFY_PATTERN;
        str.getClass();
        String string = Settings.Global.getString(this.getDeviceData.getContentResolver(), str);
        int i = getSDKAppID;
        AuthenticationRequestParameters = f.d(((i ^ 113) | (i & 113)) << 1, ~(-(((~i) & 113) | (i & (-114)))), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
        return string;
    }
}
