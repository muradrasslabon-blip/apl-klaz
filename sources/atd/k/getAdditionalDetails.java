package atd.k;

import android.app.Application;
import android.location.Location;
import android.location.LocationManager;
import atd.k.ChallengeResultCompleted;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getAdditionalDetails {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static int getSDKTransactionID;
    private final com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters AuthenticationRequestParameters;
    private final Application getDeviceData;
    private final Location getSDKReferenceNumber;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r5, short r6, short r7) {
        /*
            int r7 = r7 * 2
            int r7 = 1 - r7
            byte[] r0 = atd.k.getAdditionalDetails.$$a
            int r6 = r6 * 2
            int r6 = 99 - r6
            int r5 = r5 * 2
            int r5 = r5 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r6
            r6 = r7
            r3 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L25:
            r4 = r0[r5]
        L27:
            int r5 = r5 + 1
            int r6 = r6 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.k.getAdditionalDetails.$$c(short, short, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKTransactionID = 0;
        getSDKEphemeralPublicKey = 1;
        getSDKAppID = 7841625732549123005L;
    }

    private getAdditionalDetails(Application application, com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters authenticationRequestParameters) {
        application.getClass();
        authenticationRequestParameters.getClass();
        this.getDeviceData = application;
        this.AuthenticationRequestParameters = authenticationRequestParameters;
        this.getSDKReferenceNumber = getSDKReferenceNumber();
    }

    private static Location AuthenticationRequestParameters(LocationManager locationManager, String str) {
        int i = getSDKEphemeralPublicKey + 31;
        getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            return locationManager.getLastKnownLocation(str);
        }
        locationManager.getLastKnownLocation(str);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(java.lang.String r25, int r26, java.lang.Object[] r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.k.getAdditionalDetails.a(java.lang.String, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final android.location.Location getSDKReferenceNumber() throws java.lang.Throwable {
        /*
            r5 = this;
            android.app.Application r5 = r5.getDeviceData
            java.lang.String r0 = ""
            int r0 = android.text.TextUtils.getTrimmedLength(r0)
            int r0 = r0 + 18329
            r1 = 1
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = "ȹ䖣贄퓿᱅柁꾬\uf714"
            a(r3, r0, r2)
            r0 = 0
            r0 = r2[r0]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.Object r5 = r5.getSystemService(r0)
            boolean r0 = r5 instanceof android.location.LocationManager
            r2 = 0
            if (r0 == 0) goto L36
            int r0 = atd.k.getAdditionalDetails.getSDKEphemeralPublicKey
            int r0 = r0 + 109
            int r3 = r0 % 128
            atd.k.getAdditionalDetails.getSDKTransactionID = r3
            int r0 = r0 % 2
            if (r0 != 0) goto L33
            android.location.LocationManager r5 = (android.location.LocationManager) r5
            goto L37
        L33:
            android.location.LocationManager r5 = (android.location.LocationManager) r5
            throw r2
        L36:
            r5 = r2
        L37:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r5 == 0) goto L74
            int r3 = atd.k.getAdditionalDetails.getSDKEphemeralPublicKey
            int r3 = r3 + 3
            int r4 = r3 % 128
            atd.k.getAdditionalDetails.getSDKTransactionID = r4
            int r3 = r3 % 2
            if (r3 == 0) goto L51
            java.util.List r1 = r5.getProviders(r1)
            if (r1 == 0) goto L74
            goto L57
        L51:
            java.util.List r1 = r5.getProviders(r1)
            if (r1 == 0) goto L74
        L57:
            java.util.Iterator r1 = r1.iterator()
        L5b:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L7c
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            r3.getClass()
            android.location.Location r3 = AuthenticationRequestParameters(r5, r3)
            if (r3 == 0) goto L5b
            r0.add(r3)
            goto L5b
        L74:
            int r5 = atd.k.getAdditionalDetails.getSDKEphemeralPublicKey
            int r5 = r5 + 103
            int r5 = r5 % 128
            atd.k.getAdditionalDetails.getSDKTransactionID = r5
        L7c:
            boolean r5 = r0.isEmpty()
            if (r5 == 0) goto L83
            return r2
        L83:
            android.location.Location r5 = getSDKTransactionID(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.k.getAdditionalDetails.getSDKReferenceNumber():android.location.Location");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0071, code lost:
    
        if (r6.getSDKAppID(((java.lang.String) r3[0]).intern()) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0074, code lost:
    
        r6 = atd.k.getAdditionalDetails.getSDKTransactionID + com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_NULL_CONTEXT;
        atd.k.getAdditionalDetails.getSDKEphemeralPublicKey = r6 % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x007e, code lost:
    
        if ((r6 % 2) == 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0080, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0082, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0056, code lost:
    
        if (r6.getSDKAppID(((java.lang.String) r3[0]).intern()) != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean getSDKTransactionID() throws java.lang.Throwable {
        /*
            r6 = this;
            int r0 = atd.k.getAdditionalDetails.getSDKTransactionID
            int r0 = r0 + 11
            int r0 = r0 % 128
            atd.k.getAdditionalDetails.getSDKEphemeralPublicKey = r0
            com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters r0 = r6.AuthenticationRequestParameters
            java.lang.String r1 = ""
            r2 = 0
            int r1 = android.text.TextUtils.getOffsetAfter(r1, r2)
            r3 = 62533(0xf445, float:8.7627E-41)
            int r3 = r3 - r1
            r1 = 1
            java.lang.Object[] r4 = new java.lang.Object[r1]
            java.lang.String r5 = "ȴ\uf67e\ueabb\udee8팮읥뮯꾘ꀍ鑝袕糏焀斧姠刷䙪㪮⺡⌋ᝲி\ufffe\uf035\ue47e\ud8b7촔셝떘꧖ꈐ陋說综猰杹宠俸䀢㒙⣓"
            a(r5, r3, r4)
            r3 = r4[r2]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r3 = r3.intern()
            boolean r0 = r0.getSDKAppID(r3)
            if (r0 != 0) goto L83
            int r0 = atd.k.getAdditionalDetails.getSDKTransactionID
            int r0 = r0 + r1
            int r3 = r0 % 128
            atd.k.getAdditionalDetails.getSDKEphemeralPublicKey = r3
            int r0 = r0 % 2
            com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters r6 = r6.AuthenticationRequestParameters
            r3 = 62971(0xf5fb, float:8.8241E-41)
            java.lang.String r4 = "ȴ\uf7c0\ue9c7\ue3d6헖쿛쇓뮦귽\ua7e3駩鏱藸羙熜殉嶊垐䧝䎵㖊⾁ↂᮋඎމ省\uf365\ue56f\udf7f텠쭼뵺띍ꥂꍐ镐轝腙"
            if (r0 != 0) goto L59
            int r0 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r0 = r0 / 91
            int r0 = r3 >> r0
            java.lang.Object[] r3 = new java.lang.Object[r1]
            a(r4, r0, r3)
            r0 = r3[r2]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            boolean r6 = r6.getSDKAppID(r0)
            if (r6 == 0) goto L74
            goto L83
        L59:
            int r0 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r0 = r0 >> 16
            int r0 = r0 + r3
            java.lang.Object[] r3 = new java.lang.Object[r1]
            a(r4, r0, r3)
            r0 = r3[r2]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            boolean r6 = r6.getSDKAppID(r0)
            if (r6 == 0) goto L74
            goto L83
        L74:
            int r6 = atd.k.getAdditionalDetails.getSDKTransactionID
            int r6 = r6 + 107
            int r0 = r6 % 128
            atd.k.getAdditionalDetails.getSDKEphemeralPublicKey = r0
            int r6 = r6 % 2
            if (r6 == 0) goto L81
            return r2
        L81:
            r6 = 0
            throw r6
        L83:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.k.getAdditionalDetails.getSDKTransactionID():boolean");
    }

    public static void init$0() {
        $$a = new byte[]{78, 97, 15, -120};
        $$b = 167;
    }

    public /* synthetic */ getAdditionalDetails(Application application) {
        this(application, new com.adyen.threeds2.internal.deviceinfo.parameter.getSDKTransactionID(application));
    }

    public final ChallengeResultCompleted getSDKTransactionID(Function1 function1) {
        ChallengeResultCompleted.getSDKReferenceNumber.C0008getSDKReferenceNumber c0008getSDKReferenceNumber;
        function1.getClass();
        if (getSDKTransactionID()) {
            Location location = this.getSDKReferenceNumber;
            return location != null ? new ChallengeResultCompleted.getDeviceData(((Number) function1.invoke(location)).doubleValue()) : ChallengeResultCompleted.getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters;
        }
        int i = getSDKTransactionID + 49;
        getSDKEphemeralPublicKey = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            c0008getSDKReferenceNumber = ChallengeResultCompleted.getSDKReferenceNumber.C0008getSDKReferenceNumber.getSDKAppID;
            int i2 = 28 / 0;
        } else {
            c0008getSDKReferenceNumber = ChallengeResultCompleted.getSDKReferenceNumber.C0008getSDKReferenceNumber.getSDKAppID;
        }
        getSDKEphemeralPublicKey = (getSDKTransactionID + 77) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return c0008getSDKReferenceNumber;
    }

    private static Location getSDKTransactionID(List<? extends Location> list) {
        getSDKTransactionID = (getSDKEphemeralPublicKey + 71) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (!it.hasNext()) {
                getSDKEphemeralPublicKey = (getSDKTransactionID + 41) % UserVerificationMethods.USER_VERIFY_PATTERN;
            } else {
                long elapsedRealtimeNanos = ((Location) next).getElapsedRealtimeNanos();
                do {
                    Object next2 = it.next();
                    long elapsedRealtimeNanos2 = ((Location) next2).getElapsedRealtimeNanos();
                    if (elapsedRealtimeNanos > elapsedRealtimeNanos2) {
                        getSDKTransactionID = (getSDKEphemeralPublicKey + 43) % UserVerificationMethods.USER_VERIFY_PATTERN;
                        next = next2;
                        elapsedRealtimeNanos = elapsedRealtimeNanos2;
                    }
                } while (it.hasNext());
                int i = getSDKTransactionID + 25;
                getSDKEphemeralPublicKey = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i % 2 == 0) {
                    int i2 = 89 / 0;
                }
            }
            return (Location) next;
        }
        q0.a();
        return null;
    }
}
