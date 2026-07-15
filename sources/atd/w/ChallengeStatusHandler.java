package atd.w;

import android.app.Application;
import android.graphics.Color;
import android.os.Build;
import android.telephony.NetworkRegistrationInfo;
import android.telephony.ServiceState;
import android.telephony.TelephonyManager;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeStatusHandler extends InitializeResultSuccess {
    private static char AuthenticationRequestParameters = 0;
    private static int BuildConfig = 0;
    private static int ChallengeResultCancelled = 1;
    private static char getDeviceData = 0;
    private static int getSDKAppID = 0;
    private static int getSDKEphemeralPublicKey = 1;
    private static char getSDKReferenceNumber;
    private static char getSDKTransactionID;

    static {
        getSDKTransactionID();
        Color.rgb(0, 0, 0);
        new AuthenticationRequestParameters((byte) 0);
        BuildConfig = (getSDKEphemeralPublicKey + 51) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ChallengeStatusHandler(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        super(application, authenticationRequestParameters);
        application.getClass();
        authenticationRequestParameters.getClass();
    }

    private final boolean getSDKAppID() throws Throwable {
        int i = getSDKAppID + 121;
        ChallengeResultCancelled = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            getSDKEphemeralPublicKey();
            throw null;
        }
        if (!getSDKEphemeralPublicKey() || !ChallengeResultTimeout()) {
            return false;
        }
        getSDKAppID = (ChallengeResultCancelled + 75) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return true;
    }

    private static ServiceState getSDKTransactionID(TelephonyManager telephonyManager) {
        getSDKAppID = (ChallengeResultCancelled + 7) % UserVerificationMethods.USER_VERIFY_PATTERN;
        ServiceState serviceState = telephonyManager.getServiceState();
        int i = getSDKAppID + 35;
        ChallengeResultCancelled = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            return serviceState;
        }
        throw null;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        ServiceState sDKTransactionID;
        List<NetworkRegistrationInfo> networkRegistrationInfoList;
        int i = getSDKAppID + 59;
        ChallengeResultCancelled = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0 ? Build.VERSION.SDK_INT < 35 : Build.VERSION.SDK_INT < 99) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED);
        }
        if (!getSDKAppID()) {
            DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.MISSING_PERMISSION);
            int i2 = getSDKAppID + 53;
            ChallengeResultCancelled = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i2 % 2 != 0) {
                return failure;
            }
            throw null;
        }
        TelephonyManager telephonyManagerChallengeResult = ChallengeResult();
        if (telephonyManagerChallengeResult == null || (sDKTransactionID = getSDKTransactionID(telephonyManagerChallengeResult)) == null || (networkRegistrationInfoList = sDKTransactionID.getNetworkRegistrationInfoList()) == null) {
            DeviceParameterResult.Failure failure2 = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
            getSDKAppID = (ChallengeResultCancelled + 27) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return failure2;
        }
        boolean z = true;
        if (Objects.nonNull(networkRegistrationInfoList) && networkRegistrationInfoList.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = networkRegistrationInfoList.iterator();
            while (it.hasNext()) {
                ChallengeResultCancelled = (getSDKAppID + 13) % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (((NetworkRegistrationInfo) it.next()).isNonTerrestrialNetwork()) {
                    break;
                }
            }
            z = false;
        }
        return DeviceParameterResult.Success.BooleanValue.m15boximpl(DeviceParameterResult.Success.BooleanValue.m16constructorimpl(z));
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AuthenticationRequestParameters {
        private AuthenticationRequestParameters() {
        }

        public /* synthetic */ AuthenticationRequestParameters(byte b) {
            this();
        }
    }

    public /* synthetic */ ChallengeStatusHandler(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }

    public static void getSDKTransactionID() {
        getSDKTransactionID = (char) 39950;
        AuthenticationRequestParameters = (char) 47943;
        getDeviceData = (char) 4589;
        getSDKReferenceNumber = (char) 55070;
    }
}
