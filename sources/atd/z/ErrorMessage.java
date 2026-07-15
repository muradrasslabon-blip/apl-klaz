package atd.z;

import android.app.Application;
import android.net.wifi.WifiAvailableChannel;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ErrorMessage extends getErrorCode {
    private static int AuthenticationRequestParameters = 1;
    private static char[] getDeviceData = null;
    private static long getSDKAppID = 0;
    private static int getSDKEphemeralPublicKey = 1;
    private static int getSDKReferenceNumber;
    private static int getSDKTransactionID;

    static {
        getSDKTransactionID();
        ViewConfiguration.getScrollDefaultDelay();
        KeyEvent.getModifierMetaStateMask();
        ViewConfiguration.getScrollBarSize();
        new getSDKReferenceNumber((byte) 0);
        getSDKTransactionID = (getSDKEphemeralPublicKey + 79) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ErrorMessage(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        super(application, authenticationRequestParameters);
        application.getClass();
        authenticationRequestParameters.getClass();
    }

    private static List<WifiAvailableChannel> AuthenticationRequestParameters(WifiManager wifiManager) {
        getSDKReferenceNumber = (AuthenticationRequestParameters + 39) % UserVerificationMethods.USER_VERIFY_PATTERN;
        List<WifiAvailableChannel> usableChannels = wifiManager.getUsableChannels(0, 0);
        usableChannels.getClass();
        getSDKReferenceNumber = (AuthenticationRequestParameters + 123) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return usableChannels;
    }

    public static void getSDKTransactionID() {
        getDeviceData = new char[]{62543, 57105, 41575, 30140};
        getSDKAppID = -6697374642306556128L;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        if (Build.VERSION.SDK_INT < 34) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED);
        }
        getSDKReferenceNumber = (AuthenticationRequestParameters + 43) % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (!ChallengeResultCancelled()) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.MISSING_PERMISSION);
        }
        WifiManager wifiManagerChallengeResult = ChallengeResult();
        if (wifiManagerChallengeResult != null) {
            getSDKReferenceNumber = (AuthenticationRequestParameters + 73) % UserVerificationMethods.USER_VERIFY_PATTERN;
            List<WifiAvailableChannel> listAuthenticationRequestParameters = AuthenticationRequestParameters(wifiManagerChallengeResult);
            if (listAuthenticationRequestParameters != null) {
                ArrayList arrayList = new ArrayList(x.o(listAuthenticationRequestParameters, 10));
                Iterator<T> it = listAuthenticationRequestParameters.iterator();
                AuthenticationRequestParameters = (getSDKReferenceNumber + 75) % UserVerificationMethods.USER_VERIFY_PATTERN;
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(((WifiAvailableChannel) it.next()).getFrequencyMhz()));
                    getSDKReferenceNumber = (AuthenticationRequestParameters + 1) % UserVerificationMethods.USER_VERIFY_PATTERN;
                }
                return DeviceParameterResult.Success.StringsListValue.m57boximpl(DeviceParameterResult.Success.StringsListValue.m58constructorimpl(arrayList));
            }
        }
        return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKReferenceNumber {
        public static int AuthenticationRequestParameters;
        public static int getSDKAppID;

        private getSDKReferenceNumber() {
        }

        public static int AuthenticationRequestParameters() {
            int i = AuthenticationRequestParameters;
            int i2 = i % 7232780;
            AuthenticationRequestParameters = i + 1;
            if (i2 != 0) {
                return getSDKAppID;
            }
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            getSDKAppID = iMaxMemory;
            return iMaxMemory;
        }

        public /* synthetic */ getSDKReferenceNumber(byte b) {
            this();
        }
    }

    public /* synthetic */ ErrorMessage(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }
}
