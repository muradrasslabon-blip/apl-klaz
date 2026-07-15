package atd.d;

import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
interface ChallengeResultTimeout<T> {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getDeviceData implements ChallengeResultTimeout {
        private static int getSDKAppID = 0;
        private static int getSDKReferenceNumber = 1;
        public static final getDeviceData getSDKTransactionID = new getDeviceData();

        static {
            int i = getSDKReferenceNumber + 95;
            getSDKAppID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 != 0) {
                throw null;
            }
        }

        private getDeviceData() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKAppID<T> implements ChallengeResultTimeout<T> {
        private static int getDeviceData = 1;
        private static int getSDKTransactionID;
        private final T getSDKReferenceNumber;

        public getSDKAppID(T t) {
            this.getSDKReferenceNumber = t;
        }

        public final T getSDKReferenceNumber() {
            int i = getSDKTransactionID;
            int i2 = (((i | 121) << 1) - (i ^ 121)) % UserVerificationMethods.USER_VERIFY_PATTERN;
            getDeviceData = i2;
            T t = this.getSDKReferenceNumber;
            getSDKTransactionID = ((((i2 ^ FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) | (i2 & FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD)) << 1) - (((~i2) & FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) | (i2 & (-110)))) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return t;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKReferenceNumber implements ChallengeResultTimeout {
        public static final getSDKReferenceNumber AuthenticationRequestParameters = new getSDKReferenceNumber();
        private static int getSDKReferenceNumber = 0;
        private static int getSDKTransactionID = 1;

        static {
            int i = getSDKTransactionID;
            int i2 = i ^ 29;
            int i3 = ((i & 29) | i2) << 1;
            int i4 = -i2;
            getSDKReferenceNumber = ((i3 & i4) + (i3 | i4)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        }

        private getSDKReferenceNumber() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKTransactionID implements ChallengeResultTimeout {
        public static final getSDKTransactionID getDeviceData = new getSDKTransactionID();
        private static int getSDKAppID = 1;
        private static int getSDKReferenceNumber;

        static {
            int i = getSDKReferenceNumber;
            int i2 = (((i | 26) << 1) - (i ^ 26)) - 1;
            getSDKAppID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i2 % 2 == 0) {
                int i3 = 85 / 0;
            }
        }

        private getSDKTransactionID() {
        }
    }
}
