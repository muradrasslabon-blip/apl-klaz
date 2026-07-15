package atd.am;

import androidx.room.coroutines.f;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.security.cert.X509Certificate;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getDeviceData {
    private static int getSDKAppID = 0;
    private static int getSDKReferenceNumber = 1;
    private final atd.af.getSDKReferenceNumber getDeviceData;
    private final List<X509Certificate> getSDKTransactionID;

    /* JADX WARN: Multi-variable type inference failed */
    public getDeviceData(atd.af.getSDKReferenceNumber getsdkreferencenumber, List<? extends X509Certificate> list) {
        getsdkreferencenumber.getClass();
        list.getClass();
        this.getDeviceData = getsdkreferencenumber;
        this.getSDKTransactionID = list;
    }

    public static /* synthetic */ Object getDeviceData(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i4);
        int i9 = ~(i7 | i5);
        int i10 = i8 | i9;
        int i11 = ~i4;
        int i12 = (~((~i5) | i7 | i4)) | (~(i7 | i11 | i5));
        int i13 = (~(i11 | i6)) | i9;
        int i14 = 716963840 * i3;
        int i15 = (227278848 * i2) + (39845888 * i) + i14 + ((-504768533) * i13) + (i12 * (-504768533)) + (1009537066 * i10) + (1221732374 * i4) + ((212195308 * i6) - 2121662464);
        int iC = f.c(i2, 2108813197, ((-1696018712) * i) + i6 + i4 + i3);
        int i16 = i12 * 199;
        int i17 = i13 * 199;
        int i18 = i3 * 362004373;
        int i19 = i * (-1290304248);
        int i20 = i2 * 155295761;
        int iE = f.e(iC, -60686336, i20 + i19 + i18 + i17 + i16 + (i10 * (-398)) + (i4 * 362004174) + ((i6 * 362004572) - 1408384217), -1680474112, ((-1705377792) * iC) + i15);
        if (iE == 1) {
            getDeviceData getdevicedata = (getDeviceData) objArr[0];
            int i21 = getSDKAppID;
            int i22 = i21 & 51;
            int i23 = (i21 | 51) & (~i22);
            int i24 = -(-(i22 << 1));
            int i25 = ((i23 & i24) + (i23 | i24)) % UserVerificationMethods.USER_VERIFY_PATTERN;
            getSDKReferenceNumber = i25;
            List<X509Certificate> list = getdevicedata.getSDKTransactionID;
            getSDKAppID = ((i25 ^ 33) + ((i25 & 33) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return list;
        }
        if (iE == 2) {
            getDeviceData getdevicedata2 = (getDeviceData) objArr[0];
            int i26 = getSDKAppID;
            int i27 = (i26 | 35) << 1;
            int i28 = -(((~i26) & 35) | (i26 & (-36)));
            getSDKReferenceNumber = ((i27 & i28) + (i28 | i27)) % UserVerificationMethods.USER_VERIFY_PATTERN;
            int iHashCode = getdevicedata2.getSDKTransactionID.hashCode() + (getdevicedata2.getDeviceData.hashCode() * 31);
            getSDKReferenceNumber = (getSDKAppID + 1) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return Integer.valueOf(iHashCode);
        }
        if (iE == 3) {
            getDeviceData getdevicedata3 = (getDeviceData) objArr[0];
            StringBuilder sb = new StringBuilder("DirectoryServerKeysResult(publicKey=");
            sb.append(getdevicedata3.getDeviceData);
            sb.append(", rootCertificates=");
            sb.append(getdevicedata3.getSDKTransactionID);
            sb.append(')');
            String string = sb.toString();
            int i29 = getSDKReferenceNumber;
            getSDKAppID = ((i29 ^ 95) + ((i29 & 95) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return string;
        }
        if (iE == 4) {
            return getDeviceData(objArr);
        }
        getDeviceData getdevicedata4 = (getDeviceData) objArr[0];
        int i30 = getSDKAppID;
        int i31 = (((i30 & (-94)) | ((~i30) & 93)) + ((i30 & 93) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        getSDKReferenceNumber = i31;
        atd.af.getSDKReferenceNumber getsdkreferencenumber = getdevicedata4.getDeviceData;
        int i32 = i31 & 71;
        getSDKAppID = f.d((i31 | 71) & (~i32), ~(-(-(i32 << 1))), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
        return getsdkreferencenumber;
    }

    public final atd.af.getSDKReferenceNumber AuthenticationRequestParameters() {
        int sDKAppID = atd.bc.getDeviceData.getSDKAppID();
        int sDKAppID2 = atd.bc.getDeviceData.getSDKAppID();
        return (atd.af.getSDKReferenceNumber) getDeviceData(atd.bc.getDeviceData.getSDKAppID(), atd.bc.getDeviceData.getSDKAppID(), new Object[]{this}, sDKAppID2, -2036884057, sDKAppID, 2036884057);
    }

    public final boolean equals(Object obj) {
        int sDKAppID = atd.bc.getDeviceData.getSDKAppID();
        int sDKAppID2 = atd.bc.getDeviceData.getSDKAppID();
        return ((Boolean) getDeviceData(atd.bc.getDeviceData.getSDKAppID(), atd.bc.getDeviceData.getSDKAppID(), new Object[]{this, obj}, sDKAppID2, 687380418, sDKAppID, -687380414)).booleanValue();
    }

    public final List<X509Certificate> getSDKReferenceNumber() {
        int sDKAppID = atd.bc.getDeviceData.getSDKAppID();
        int sDKAppID2 = atd.bc.getDeviceData.getSDKAppID();
        return (List) getDeviceData(atd.bc.getDeviceData.getSDKAppID(), atd.bc.getDeviceData.getSDKAppID(), new Object[]{this}, sDKAppID2, 855143278, sDKAppID, -855143277);
    }

    public final int hashCode() {
        int sDKAppID = atd.bc.getDeviceData.getSDKAppID();
        int sDKAppID2 = atd.bc.getDeviceData.getSDKAppID();
        return ((Integer) getDeviceData(atd.bc.getDeviceData.getSDKAppID(), atd.bc.getDeviceData.getSDKAppID(), new Object[]{this}, sDKAppID2, -203830788, sDKAppID, 203830790)).intValue();
    }

    public final String toString() {
        int sDKAppID = atd.bc.getDeviceData.getSDKAppID();
        int sDKAppID2 = atd.bc.getDeviceData.getSDKAppID();
        return (String) getDeviceData(atd.bc.getDeviceData.getSDKAppID(), atd.bc.getDeviceData.getSDKAppID(), new Object[]{this}, sDKAppID2, 1667066777, sDKAppID, -1667066774);
    }

    private static /* synthetic */ Object getDeviceData(Object[] objArr) {
        getDeviceData getdevicedata = (getDeviceData) objArr[0];
        Object obj = objArr[1];
        int i = getSDKAppID;
        int i2 = ((i ^ 3) | (i & 3)) << 1;
        int i3 = -(((~i) & 3) | (i & (-4)));
        int i4 = ((i2 | i3) << 1) - (i3 ^ i2);
        int i5 = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
        getSDKReferenceNumber = i5;
        if (i4 % 2 == 0) {
            throw null;
        }
        if (getdevicedata == obj) {
            int i6 = (i5 + 11) % UserVerificationMethods.USER_VERIFY_PATTERN;
            getSDKAppID = i6;
            int i7 = i6 & 75;
            int i8 = (((i6 ^ 75) | i7) << 1) - ((~i7) & (i6 | 75));
            getSDKReferenceNumber = i8 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i8 % 2 != 0) {
                return Boolean.TRUE;
            }
            int i9 = 68 / 0;
            return Boolean.TRUE;
        }
        if (!(obj instanceof getDeviceData)) {
            int i10 = i5 ^ 121;
            int i11 = ((i5 & 121) | i10) << 1;
            int i12 = -i10;
            int i13 = ((i11 | i12) << 1) - (i12 ^ i11);
            getSDKAppID = i13 % UserVerificationMethods.USER_VERIFY_PATTERN;
            return Boolean.valueOf(i13 % 2 != 0);
        }
        getDeviceData getdevicedata2 = (getDeviceData) obj;
        if (!n.d(getdevicedata.getDeviceData, getdevicedata2.getDeviceData)) {
            int i14 = getSDKReferenceNumber;
            int i15 = ((-2) - (((i14 ^ FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS) + ((i14 & FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS) << 1)) ^ (-1))) % UserVerificationMethods.USER_VERIFY_PATTERN;
            getSDKAppID = i15;
            getSDKReferenceNumber = ((i15 & 63) + (i15 | 63)) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return Boolean.FALSE;
        }
        if (n.d(getdevicedata.getSDKTransactionID, getdevicedata2.getSDKTransactionID)) {
            int i16 = getSDKReferenceNumber;
            int i17 = (i16 & 115) + (i16 | 115);
            getSDKAppID = i17 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i17 % 2 == 0) {
                return Boolean.TRUE;
            }
            throw null;
        }
        int i18 = getSDKAppID;
        int i19 = i18 + 31;
        getSDKReferenceNumber = i19 % UserVerificationMethods.USER_VERIFY_PATTERN;
        boolean z = i19 % 2 == 0;
        int i20 = (i18 & 35) + (i18 | 35);
        getSDKReferenceNumber = i20 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i20 % 2 != 0) {
            return Boolean.valueOf(z);
        }
        throw null;
    }
}
