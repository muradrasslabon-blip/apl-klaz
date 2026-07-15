package atd.ab;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import atd.bb.ChallengeResultCompleted;
import atd.e.ChallengeResult;
import com.adyen.threeds2.RuntimeErrorEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKReferenceNumber implements RuntimeErrorEvent {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char ChallengeResult;
    private static int ChallengeResultCancelled;
    private static int getMessageVersion;
    private static char getSDKEphemeralPublicKey;
    private static char getSDKReferenceNumber;
    private static char getSDKTransactionID;
    private final String AuthenticationRequestParameters;
    private final String getDeviceData;
    private final String getSDKAppID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r6, byte r7, int r8) {
        /*
            int r7 = r7 * 4
            int r0 = r7 + 1
            byte[] r1 = atd.ab.getSDKReferenceNumber.$$a
            int r6 = r6 * 3
            int r6 = 69 - r6
            int r8 = r8 * 2
            int r8 = 3 - r8
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r1
            r4 = r2
            r1 = r8
            goto L2e
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L23:
            int r8 = r8 + 1
            r4 = r1[r8]
            int r3 = r3 + 1
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r8 = -r8
            int r6 = r6 + r8
            r8 = r1
            r1 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.ab.getSDKReferenceNumber.$$c(short, byte, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        ChallengeResultCancelled = 0;
        getMessageVersion = 1;
        getSDKTransactionID = (char) 19069;
        getSDKReferenceNumber = (char) 5909;
        getSDKEphemeralPublicKey = (char) 54387;
        ChallengeResult = (char) 60274;
    }

    public getSDKReferenceNumber(String str, String str2, String str3) {
        this.AuthenticationRequestParameters = str;
        this.getDeviceData = str2;
        this.getSDKAppID = str3;
    }

    private static void a(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            $11 = ($10 + 113) % UserVerificationMethods.USER_VERIFY_PATTERN;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        ChallengeResultCompleted challengeResultCompleted = new ChallengeResultCompleted();
        char[] cArr2 = new char[cArr.length];
        challengeResultCompleted.getDeviceData = 0;
        int i2 = 2;
        char[] cArr3 = new char[2];
        while (true) {
            int i3 = challengeResultCompleted.getDeviceData;
            if (i3 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            $10 = ($11 + 65) % UserVerificationMethods.USER_VERIFY_PATTERN;
            cArr3[0] = cArr[i3];
            short s = 1;
            cArr3[1] = cArr[i3 + 1];
            int i4 = 58224;
            int i5 = 0;
            while (i5 < 16) {
                $10 = ($11 + 17) % UserVerificationMethods.USER_VERIFY_PATTERN;
                char c = cArr3[s];
                char c2 = cArr3[0];
                int i6 = (c2 + i4) ^ ((c2 << 4) + ((char) (((long) getSDKEphemeralPublicKey) ^ 5320350835299930193L)));
                int i7 = c2 >>> 5;
                int i8 = i2;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(ChallengeResult);
                    objArr2[i8] = Integer.valueOf(i7);
                    objArr2[s] = Integer.valueOf(i6);
                    objArr2[0] = Integer.valueOf(c);
                    Object sDKTransactionID = ChallengeResult.getSDKTransactionID(906025703);
                    Class cls = Integer.TYPE;
                    if (sDKTransactionID == null) {
                        sDKTransactionID = ChallengeResult.getDeviceData((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 2827, (char) (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), View.resolveSize(0, 0) + 27, -362226441, false, $$c(s, (byte) 0, 0), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    cArr3[s] = cCharValue;
                    char c3 = cArr3[0];
                    short s2 = s;
                    int i9 = i5;
                    int i10 = (cCharValue + i4) ^ ((cCharValue << 4) + ((char) (((long) getSDKTransactionID) ^ 5320350835299930193L)));
                    int i11 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(getSDKReferenceNumber);
                    objArr3[i8] = Integer.valueOf(i11);
                    objArr3[s2] = Integer.valueOf(i10);
                    objArr3[0] = Integer.valueOf(c3);
                    Object sDKTransactionID2 = ChallengeResult.getSDKTransactionID(906025703);
                    if (sDKTransactionID2 == null) {
                        sDKTransactionID2 = ChallengeResult.getDeviceData(2828 - Color.green(0), (char) TextUtils.getTrimmedLength(""), View.MeasureSpec.makeMeasureSpec(0, 0) + 27, -362226441, false, $$c(s2, (byte) 0, 0), new Class[]{cls, cls, cls, cls});
                    }
                    cArr3[0] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
                    i4 -= 40503;
                    i5 = i9 + 1;
                    s = 1;
                    i2 = i8;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            int i12 = i2;
            int i13 = challengeResultCompleted.getDeviceData;
            cArr2[i13] = cArr3[0];
            cArr2[i13 + 1] = cArr3[1];
            i2 = i12;
            Object[] objArr4 = new Object[i2];
            objArr4[1] = challengeResultCompleted;
            objArr4[0] = challengeResultCompleted;
            Object sDKTransactionID3 = ChallengeResult.getSDKTransactionID(-1859796622);
            if (sDKTransactionID3 == null) {
                sDKTransactionID3 = ChallengeResult.getDeviceData(3157 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (TextUtils.lastIndexOf("", '0') + 25798), (ViewConfiguration.getLongPressTimeout() >> 16) + 27, 1296942946, false, $$c((short) 0, (byte) 0, 0), new Class[]{Object.class, Object.class});
            }
            ((Method) sDKTransactionID3).invoke(null, objArr4);
        }
    }

    public static void init$0() {
        $$a = new byte[]{57, -81, -39, 15};
        $$b = 150;
    }

    @Override // com.adyen.threeds2.RuntimeErrorEvent
    public final String getAdditionalDetails() {
        int i = ChallengeResultCancelled;
        String str = this.getSDKAppID;
        int i2 = i + 53;
        getMessageVersion = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 != 0) {
            return str;
        }
        throw null;
    }

    @Override // com.adyen.threeds2.RuntimeErrorEvent
    public final String getErrorCode() {
        int i = (ChallengeResultCancelled + 37) % UserVerificationMethods.USER_VERIFY_PATTERN;
        getMessageVersion = i;
        String str = this.AuthenticationRequestParameters;
        ChallengeResultCancelled = (i + 89) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return str;
    }

    @Override // com.adyen.threeds2.RuntimeErrorEvent
    public final String getErrorMessage() {
        int i = ChallengeResultCancelled + 75;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        String str = this.getDeviceData;
        if (i2 != 0) {
            return str;
        }
        throw null;
    }

    public final String toString() throws Throwable {
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        a("皣嶚\ueeed\u0fe6ꌒᰁ㹕ᣂඹ\uf66b괞繂", ((byte) KeyEvent.getModifierMetaStateMask()) + 13, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(getErrorCode());
        Object[] objArr2 = new Object[1];
        a("皣嶚\ueeed\u0fe6ꌒᰁ삩\ue7de罺̨ң͋砊\ud7ffꎾ氧", (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 14, objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(getErrorMessage());
        String string = sb.toString();
        int i = getMessageVersion + 113;
        ChallengeResultCancelled = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            return string;
        }
        throw null;
    }
}
