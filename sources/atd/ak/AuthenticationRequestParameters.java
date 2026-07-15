package atd.ak;

import androidx.room.coroutines.f;
import atd.bc.getSDKEphemeralPublicKey;
import atd.x.ChallengeResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRequestParameters implements com.adyen.threeds2.AuthenticationRequestParameters {
    private static int ChallengeResultCancelled = 0;
    private static int getSDKEphemeralPublicKey = 1;
    private String AuthenticationRequestParameters;
    private String getDeviceData;
    private String getMessageVersion;
    private String getSDKAppID;
    private String getSDKReferenceNumber;
    private String getSDKTransactionID;

    public AuthenticationRequestParameters(String str, String str2, String str3, String str4, String str5, String str6) throws Throwable {
        getSDKEphemeralPublicKey.getSDKAppID(str, atd.aa.getDeviceData.SDK_TRANSACTION_ID);
        getSDKEphemeralPublicKey.getSDKAppID(str2, atd.aa.getDeviceData.DEVICE_DATA);
        getSDKEphemeralPublicKey.getSDKAppID(str3, atd.aa.getDeviceData.SDK_EPHEMERAL_PUBLIC_KEY);
        getSDKEphemeralPublicKey.getSDKAppID(str4, atd.aa.getDeviceData.SDK_APP_ID);
        getSDKEphemeralPublicKey.getSDKAppID(str5, atd.aa.getDeviceData.SDK_REFERENCE_NUMBER);
        getSDKEphemeralPublicKey.getSDKAppID(str6, atd.aa.getDeviceData.MESSAGE_VERSION);
        this.getSDKAppID = str;
        this.getSDKTransactionID = str2;
        this.getDeviceData = str3;
        this.getSDKReferenceNumber = str4;
        this.AuthenticationRequestParameters = str5;
        this.getMessageVersion = str6;
    }

    private static /* synthetic */ Object AuthenticationRequestParameters(Object[] objArr) {
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        int i = ChallengeResultCancelled;
        int i2 = (i | 43) << 1;
        int i3 = -(((~i) & 43) | (i & (-44)));
        int i4 = (i2 & i3) + (i3 | i2);
        getSDKEphemeralPublicKey = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i5 = i4 % 2;
        String str = authenticationRequestParameters.getSDKTransactionID;
        if (i5 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ Object getSDKAppID(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i;
        int i9 = ~i2;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i2 | i);
        int i12 = i10 | i11;
        int i13 = i11 * (-1165201990);
        int i14 = (~(i7 | i)) | (~(i7 | i9)) | (~(i9 | i));
        int i15 = 1885863936 * i4;
        int i16 = ((-1249902592) * i6) + ((-1100480512) * i3) + i15 + ((-1165201990) * i14) + i13 + (1165201990 * i12) + ((-1243901369) * i5) + (720661947 * i) + 1572077568;
        int iC = f.c(i6, 266941808, (669352129 * i3) + i + i5 + i4);
        int i17 = i12 * (-582);
        int i18 = i11 * 582;
        int i19 = i14 * 582;
        int i20 = i4 * 1617401855;
        int i21 = i3 * 1244927807;
        int i22 = i6 * (-404665712);
        switch (f.e(iC, -45350912, i22 + i21 + i20 + i19 + i18 + i17 + (i5 * 1617401273) + (i * 1617402437) + 56426783, 1565261824, ((-491520000) * iC) + i16)) {
            case 1:
                return getSDKReferenceNumber(objArr);
            case 2:
                return getSDKTransactionID(objArr);
            case 3:
                AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
                int i23 = ChallengeResultCancelled;
                int i24 = i23 & 123;
                int i25 = ((i23 ^ 123) | i24) << 1;
                int i26 = -((i23 | 123) & (~i24));
                int i27 = (((i25 | i26) << 1) - (i26 ^ i25)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                getSDKEphemeralPublicKey = i27;
                String str = authenticationRequestParameters.getDeviceData;
                ChallengeResultCancelled = f.d((i27 | 6) << 1, i27 ^ 6, 1, UserVerificationMethods.USER_VERIFY_PATTERN);
                return str;
            case 4:
                AuthenticationRequestParameters authenticationRequestParameters2 = (AuthenticationRequestParameters) objArr[0];
                int i28 = ChallengeResultCancelled;
                int i29 = (i28 & (-30)) | ((~i28) & 29);
                int i30 = -(-((i28 & 29) << 1));
                int i31 = ((i29 ^ i30) + ((i30 & i29) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                getSDKEphemeralPublicKey = i31;
                String str2 = authenticationRequestParameters2.getSDKAppID;
                int i32 = i31 & 15;
                ChallengeResultCancelled = (((~i32) & (i31 | 15)) + (i32 << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return str2;
            case 5:
                AuthenticationRequestParameters authenticationRequestParameters3 = (AuthenticationRequestParameters) objArr[0];
                int i33 = (ChallengeResultCancelled + 55) % UserVerificationMethods.USER_VERIFY_PATTERN;
                getSDKEphemeralPublicKey = i33;
                String str3 = authenticationRequestParameters3.getMessageVersion;
                ChallengeResultCancelled = (i33 + 87) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return str3;
            case 6:
                AuthenticationRequestParameters authenticationRequestParameters4 = (AuthenticationRequestParameters) objArr[0];
                int i34 = ChallengeResultCancelled;
                int i35 = i34 & 45;
                getSDKEphemeralPublicKey = f.d((~i35) & (i34 | 45), ~(i35 << 1), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
                String str4 = authenticationRequestParameters4.getSDKReferenceNumber;
                int i36 = i34 & 65;
                getSDKEphemeralPublicKey = f.d(((i34 ^ 65) | i36) << 1, ~(-((i34 | 65) & (~i36))), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
                return str4;
            default:
                return AuthenticationRequestParameters(objArr);
        }
    }

    private static /* synthetic */ Object getSDKReferenceNumber(Object[] objArr) {
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        System.identityHashCode(authenticationRequestParameters);
        System.identityHashCode(authenticationRequestParameters);
        String str = authenticationRequestParameters.AuthenticationRequestParameters;
        int i = ChallengeResultCancelled;
        int i2 = (i & (-116)) | ((~i) & 115);
        int i3 = (i & 115) << 1;
        int i4 = (i2 ^ i3) + ((i3 & i2) << 1);
        getSDKEphemeralPublicKey = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    private static /* synthetic */ Object getSDKTransactionID(Object[] objArr) {
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        int i = ChallengeResultCancelled;
        int i2 = (-2) - ((((i | 22) << 1) - (i ^ 22)) ^ (-1));
        getSDKEphemeralPublicKey = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            authenticationRequestParameters.getSDKAppID = null;
            authenticationRequestParameters.getSDKTransactionID = null;
            authenticationRequestParameters.getDeviceData = null;
            authenticationRequestParameters.getSDKReferenceNumber = null;
            authenticationRequestParameters.AuthenticationRequestParameters = null;
            authenticationRequestParameters.getMessageVersion = null;
            int i3 = 35 / 0;
        } else {
            authenticationRequestParameters.getSDKAppID = null;
            authenticationRequestParameters.getSDKTransactionID = null;
            authenticationRequestParameters.getDeviceData = null;
            authenticationRequestParameters.getSDKReferenceNumber = null;
            authenticationRequestParameters.AuthenticationRequestParameters = null;
            authenticationRequestParameters.getMessageVersion = null;
        }
        int i4 = ((i ^ 63) | (i & 63)) << 1;
        int i5 = -((i & (-64)) | ((~i) & 63));
        getSDKEphemeralPublicKey = ((i4 ^ i5) + ((i4 & i5) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return null;
    }

    @Override // com.adyen.threeds2.AuthenticationRequestParameters
    public final String getDeviceData() {
        return (String) getSDKAppID(1090422577, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), new Object[]{this}, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), -1090422577, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters());
    }

    @Override // com.adyen.threeds2.AuthenticationRequestParameters
    public final String getMessageVersion() {
        return (String) getSDKAppID(688859004, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), new Object[]{this}, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), -688858999, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters());
    }

    @Override // com.adyen.threeds2.AuthenticationRequestParameters
    public final String getSDKEphemeralPublicKey() {
        return (String) getSDKAppID(1775408355, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), new Object[]{this}, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), -1775408352, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters());
    }

    public final void AuthenticationRequestParameters() {
        getSDKAppID(882022779, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), new Object[]{this}, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), -882022777, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters());
    }

    @Override // com.adyen.threeds2.AuthenticationRequestParameters
    public final String getSDKReferenceNumber() {
        return (String) getSDKAppID(437904200, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), new Object[]{this}, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), -437904199, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters());
    }

    @Override // com.adyen.threeds2.AuthenticationRequestParameters
    public final String getSDKTransactionID() {
        return (String) getSDKAppID(-318274702, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), new Object[]{this}, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), 318274706, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters());
    }

    @Override // com.adyen.threeds2.AuthenticationRequestParameters
    public final String getSDKAppID() {
        return (String) getSDKAppID(1501881301, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), new Object[]{this}, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters(), -1501881295, ChallengeResult.AuthenticationRequestParameters.AuthenticationRequestParameters());
    }
}
