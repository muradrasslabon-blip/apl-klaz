package atd.k;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface ChallengeResultCompleted {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getDeviceData implements ChallengeResultCompleted {
        private static int AuthenticationRequestParameters = 1;
        private static int getDeviceData;
        private final double getSDKReferenceNumber;

        public getDeviceData(double d) {
            this.getSDKReferenceNumber = d;
        }

        public final double getSDKReferenceNumber() {
            int i = AuthenticationRequestParameters;
            int i2 = i & 125;
            int i3 = (~i2) & (i | 125);
            int i4 = i2 << 1;
            int i5 = (i3 & i4) + (i4 | i3);
            getDeviceData = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
            int i6 = i5 % 2;
            double d = this.getSDKReferenceNumber;
            if (i6 != 0) {
                int i7 = 33 / 0;
            }
            getDeviceData = (i + 89) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKReferenceNumber {
        private static int getDeviceData = 0;
        private static int getSDKTransactionID = 1;

        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        public static final class getDeviceData implements ChallengeResultCompleted {
            public static final getDeviceData AuthenticationRequestParameters = new getDeviceData();
            private static int getDeviceData = 0;
            private static int getSDKReferenceNumber = 1;

            static {
                int i = getSDKReferenceNumber;
                int i2 = i ^ 33;
                int i3 = ((i & 33) | i2) << 1;
                int i4 = -i2;
                int i5 = ((i3 | i4) << 1) - (i3 ^ i4);
                getDeviceData = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }

            private getDeviceData() {
            }
        }

        /* JADX INFO: renamed from: atd.k.ChallengeResultCompleted$getSDKReferenceNumber$getSDKReferenceNumber, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        public static final class C0008getSDKReferenceNumber implements ChallengeResultCompleted {
            private static int AuthenticationRequestParameters = 1;
            private static int getDeviceData;
            public static final C0008getSDKReferenceNumber getSDKAppID = new C0008getSDKReferenceNumber();

            static {
                int i = getDeviceData;
                int i2 = i & 45;
                int i3 = ((i ^ 45) | i2) << 1;
                int i4 = -((i | 45) & (~i2));
                AuthenticationRequestParameters = ((i3 & i4) + (i4 | i3)) % UserVerificationMethods.USER_VERIFY_PATTERN;
            }

            private C0008getSDKReferenceNumber() {
            }
        }

        static {
            new getSDKReferenceNumber();
            int i = getSDKTransactionID + 9;
            getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 != 0) {
                throw null;
            }
        }

        private getSDKReferenceNumber() {
        }
    }
}
