package atd.ah;

import android.os.Process;
import androidx.room.coroutines.f;
import atd.n.ChallengeResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKAppID {
    private static int BuildConfig = 0;
    private static int ChallengeResultCancelled = 1;
    public static int getDeviceData;
    public static int getSDKReferenceNumber;
    private final byte[] AuthenticationRequestParameters;
    private final byte[] getSDKAppID;
    private final byte[] getSDKTransactionID;

    public getSDKAppID(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.AuthenticationRequestParameters = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        this.getSDKTransactionID = bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : null;
        this.getSDKAppID = bArr3 != null ? Arrays.copyOf(bArr3, bArr3.length) : null;
    }

    public static int AuthenticationRequestParameters() {
        int i = getDeviceData;
        int i2 = i % 6243167;
        getDeviceData = i + 1;
        if (i2 != 0) {
            return getSDKReferenceNumber;
        }
        int iMyTid = Process.myTid();
        getSDKReferenceNumber = iMyTid;
        return iMyTid;
    }

    private static /* synthetic */ Object getSDKAppID(Object[] objArr) {
        getSDKAppID getsdkappid = (getSDKAppID) objArr[0];
        int i = BuildConfig;
        ChallengeResultCancelled = (((i | 25) << 1) - (i ^ 25)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        byte[] bArr = getsdkappid.AuthenticationRequestParameters;
        if (bArr != null) {
            int i2 = ((i | 69) << 1) - (i ^ 69);
            ChallengeResultCancelled = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i2 % 2 == 0) {
                Arrays.fill(bArr, (byte) 1);
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            int i3 = BuildConfig;
            int i4 = i3 & 47;
            ChallengeResultCancelled = f.d((i3 | 47) & (~i4), ~(i4 << 1), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
        }
        byte[] bArr2 = getsdkappid.getSDKTransactionID;
        if (bArr2 != null) {
            ChallengeResultCancelled = (BuildConfig + 71) % UserVerificationMethods.USER_VERIFY_PATTERN;
            Arrays.fill(bArr2, (byte) 0);
            int i5 = BuildConfig;
            int i6 = i5 ^ 29;
            ChallengeResultCancelled = f.d(((i5 & 29) | i6) << 1, ~(-i6), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
        }
        byte[] bArr3 = getsdkappid.getSDKAppID;
        if (bArr3 != null) {
            int i7 = BuildConfig;
            int i8 = i7 & 105;
            ChallengeResultCancelled = f.d(((i7 ^ 105) | i8) << 1, ~(-((i7 | 105) & (~i8))), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
            Arrays.fill(bArr3, (byte) 0);
            int i9 = BuildConfig;
            int i10 = i9 | 87;
            ChallengeResultCancelled = f.d(i10 << 1, ~(-((~(i9 & 87)) & i10)), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
        }
        int i11 = BuildConfig;
        int i12 = i11 & 7;
        int i13 = -(-((i11 ^ 7) | i12));
        int i14 = ((i12 | i13) << 1) - (i13 ^ i12);
        ChallengeResultCancelled = i14 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i14 % 2 == 0) {
            int i15 = 35 / 0;
        }
        return null;
    }

    public static /* synthetic */ Object getSDKReferenceNumber(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i4);
        int i11 = i9 | i10 | (~(i8 | i4));
        int i12 = i6 | i10;
        int i13 = ~i4;
        int i14 = (~(i6 | i13 | i3)) | (~(i7 | i13 | i8)) | (~(i8 | i3 | i4));
        int i15 = (1577058304 * i) + (494927872 * i5) + (276824064 * i2) + (935884852 * i14) + (i12 * 935884852) + ((-1871769704) * i11) + ((-659060787) * i4) + ((1212708917 * i3) - 1912602624);
        int iC = f.c(i, -1277752516, ((-1329026341) * i5) + i3 + i4 + i2);
        int i16 = i14 * 252;
        int i17 = i2 * 595972219;
        int i18 = i5 * (-1341978823);
        int i19 = i * 731850196;
        int iE = f.e(iC, 1869086720, i19 + i18 + i17 + i16 + (i12 * 252) + (i11 * (-504)) + (i4 * 595971967) + (i3 * 595972471) + 129777640, -846725120, ((-1783103488) * iC) + i15);
        if (iE != 1) {
            return iE != 2 ? getSDKReferenceNumber(objArr) : getSDKAppID(objArr);
        }
        getSDKAppID getsdkappid = (getSDKAppID) objArr[0];
        int i20 = ChallengeResultCancelled;
        int i21 = i20 & 115;
        BuildConfig = f.d(i21, ~(-(-((i20 ^ 115) | i21))), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
        byte[] bArr = getsdkappid.getSDKTransactionID;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int i22 = BuildConfig;
        ChallengeResultCancelled = (((i22 & (-100)) | ((~i22) & 99)) + ((i22 & 99) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return bArrCopyOf;
    }

    public final void getDeviceData() {
        int sDKAppID = ChallengeResult.getSDKTransactionID.getSDKAppID();
        getSDKReferenceNumber(new Object[]{this}, ChallengeResult.getSDKTransactionID.getSDKAppID(), ChallengeResult.getSDKTransactionID.getSDKAppID(), -309456216, 309456218, ChallengeResult.getSDKTransactionID.getSDKAppID(), sDKAppID);
    }

    public final byte[] getSDKAppID() {
        int sDKAppID = ChallengeResult.getSDKTransactionID.getSDKAppID();
        return (byte[]) getSDKReferenceNumber(new Object[]{this}, ChallengeResult.getSDKTransactionID.getSDKAppID(), ChallengeResult.getSDKTransactionID.getSDKAppID(), -799161082, 799161082, ChallengeResult.getSDKTransactionID.getSDKAppID(), sDKAppID);
    }

    private static /* synthetic */ Object getSDKReferenceNumber(Object[] objArr) {
        getSDKAppID getsdkappid = (getSDKAppID) objArr[0];
        int i = BuildConfig;
        int i2 = (i ^ 83) + ((i & 83) << 1);
        ChallengeResultCancelled = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i3 = i2 % 2;
        byte[] bArr = getsdkappid.getSDKAppID;
        if (i3 == 0) {
            Arrays.copyOf(bArr, bArr.length);
            throw null;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int i4 = ChallengeResultCancelled;
        BuildConfig = f.d((i4 | 70) << 1, i4 ^ 70, 1, UserVerificationMethods.USER_VERIFY_PATTERN);
        return bArrCopyOf;
    }

    public final byte[] getSDKReferenceNumber() {
        int sDKAppID = ChallengeResult.getSDKTransactionID.getSDKAppID();
        return (byte[]) getSDKReferenceNumber(new Object[]{this}, ChallengeResult.getSDKTransactionID.getSDKAppID(), ChallengeResult.getSDKTransactionID.getSDKAppID(), -1853715844, 1853715845, ChallengeResult.getSDKTransactionID.getSDKAppID(), sDKAppID);
    }
}
