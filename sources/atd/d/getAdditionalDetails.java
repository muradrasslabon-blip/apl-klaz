package atd.d;

import androidx.room.coroutines.f;
import atd.y.ChallengeResultCompleted;
import atd.y.timedout;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getAdditionalDetails {
    private static int ChallengeResult = 1;
    public static int getDeviceData;
    private static int getMessageVersion;
    public static int getSDKAppID;
    private final int AuthenticationRequestParameters;
    private final byte[] ChallengeResultCancelled;
    private final String getSDKReferenceNumber;
    private final Map<String, List<String>> getSDKTransactionID;

    public getAdditionalDetails(AuthenticationRequestParameters authenticationRequestParameters) {
        this.AuthenticationRequestParameters = authenticationRequestParameters.getSDKTransactionID;
        this.getSDKReferenceNumber = authenticationRequestParameters.getSDKReferenceNumber;
        this.getSDKTransactionID = authenticationRequestParameters.getDeviceData;
        this.ChallengeResultCancelled = authenticationRequestParameters.AuthenticationRequestParameters;
    }

    public static int getDeviceData() {
        int i = getSDKAppID;
        int i2 = i % 8025104;
        getSDKAppID = i + 1;
        if (i2 != 0) {
            return getDeviceData;
        }
        int iB = f.b(210233361);
        getDeviceData = iB;
        return iB;
    }

    private static /* synthetic */ Object getSDKAppID(Object[] objArr) {
        getAdditionalDetails getadditionaldetails = (getAdditionalDetails) objArr[0];
        int i = ChallengeResult;
        getMessageVersion = f.d((i | 68) << 1, i ^ 68, 1, UserVerificationMethods.USER_VERIFY_PATTERN);
        Map<String, List<String>> map = getadditionaldetails.getSDKTransactionID;
        int i2 = (i ^ 97) + ((i & 97) << 1);
        getMessageVersion = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            return map;
        }
        throw null;
    }

    private static /* synthetic */ Object getSDKReferenceNumber(Object[] objArr) {
        getAdditionalDetails getadditionaldetails = (getAdditionalDetails) objArr[0];
        int i = getMessageVersion;
        int i2 = i & 15;
        int i3 = -(-((i ^ 15) | i2));
        int i4 = ((i2 & i3) + (i3 | i2)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        ChallengeResult = i4;
        byte[] bArr = getadditionaldetails.ChallengeResultCancelled;
        if (bArr == null) {
            int i5 = (i4 ^ 95) + ((i4 & 95) << 1);
            getMessageVersion = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i5 % 2 == 0) {
                return null;
            }
            throw null;
        }
        int i6 = i4 | 21;
        int i7 = i6 << 1;
        int i8 = -(i6 & (~(i4 & 21)));
        int i9 = (i7 & i8) + (i8 | i7);
        getMessageVersion = i9 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i9 % 2 == 0) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        int i10 = 35 / 0;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public static /* synthetic */ Object getSDKTransactionID(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~(i7 | i6);
        int i9 = ~(i6 | i5);
        int i10 = i7 | (~i6);
        int i11 = i9 | (~(i10 | i3));
        int i12 = (~i3) | i10;
        int i13 = (748945408 * i2) + (1924136960 * i) + ((-1666056192) * i4) + (1283506547 * i12) + ((-1283506547) * i11) + (1727954202 * i8) + ((-382549644) * i5) + (1345404558 * i6) + 1061748736;
        int iC = f.c(i2, -1730424158, (1134938392 * i) + i6 + i5 + i4);
        return f.e(iC, -1605042176, (i2 * (-1338016710)) + ((i * (-1451741640)) + ((i4 * 1914918157) + ((i12 * 471) + ((i11 * (-471)) + ((i8 * (-942)) + ((i5 * 1914918628) + ((i6 * 1914917686) + 639827133))))))), -230752256, (912850944 * iC) + i13) != 1 ? getSDKReferenceNumber(objArr) : getSDKAppID(objArr);
    }

    public final Map<String, List<String>> AuthenticationRequestParameters() {
        int sDKAppID = timedout.AuthenticationRequestParameters.getSDKAppID();
        int sDKAppID2 = timedout.AuthenticationRequestParameters.getSDKAppID();
        return (Map) getSDKTransactionID(timedout.AuthenticationRequestParameters.getSDKAppID(), timedout.AuthenticationRequestParameters.getSDKAppID(), sDKAppID, sDKAppID2, new Object[]{this}, 952058546, -952058545);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AuthenticationRequestParameters {
        private static int ChallengeResult = 1;
        private static int getSDKAppID;
        byte[] AuthenticationRequestParameters;
        Map<String, List<String>> getDeviceData;
        String getSDKReferenceNumber;
        int getSDKTransactionID;

        private static /* synthetic */ Object AuthenticationRequestParameters(Object[] objArr) {
            AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
            String str = (String) objArr[1];
            int i = ChallengeResult;
            int i2 = ((i ^ 5) + ((i & 5) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
            getSDKAppID = i2;
            authenticationRequestParameters.getSDKReferenceNumber = str;
            int i3 = (i2 ^ FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) + ((i2 & FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) << 1);
            ChallengeResult = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i3 % 2 == 0) {
                int i4 = 88 / 0;
            }
            return authenticationRequestParameters;
        }

        public static /* synthetic */ Object getDeviceData(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
            int i7 = ~i3;
            int i8 = ~i4;
            int i9 = (~(i8 | i5)) | i7;
            int i10 = (~(i7 | (~i5) | i4)) | (~(i7 | i8 | i5));
            int i11 = (~(i5 | i4)) | (~(i3 | i4));
            int i12 = (408289280 * i2) + ((-206831616) * i) + (393871360 * i6) + (481927660 * i11) + (i10 * 481927660) + ((-481927660) * i9) + (875799021 * i4) + (((-88056299) * i3) - 1254686720);
            int iC = f.c(i2, 1880343047, ((-1520811122) * i) + i3 + i4 + i6);
            int i13 = i2 * (-2012083377);
            int iE = f.e(iC, -1027145728, i13 + (i * 644061726) + (i6 * (-660833671)) + (i11 * 140) + (i10 * 140) + (i9 * (-140)) + (i4 * (-660833531)) + ((i3 * (-660833811)) - 1995073173), 814809088, ((-683737088) * iC) + i12);
            return iE != 1 ? iE != 2 ? iE != 3 ? iE != 4 ? getSDKReferenceNumber(objArr) : getDeviceData(objArr) : getSDKTransactionID(objArr) : getSDKAppID(objArr) : AuthenticationRequestParameters(objArr);
        }

        private static /* synthetic */ Object getSDKAppID(Object[] objArr) {
            byte[] bArrCopyOf;
            AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
            byte[] bArr = (byte[]) objArr[1];
            int i = ChallengeResult;
            int i2 = i & 45;
            int i3 = -(-((i ^ 45) | i2));
            int i4 = (i2 ^ i3) + ((i2 & i3) << 1);
            int i5 = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
            getSDKAppID = i5;
            if (i4 % 2 != 0) {
                throw null;
            }
            if (bArr != null) {
                int i6 = (i & (-94)) | ((~i) & 93);
                int i7 = -(-((i & 93) << 1));
                int i8 = (i6 & i7) + (i7 | i6);
                getSDKAppID = i8 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i8 % 2 != 0) {
                    Arrays.copyOf(bArr, bArr.length);
                    throw null;
                }
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                int i9 = i5 & 97;
                ChallengeResult = f.d(((i5 ^ 97) | i9) << 1, ~(-((~i9) & (i5 | 97))), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
                bArrCopyOf = null;
            }
            authenticationRequestParameters.AuthenticationRequestParameters = bArrCopyOf;
            int i10 = ChallengeResult + FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION;
            getSDKAppID = i10 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i10 % 2 == 0) {
                return authenticationRequestParameters;
            }
            throw null;
        }

        private static /* synthetic */ Object getSDKReferenceNumber(Object[] objArr) {
            AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
            Map<String, List<String>> map = (Map) objArr[1];
            int i = ChallengeResult;
            getSDKAppID = (i + 21) % UserVerificationMethods.USER_VERIFY_PATTERN;
            authenticationRequestParameters.getDeviceData = map;
            int i2 = (-2) - ((((i | 116) << 1) - (i ^ 116)) ^ (-1));
            getSDKAppID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i2 % 2 == 0) {
                return authenticationRequestParameters;
            }
            throw null;
        }

        private static /* synthetic */ Object getSDKTransactionID(Object[] objArr) {
            getAdditionalDetails getadditionaldetails = new getAdditionalDetails((AuthenticationRequestParameters) objArr[0]);
            int i = getSDKAppID;
            int i2 = i & FacebookMediationAdapter.ERROR_NULL_CONTEXT;
            int i3 = (i | FacebookMediationAdapter.ERROR_NULL_CONTEXT) & (~i2);
            int i4 = i2 << 1;
            int i5 = ((i3 | i4) << 1) - (i3 ^ i4);
            ChallengeResult = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i5 % 2 != 0) {
                return getadditionaldetails;
            }
            throw null;
        }

        public final getAdditionalDetails getSDKTransactionID() {
            int sDKReferenceNumber = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
            int sDKReferenceNumber2 = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
            return (getAdditionalDetails) getDeviceData(ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber(), ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber(), 1480433641, -1480433638, new Object[]{this}, sDKReferenceNumber, sDKReferenceNumber2);
        }

        public final AuthenticationRequestParameters AuthenticationRequestParameters(Map<String, List<String>> map) {
            int sDKReferenceNumber = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
            int sDKReferenceNumber2 = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
            return (AuthenticationRequestParameters) getDeviceData(ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber(), ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber(), -249606708, 249606708, new Object[]{this, map}, sDKReferenceNumber, sDKReferenceNumber2);
        }

        public final AuthenticationRequestParameters getSDKAppID(String str) {
            int sDKReferenceNumber = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
            int sDKReferenceNumber2 = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
            return (AuthenticationRequestParameters) getDeviceData(ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber(), ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber(), -900930583, 900930584, new Object[]{this, str}, sDKReferenceNumber, sDKReferenceNumber2);
        }

        public final AuthenticationRequestParameters getSDKAppID(int i) {
            return (AuthenticationRequestParameters) getDeviceData(ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber(), ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber(), -58865009, 58865013, new Object[]{this, Integer.valueOf(i)}, ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber(), ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber());
        }

        private static /* synthetic */ Object getDeviceData(Object[] objArr) {
            AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
            int iIntValue = ((Number) objArr[1]).intValue();
            int i = getSDKAppID;
            int i2 = i & 117;
            int i3 = (((i | 117) & (~i2)) + (i2 << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
            ChallengeResult = i3;
            authenticationRequestParameters.getSDKTransactionID = iIntValue;
            int i4 = i3 ^ 71;
            int i5 = ((((i3 & 71) | i4) << 1) - (~(-i4))) - 1;
            getSDKAppID = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i5 % 2 == 0) {
                return authenticationRequestParameters;
            }
            throw null;
        }

        public final AuthenticationRequestParameters getDeviceData(byte[] bArr) {
            int sDKReferenceNumber = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
            int sDKReferenceNumber2 = ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber();
            return (AuthenticationRequestParameters) getDeviceData(ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber(), ChallengeResultCompleted.getSDKTransactionID.getSDKReferenceNumber(), -1918740805, 1918740807, new Object[]{this, bArr}, sDKReferenceNumber, sDKReferenceNumber2);
        }
    }

    public final byte[] getSDKReferenceNumber() {
        int sDKAppID = timedout.AuthenticationRequestParameters.getSDKAppID();
        int sDKAppID2 = timedout.AuthenticationRequestParameters.getSDKAppID();
        return (byte[]) getSDKTransactionID(timedout.AuthenticationRequestParameters.getSDKAppID(), timedout.AuthenticationRequestParameters.getSDKAppID(), sDKAppID, sDKAppID2, new Object[]{this}, 580301817, -580301817);
    }
}
