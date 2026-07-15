package atd.bc;

import androidx.room.coroutines.f;
import atd.z.getSDKAppID;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.reflect.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRequestParameters {
    private static int AuthenticationRequestParameters = 0;
    private static int getDeviceData = 1;
    private String getSDKTransactionID;

    public AuthenticationRequestParameters(String str) {
        str.getClass();
        this.getSDKTransactionID = str;
    }

    private final String AuthenticationRequestParameters() {
        int sDKAppID = getSDKAppID.getSDKTransactionID.getSDKAppID();
        int sDKAppID2 = getSDKAppID.getSDKTransactionID.getSDKAppID();
        return (String) getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 11538006, -11538005, sDKAppID, new Object[]{this}, getSDKAppID.getSDKTransactionID.getSDKAppID(), sDKAppID2);
    }

    public static /* synthetic */ Object getDeviceData(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) throws getSDKTransactionID {
        int i7 = ~i4;
        int i8 = (~(i7 | i3)) | i2;
        int i9 = ~i2;
        int i10 = ~(i9 | i3 | i4);
        int i11 = (~(i4 | i9)) | i3 | (~(i7 | i2));
        int i12 = (808452096 * i5) + (1454768128 * i) + (1303248896 * i6) + ((-14360446) * i11) + (14360446 * i10) + (i8 * 14360446) + (1288888451 * i2) + (1317609343 * i3) + 1063714816;
        int iC = f.c(i5, -2062754392, ((-381402339) * i) + i3 + i2 + i6);
        int i13 = i6 * (-1355236397);
        int i14 = i * (-1583251481);
        int i15 = i5 * 1682205048;
        int iE = f.e(iC, -427491328, i15 + i14 + i13 + (i11 * 294) + (i10 * (-294)) + (i8 * (-294)) + (i2 * (-1355236103)) + ((i3 * (-1355236691)) - 921838429), 844169216, ((-1790509056) * iC) + i12);
        if (iE != 1) {
            return iE != 2 ? iE != 3 ? getSDKAppID(objArr) : getSDKTransactionID(objArr) : getSDKReferenceNumber(objArr);
        }
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        int i16 = getDeviceData;
        int i17 = (((i16 | 47) << 1) - (i16 ^ 47)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        AuthenticationRequestParameters = i17;
        String str = authenticationRequestParameters.getSDKTransactionID;
        if (str == null) {
            throw new getSDKTransactionID();
        }
        getDeviceData = (i17 + 67) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return str;
    }

    private static /* synthetic */ Object getSDKAppID(Object[] objArr) {
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        int i = getDeviceData;
        int i2 = i ^ 31;
        int i3 = -(-((i & 31) << 1));
        int i4 = (i2 ^ i3) + ((i3 & i2) << 1);
        AuthenticationRequestParameters = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i4 % 2 == 0) {
            int sDKAppID = getSDKAppID.getSDKTransactionID.getSDKAppID();
            int sDKAppID2 = getSDKAppID.getSDKTransactionID.getSDKAppID();
            return (String) getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 11538006, -11538005, sDKAppID, new Object[]{authenticationRequestParameters}, getSDKAppID.getSDKTransactionID.getSDKAppID(), sDKAppID2);
        }
        int sDKAppID3 = getSDKAppID.getSDKTransactionID.getSDKAppID();
        int sDKAppID4 = getSDKAppID.getSDKTransactionID.getSDKAppID();
        throw null;
    }

    private static /* synthetic */ Object getSDKReferenceNumber(Object[] objArr) {
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        int i = getDeviceData;
        int i2 = ((i | 83) << 1) - (i ^ 83);
        int i3 = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        AuthenticationRequestParameters = i3;
        if (i2 % 2 != 0) {
            authenticationRequestParameters.getSDKTransactionID = null;
            int i4 = 43 / 0;
        } else {
            authenticationRequestParameters.getSDKTransactionID = null;
        }
        int i5 = ((i3 | 5) << 1) - (i3 ^ 5);
        getDeviceData = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i5 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object getSDKTransactionID(Object[] objArr) {
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        i iVar = (i) objArr[1];
        int i = AuthenticationRequestParameters;
        int i2 = i & 43;
        int i3 = (i | 43) & (~i2);
        int i4 = -(-(i2 << 1));
        int i5 = ((i3 | i4) << 1) - (i3 ^ i4);
        getDeviceData = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i5 % 2 != 0) {
            iVar.getClass();
            int sDKAppID = getSDKAppID.getSDKTransactionID.getSDKAppID();
            int sDKAppID2 = getSDKAppID.getSDKTransactionID.getSDKAppID();
            return (String) getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 11538006, -11538005, sDKAppID, new Object[]{authenticationRequestParameters}, getSDKAppID.getSDKTransactionID.getSDKAppID(), sDKAppID2);
        }
        iVar.getClass();
        int sDKAppID3 = getSDKAppID.getSDKTransactionID.getSDKAppID();
        throw null;
    }

    public final String getSDKTransactionID(i iVar) {
        int sDKAppID = getSDKAppID.getSDKTransactionID.getSDKAppID();
        int sDKAppID2 = getSDKAppID.getSDKTransactionID.getSDKAppID();
        return (String) getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 889709166, -889709163, sDKAppID, new Object[]{this, iVar}, getSDKAppID.getSDKTransactionID.getSDKAppID(), sDKAppID2);
    }

    public final String getSDKTransactionID() {
        int sDKAppID = getSDKAppID.getSDKTransactionID.getSDKAppID();
        int sDKAppID2 = getSDKAppID.getSDKTransactionID.getSDKAppID();
        return (String) getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), -600043858, 600043858, sDKAppID, new Object[]{this}, getSDKAppID.getSDKTransactionID.getSDKAppID(), sDKAppID2);
    }

    public final void getDeviceData() throws getSDKTransactionID {
        int sDKAppID = getSDKAppID.getSDKTransactionID.getSDKAppID();
        int sDKAppID2 = getSDKAppID.getSDKTransactionID.getSDKAppID();
        getDeviceData(getSDKAppID.getSDKTransactionID.getSDKAppID(), 762869508, -762869506, sDKAppID, new Object[]{this}, getSDKAppID.getSDKTransactionID.getSDKAppID(), sDKAppID2);
    }
}
