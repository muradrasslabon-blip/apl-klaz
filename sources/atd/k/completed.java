package atd.k;

import android.text.TextUtils;
import atd.n.getSDKTransactionID;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class completed extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static int AuthenticationRequestParameters = 1;
    private static int getDeviceData = 1;
    private static int getSDKAppID;
    private static long getSDKReferenceNumber;
    private static int getSDKTransactionID;

    static {
        getSDKAppID();
        TextUtils.getOffsetBefore("", 0);
        new getSDKAppID((byte) 0);
        getSDKAppID = (getDeviceData + 53) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public static void getSDKAppID() {
        getSDKReferenceNumber = 934209957780504662L;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() {
        DeviceParameterResult failure;
        int i = AuthenticationRequestParameters + FacebookMediationAdapter.ERROR_NULL_CONTEXT;
        getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        try {
            if (i % 2 != 0) {
                atd.e.getSDKEphemeralPublicKey getsdkephemeralpublickey = atd.e.getSDKEphemeralPublicKey.getSDKReferenceNumber;
                int sDKAppID = getSDKTransactionID.getSDKAppID.getSDKAppID();
                failure = DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl((String) atd.e.getSDKEphemeralPublicKey.AuthenticationRequestParameters(-899766066, getSDKTransactionID.getSDKAppID.getSDKAppID(), sDKAppID, new Object[0], getSDKTransactionID.getSDKAppID.getSDKAppID(), getSDKTransactionID.getSDKAppID.getSDKAppID(), 899766066)));
                int i2 = 81 / 0;
            } else {
                atd.e.getSDKEphemeralPublicKey getsdkephemeralpublickey2 = atd.e.getSDKEphemeralPublicKey.getSDKReferenceNumber;
                int sDKAppID2 = getSDKTransactionID.getSDKAppID.getSDKAppID();
                failure = DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl((String) atd.e.getSDKEphemeralPublicKey.AuthenticationRequestParameters(-899766066, getSDKTransactionID.getSDKAppID.getSDKAppID(), sDKAppID2, new Object[0], getSDKTransactionID.getSDKAppID.getSDKAppID(), getSDKTransactionID.getSDKAppID.getSDKAppID(), 899766066)));
            }
        } catch (atd.e.ChallengeResultCancelled unused) {
            failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
        }
        int i3 = AuthenticationRequestParameters + 49;
        getSDKTransactionID = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i3 % 2 == 0) {
            return failure;
        }
        throw null;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKAppID {
        private getSDKAppID() {
        }

        public /* synthetic */ getSDKAppID(byte b) {
            this();
        }
    }
}
