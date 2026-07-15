package atd.d;

import androidx.room.coroutines.f;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
final class ChallengeResult extends getSDKAppID {
    private static int getSDKReferenceNumber = 1;
    private static int getSDKTransactionID;

    @Override // atd.d.getSDKAppID
    public final HttpURLConnection getSDKAppID(HttpURLConnection httpURLConnection) {
        int i = getSDKReferenceNumber;
        int iD = f.d((i | 85) << 1, ~(-(((~i) & 85) | (i & (-86)))), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
        getSDKTransactionID = iD;
        int i2 = iD + 95;
        getSDKReferenceNumber = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 != 0) {
            return httpURLConnection;
        }
        throw null;
    }
}
