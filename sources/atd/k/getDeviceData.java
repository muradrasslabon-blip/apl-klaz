package atd.k;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getDeviceData implements cancelled {
    private static int getSDKAppID = 0;
    private static int getSDKTransactionID = 1;

    @Override // atd.k.cancelled
    public final long getSDKAppID() {
        int i = getSDKAppID;
        int i2 = i & 115;
        int i3 = ((i ^ 115) | i2) << 1;
        int i4 = -((i | 115) & (~i2));
        int i5 = ((i3 | i4) << 1) - (i4 ^ i3);
        getSDKTransactionID = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i6 = i5 % 2;
        TimeZone timeZone = TimeZone.getDefault();
        if (i6 == 0) {
            timeZone.getRawOffset();
            throw null;
        }
        long rawOffset = ((long) timeZone.getRawOffset()) / 60000;
        int i7 = getSDKTransactionID;
        int i8 = i7 ^ 119;
        int i9 = -(-((i7 & 119) << 1));
        int i10 = ((i8 | i9) << 1) - (i9 ^ i8);
        getSDKAppID = i10 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i10 % 2 == 0) {
            return rawOffset;
        }
        throw null;
    }
}
