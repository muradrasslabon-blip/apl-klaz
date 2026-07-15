package atd.ac;

import androidx.room.coroutines.f;
import atd.am.getSDKEphemeralPublicKey;
import atd.h.getSDKReferenceNumber;
import atd.y.getSDKAppID;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKAppID extends Exception {
    private static int AuthenticationRequestParameters = 1;
    private static int getDeviceData = 0;
    private static int getMessageVersion = 1;
    private static int getSDKEphemeralPublicKey;
    private final getSDKReferenceNumber getSDKAppID;
    private final getSDKEphemeralPublicKey getSDKReferenceNumber;
    private final atd.am.getSDKReferenceNumber getSDKTransactionID;

    static {
        new getDeviceData((byte) 0);
        int i = getMessageVersion;
        int i2 = i & 45;
        int i3 = i2 + ((i ^ 45) | i2);
        getSDKEphemeralPublicKey = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public getSDKAppID(String str, getSDKReferenceNumber getsdkreferencenumber, getSDKEphemeralPublicKey getsdkephemeralpublickey, atd.am.getSDKReferenceNumber getsdkreferencenumber2) {
        super(str);
        str.getClass();
        getsdkreferencenumber.getClass();
        getsdkephemeralpublickey.getClass();
        getsdkreferencenumber2.getClass();
        this.getSDKAppID = getsdkreferencenumber;
        this.getSDKReferenceNumber = getsdkephemeralpublickey;
        this.getSDKTransactionID = getsdkreferencenumber2;
    }

    public static /* synthetic */ Object AuthenticationRequestParameters(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = (~(i7 | i4)) | i5;
        int i9 = ((-249289968) * i8) + ((-1745228167) * i2) + (526900465 * i5) + 74317824;
        int i10 = (~(i7 | (~i4))) | (~((~i5) | i7)) | (~(i5 | i2 | i4));
        int i11 = ~(i4 | i5);
        int i12 = ((-366739456) * i6) + (1331953664 * i) + (277610496 * i3) + ((-2022838664) * i11) + (2022838664 * i10) + i9;
        int iC = f.c(i6, 135932771, ((-813770285) * i) + i5 + i2 + i3);
        int i13 = i8 * (-720);
        int i14 = i10 * (-360);
        int i15 = i11 * 360;
        int i16 = i3 * 1149713731;
        int i17 = i * 1918847289;
        int i18 = i6 * (-2006650391);
        int iE = f.e(iC, 460980224, i18 + i17 + i16 + i15 + i14 + i13 + (i2 * 1149714091) + (i5 * 1149714451) + 247108311, -1418592256, ((-1308753920) * iC) + i12);
        if (iE == 1) {
            return getSDKTransactionID(objArr);
        }
        if (iE == 2) {
            return getSDKReferenceNumber(objArr);
        }
        getSDKAppID getsdkappid = (getSDKAppID) objArr[0];
        int i19 = getDeviceData;
        int i20 = i19 & 99;
        int i21 = (i19 ^ 99) | i20;
        AuthenticationRequestParameters = ((i20 & i21) + (i20 | i21)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        getSDKReferenceNumber getsdkreferencenumber = getsdkappid.getSDKAppID;
        AuthenticationRequestParameters = (((i19 | 23) << 1) - (i19 ^ 23)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return getsdkreferencenumber;
    }

    private static /* synthetic */ Object getSDKReferenceNumber(Object[] objArr) {
        getSDKAppID getsdkappid = (getSDKAppID) objArr[0];
        int i = AuthenticationRequestParameters;
        int i2 = i & 45;
        int i3 = (i ^ 45) | i2;
        getDeviceData = (((i2 | i3) << 1) - (i2 ^ i3)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        getSDKEphemeralPublicKey getsdkephemeralpublickey = getsdkappid.getSDKReferenceNumber;
        int i4 = i + 39;
        getDeviceData = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i4 % 2 != 0) {
            int i5 = 49 / 0;
        }
        return getsdkephemeralpublickey;
    }

    private static /* synthetic */ Object getSDKTransactionID(Object[] objArr) {
        getSDKAppID getsdkappid = (getSDKAppID) objArr[0];
        int i = AuthenticationRequestParameters;
        int i2 = ((i ^ 10) + ((i & 10) << 1)) - 1;
        getDeviceData = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i3 = i2 % 2;
        atd.am.getSDKReferenceNumber getsdkreferencenumber = getsdkappid.getSDKTransactionID;
        if (i3 == 0) {
            return getsdkreferencenumber;
        }
        throw null;
    }

    public final getSDKReferenceNumber getDeviceData() {
        int iAuthenticationRequestParameters = getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters();
        int iAuthenticationRequestParameters2 = getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters();
        return (getSDKReferenceNumber) AuthenticationRequestParameters(getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters(), new Object[]{this}, -1765154184, iAuthenticationRequestParameters2, iAuthenticationRequestParameters, 1765154184, getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters());
    }

    public final atd.am.getSDKReferenceNumber getSDKAppID() {
        int iAuthenticationRequestParameters = getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters();
        int iAuthenticationRequestParameters2 = getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters();
        return (atd.am.getSDKReferenceNumber) AuthenticationRequestParameters(getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters(), new Object[]{this}, -1231393214, iAuthenticationRequestParameters2, iAuthenticationRequestParameters, 1231393215, getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters());
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getDeviceData {
        private getDeviceData() {
        }

        public /* synthetic */ getDeviceData(byte b) {
            this();
        }
    }

    public /* synthetic */ getSDKAppID(String str, getSDKReferenceNumber getsdkreferencenumber, getSDKEphemeralPublicKey getsdkephemeralpublickey, byte b) {
        this(str, getsdkreferencenumber, getsdkephemeralpublickey, atd.am.getSDKReferenceNumber.NONE);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public getSDKAppID(String str, getSDKReferenceNumber getsdkreferencenumber, getSDKEphemeralPublicKey getsdkephemeralpublickey) {
        this(str, getsdkreferencenumber, getsdkephemeralpublickey, atd.am.getSDKReferenceNumber.NONE);
        str.getClass();
        getsdkreferencenumber.getClass();
        getsdkephemeralpublickey.getClass();
    }

    public final getSDKEphemeralPublicKey getSDKReferenceNumber() {
        int iAuthenticationRequestParameters = getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters();
        int iAuthenticationRequestParameters2 = getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters();
        return (getSDKEphemeralPublicKey) AuthenticationRequestParameters(getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters(), new Object[]{this}, -1410018444, iAuthenticationRequestParameters2, iAuthenticationRequestParameters, 1410018446, getSDKAppID.getSDKTransactionID.AuthenticationRequestParameters());
    }
}
