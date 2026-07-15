package atd.ar;

import android.content.Context;
import androidx.room.coroutines.f;
import atd.as.getMessageVersion;
import atd.k.ChallengeResultError;
import com.adyen.threeds2.Warning;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKAppID extends AuthenticationRequestParameters {
    private static int getDeviceData = 0;
    private static int getSDKAppID = 1;
    private final atd.aq.getSDKAppID getSDKTransactionID;

    public getSDKAppID(atd.aq.getSDKAppID getsdkappid) {
        getsdkappid.getClass();
        this.getSDKTransactionID = getsdkappid;
    }

    public static /* synthetic */ Object getDeviceData(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = i4 | i7 | (~i2);
        int i9 = ~i4;
        int i10 = (~(i2 | i7)) | (~(i7 | i9));
        int i11 = ((-742522880) * i3) + ((-1056047104) * i) + ((-669908992) * i5) + ((-4778405) * i10) + (i9 * (-4778405)) + (4778405 * i8) + ((-674687396) * i4) + (((-665130586) * i6) - 357761024);
        int iC = f.c(i3, 1942122663, ((-92689393) * i) + i6 + i4 + i5);
        return f.e(iC, 173867008, (i3 * (-1279783457)) + ((i * 439444615) + ((i5 * 1048061961) + ((i10 * 307) + ((i9 * 307) + ((i8 * (-307)) + ((i4 * 1048062268) + ((i6 * 1048061654) + 1366922925))))))), -1898250240, ((-592117760) * iC) + i11) != 1 ? AuthenticationRequestParameters(objArr) : getSDKReferenceNumber(objArr);
    }

    private static Object getSDKReferenceNumber(Object[] objArr) {
        Object nVar;
        boolean z = false;
        getSDKAppID getsdkappid = (getSDKAppID) objArr[0];
        Context context = (Context) objArr[1];
        int i = getDeviceData;
        int i2 = i & 35;
        int i3 = ((i ^ 35) | i2) << 1;
        int i4 = -((i | 35) & (~i2));
        getSDKAppID = (((i3 | i4) << 1) - (i4 ^ i3)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        context.getClass();
        try {
            if (getsdkappid.getSDKTransactionID.getSDKTransactionID(context)) {
                getSDKAppID = (getDeviceData + 59) % UserVerificationMethods.USER_VERIFY_PATTERN;
            } else {
                int iIdentityHashCode = System.identityHashCode(getsdkappid);
                int i5 = ~iIdentityHashCode;
                int i6 = 116911081 ^ i5;
                int i7 = 116911081 & i5;
                int i8 = (i7 & i6) | (i6 ^ i7);
                int i9 = (i8 | (~i8)) & (~i8);
                int i10 = i9 ^ 1224741892;
                int i11 = i9 & 1224741892;
                int i12 = (i11 & i10) | (i10 ^ i11);
                int i13 = (-34023881) & iIdentityHashCode;
                int i14 = ~(i13 | ((~i13) & ((-34023881) | iIdentityHashCode)));
                int i15 = i12 & i14;
                int i16 = (i12 | i14) & (~i15);
                int i17 = ((i16 & i15) | (i16 ^ i15)) * (-713);
                int i18 = 1448845068 & i17;
                int i19 = ((~((iIdentityHashCode & (-34023881)) | ((-34023881) & i5) | (34023880 & iIdentityHashCode))) * 1426) + ((i18 - (~((i17 ^ 1448845068) | i18))) - 1);
                int i20 = 1307629093 ^ i5;
                int i21 = i5 & 1307629093;
                int i22 = (i21 & i20) | (i20 ^ i21);
                int i23 = -(~(((i22 | (~i22)) & (~i22)) * 713));
                int i24 = ((i19 ^ i23) + ((i19 & i23) << 1)) - 1;
                int sDKReferenceNumber = ChallengeResultError.getDeviceData.getSDKReferenceNumber();
                int i25 = ~sDKReferenceNumber;
                int i26 = (1331244857 & i25) | ((~i25) & (-1331244858));
                int i27 = i25 & (-1331244858);
                int i28 = ~((i26 & i27) | (i26 ^ i27));
                int i29 = (-1225811093) & i28;
                int i30 = (i28 | (-1225811093)) & (~i29);
                int i31 = -(~(-(-(((i30 & i29) | (i30 ^ i29)) * (-1042)))));
                int i32 = (((834328062 | i31) << 1) - (i31 ^ 834328062)) - 1;
                int i33 = (-1331244858) & sDKReferenceNumber;
                int i34 = (~i33) & ((-1331244858) | sDKReferenceNumber);
                int i35 = ~sDKReferenceNumber;
                int i36 = -(-(((i33 & i34) | (i34 ^ i33)) * 521));
                int i37 = (i32 ^ i36) + ((i36 & i32) << 1);
                int i38 = (1225811092 & i35) | (sDKReferenceNumber & (-1225811093));
                int i39 = 1225811092 & sDKReferenceNumber;
                int i40 = ~((i39 & i38) | (i38 ^ i39));
                int i41 = (-1331261374) & i40;
                int i42 = (i40 | (-1331261374)) & (~i41);
                int i43 = (i42 & i41) | (i42 ^ i41);
                int i44 = (sDKReferenceNumber | i35) & i25;
                int i45 = (i44 & (-1225811093)) | (i44 ^ (-1225811093));
                int i46 = i45 & (-1331244858);
                int i47 = (i45 | (-1331244858)) & (~i46);
                int i48 = ~((i47 & i46) | (i47 ^ i46));
                int i49 = ((~i48) & i43) | ((~i43) & i48);
                int i50 = i48 & i43;
                int i51 = -(-(((i50 & i49) | (i49 ^ i50)) * 521));
                int i52 = i37 & i51;
                int i53 = (i51 | i37) & (~i52);
                int i54 = -(-(i52 << 1));
                if (i24 <= (i53 & i54) + (i53 | i54)) {
                    z = true;
                }
            }
            nVar = Boolean.valueOf(z);
            int i55 = getDeviceData;
            int i56 = i55 & 71;
            getSDKAppID = (((i55 | 71) & (~i56)) + (i56 << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        } catch (Throwable th) {
            nVar = new n(th);
        }
        Object obj = Boolean.TRUE;
        if (nVar instanceof n) {
            int i57 = getDeviceData;
            int i58 = i57 & 93;
            int i59 = -(-(i57 | 93));
            int i60 = (i58 & i59) + (i58 | i59);
            getSDKAppID = i60 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i60 % 2 == 0) {
                throw null;
            }
            int i61 = (i57 & (-22)) | ((~i57) & 21);
            int i62 = -(-((i57 & 21) << 1));
            getSDKAppID = ((i61 ^ i62) + ((i62 & i61) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
            nVar = obj;
        } else {
            int i63 = getDeviceData;
            int i64 = i63 & 87;
            int i65 = (i63 | 87) & (~i64);
            int i66 = i64 << 1;
            getSDKAppID = ((i65 & i66) + (i65 | i66)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        }
        Boolean bool = (Boolean) nVar;
        int i67 = getDeviceData;
        int i68 = i67 ^ 73;
        int i69 = -(-((i67 & 73) << 1));
        getSDKAppID = ((i68 ^ i69) + ((i69 & i68) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return bool;
    }

    @Override // atd.ar.AuthenticationRequestParameters
    public final boolean AuthenticationRequestParameters(Context context) {
        int sDKReferenceNumber = ChallengeResultError.getDeviceData.getSDKReferenceNumber();
        int sDKReferenceNumber2 = ChallengeResultError.getDeviceData.getSDKReferenceNumber();
        return ((Boolean) getDeviceData(ChallengeResultError.getDeviceData.getSDKReferenceNumber(), sDKReferenceNumber, new Object[]{this, context}, ChallengeResultError.getDeviceData.getSDKReferenceNumber(), 117339568, sDKReferenceNumber2, -117339567)).booleanValue();
    }

    private static /* synthetic */ Object AuthenticationRequestParameters(Object[] objArr) {
        int i = getDeviceData;
        int i2 = i & 57;
        int i3 = ((((i ^ 57) | i2) << 1) - (~(-((i | 57) & (~i2))))) - 1;
        getSDKAppID = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i4 = i3 % 2;
        getMessageVersion getmessageversion = getMessageVersion.getDeviceData;
        if (i4 != 0) {
            return getmessageversion;
        }
        throw null;
    }

    @Override // atd.ar.AuthenticationRequestParameters
    public final Warning AuthenticationRequestParameters() {
        int sDKReferenceNumber = ChallengeResultError.getDeviceData.getSDKReferenceNumber();
        int sDKReferenceNumber2 = ChallengeResultError.getDeviceData.getSDKReferenceNumber();
        return (Warning) getDeviceData(ChallengeResultError.getDeviceData.getSDKReferenceNumber(), sDKReferenceNumber, new Object[]{this}, ChallengeResultError.getDeviceData.getSDKReferenceNumber(), -238718523, sDKReferenceNumber2, 238718523);
    }
}
