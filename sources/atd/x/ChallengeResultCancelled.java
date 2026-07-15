package atd.x;

import android.app.Application;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeResultCancelled implements ChallengeResultTimeout {
    private static int getSDKAppID = 1;
    private static int getSDKReferenceNumber;
    private final Application AuthenticationRequestParameters;

    public ChallengeResultCancelled(Application application) {
        application.getClass();
        this.AuthenticationRequestParameters = application;
    }

    @Override // atd.x.ChallengeResultTimeout
    public final boolean getSDKAppID() {
        int i = getSDKAppID;
        getSDKReferenceNumber = (((i | 31) << 1) - (i ^ 31)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        boolean zCanRequestPackageInstalls = this.AuthenticationRequestParameters.getPackageManager().canRequestPackageInstalls();
        int i2 = getSDKAppID + 35;
        getSDKReferenceNumber = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 != 0) {
            int i3 = 63 / 0;
        }
        return zCanRequestPackageInstalls;
    }
}
