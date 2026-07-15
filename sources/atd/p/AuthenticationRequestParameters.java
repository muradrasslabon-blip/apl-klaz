package atd.p;

import android.app.Application;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import atd.bb.onCompletion;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRequestParameters extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int ChallengeResult;
    private static int ChallengeResultCancelled;
    private static int getMessageVersion;
    private static char getSDKAppID;
    private static long getSDKReferenceNumber;
    private static int getSDKTransactionID;
    private final atd.t.getSDKReferenceNumber getDeviceData;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$d(byte r6, short r7, int r8) {
        /*
            int r8 = 119 - r8
            int r7 = r7 * 3
            int r0 = 1 - r7
            int r6 = r6 + 4
            byte[] r1 = atd.p.AuthenticationRequestParameters.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L16
            r8 = r6
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2e
        L16:
            r3 = r2
        L17:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L24:
            r4 = r1[r6]
            int r3 = r3 + 1
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L2e:
            int r6 = r6 + r1
            r1 = r8
            r8 = r6
            r6 = r1
            r1 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.p.AuthenticationRequestParameters.$$d(byte, short, int):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        ChallengeResult = 0;
        getMessageVersion = 1;
        getSDKTransactionID = 0;
        ChallengeResultCancelled = 1;
        getSDKAppID();
        Process.getGidForName("");
        Color.rgb(0, 0, 0);
        new getSDKAppID((byte) 0);
        int i = ChallengeResult + 121;
        getMessageVersion = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private AuthenticationRequestParameters(Application application, atd.t.getSDKReferenceNumber getsdkreferencenumber) {
        application.getClass();
        getsdkreferencenumber.getClass();
        this.getDeviceData = getsdkreferencenumber;
    }

    private static void b(int i, String str, String str2, char c, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        int i2;
        if (str3 != null) {
            charArray = str3.toCharArray();
            $10 = ($11 + 25) % UserVerificationMethods.USER_VERIFY_PATTERN;
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
        if (str != null) {
            $11 = ($10 + 7) % UserVerificationMethods.USER_VERIFY_PATTERN;
            charArray2 = str.toCharArray();
        } else {
            charArray2 = str;
        }
        char[] cArr2 = charArray2;
        onCompletion oncompletion = new onCompletion();
        int length = cArr2.length;
        char[] cArr3 = new char[length];
        int length2 = cArr.length;
        char[] cArr4 = new char[length2];
        System.arraycopy(cArr2, 0, cArr3, 0, length);
        System.arraycopy(cArr, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c);
        int i3 = 2;
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = charArray3.length;
        char[] cArr5 = new char[length3];
        oncompletion.getDeviceData = 0;
        while (oncompletion.getDeviceData < length3) {
            $10 = ($11 + 59) % UserVerificationMethods.USER_VERIFY_PATTERN;
            try {
                Object[] objArr2 = {oncompletion};
                Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(874886523);
                if (sDKTransactionID == null) {
                    sDKTransactionID = atd.e.ChallengeResult.getDeviceData(2069 - TextUtils.indexOf("", ""), (char) (44657 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), 32 - Color.green(0), -397560981, false, $$d((byte) -1, (short) 0, i3), new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {oncompletion};
                Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(1806403515);
                if (sDKTransactionID2 == null) {
                    i2 = i3;
                    sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(ExpandableListView.getPackedPositionGroup(0L) + 3095, (char) (14367 - TextUtils.getOffsetBefore("", 0)), Drawable.resolveOpacity(0, 0) + 18, -1211924053, false, $$d((byte) -1, (short) 0, 1), new Class[]{Object.class});
                } else {
                    i2 = i3;
                }
                int iIntValue2 = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                int i4 = cArr3[oncompletion.getDeviceData % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i2] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[1] = Integer.valueOf(i4);
                objArr4[0] = oncompletion;
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1695612280);
                Class cls = Integer.TYPE;
                if (sDKTransactionID3 == null) {
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(1428 - Drawable.resolveOpacity(0, 0), (char) ((-1) - MotionEvent.axisFromString("")), (TypedValue.complexToFloat(0) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFloat(0) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 30, -1183253656, false, $$d((byte) -1, (short) 0, 0), new Class[]{Object.class, cls, cls});
                }
                ((Method) sDKTransactionID3).invoke(null, objArr4);
                int i5 = cArr3[iIntValue2] * 32718;
                int i6 = i2;
                Object[] objArr5 = new Object[i6];
                objArr5[1] = Integer.valueOf(cArr4[iIntValue]);
                objArr5[0] = Integer.valueOf(i5);
                Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(814479823);
                if (sDKTransactionID4 == null) {
                    sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(2773 - TextUtils.lastIndexOf("", '0'), (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 13060), 25 - View.combineMeasuredStates(0, 0), -320602145, false, $$d((byte) -1, (short) 0, 51), new Class[]{cls, cls});
                }
                cArr4[iIntValue2] = ((Character) ((Method) sDKTransactionID4).invoke(null, objArr5)).charValue();
                cArr3[iIntValue2] = oncompletion.AuthenticationRequestParameters;
                int i7 = oncompletion.getDeviceData;
                cArr5[i7] = (char) (((((long) (r6 ^ charArray3[i7])) ^ (getSDKReferenceNumber ^ 1905653906042338631L)) ^ ((long) ((int) (((long) AuthenticationRequestParameters) ^ 1905653906042338631L)))) ^ ((long) ((char) (((long) getSDKAppID) ^ 1905653906042338631L))));
                oncompletion.getDeviceData = i7 + 1;
                i3 = i6;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr5);
    }

    public static void getSDKAppID() {
        getSDKReferenceNumber = 1905653906042338631L;
        AuthenticationRequestParameters = -2038612665;
        getSDKAppID = (char) 51971;
    }

    public static void init$0() {
        $$a = new byte[]{101, -112, -32, 38};
        $$b = 112;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0071, code lost:
    
        return com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0079, code lost:
    
        return new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure(com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0038, code lost:
    
        if (r12 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x005f, code lost:
    
        if (r12 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0061, code lost:
    
        atd.p.AuthenticationRequestParameters.ChallengeResultCancelled = (atd.p.AuthenticationRequestParameters.getSDKTransactionID + 77) % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() throws java.lang.Throwable {
        /*
            r12 = this;
            int r0 = atd.p.AuthenticationRequestParameters.ChallengeResultCancelled
            int r0 = r0 + 71
            int r1 = r0 % 128
            atd.p.AuthenticationRequestParameters.getSDKTransactionID = r1
            int r0 = r0 % 2
            atd.t.getSDKReferenceNumber r12 = r12.getDeviceData
            r1 = 0
            java.lang.String r2 = ""
            r3 = -1
            r5 = 1
            if (r0 == 0) goto L3b
            long r6 = android.os.SystemClock.currentThreadTimeMillis()
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            int r6 = r5 >>> r0
            int r0 = android.view.KeyEvent.keyCodeFromString(r2)
            char r9 = (char) r0
            java.lang.Object[] r11 = new java.lang.Object[r5]
            java.lang.String r7 = "홥ꆙ\uf6fb\u0006"
            java.lang.String r8 = "ﵪ뛠\udf67囐薶繖\uf20e佝鯠髨邪쯓⌒ዹ䷴较⬭\uea64ᪿ\ue9b8"
            java.lang.String r10 = "\u0000\u0000\u0000\u0000"
            b(r6, r7, r8, r9, r10, r11)
            r0 = r11[r1]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.String r12 = r12.AuthenticationRequestParameters(r0)
            if (r12 == 0) goto L72
            goto L61
        L3b:
            long r6 = android.os.SystemClock.currentThreadTimeMillis()
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            int r6 = 1 - r0
            int r0 = android.view.KeyEvent.keyCodeFromString(r2)
            char r9 = (char) r0
            java.lang.Object[] r11 = new java.lang.Object[r5]
            java.lang.String r7 = "홥ꆙ\uf6fb\u0006"
            java.lang.String r8 = "ﵪ뛠\udf67囐薶繖\uf20e佝鯠髨邪쯓⌒ዹ䷴较⬭\uea64ᪿ\ue9b8"
            java.lang.String r10 = "\u0000\u0000\u0000\u0000"
            b(r6, r7, r8, r9, r10, r11)
            r0 = r11[r1]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.String r12 = r12.AuthenticationRequestParameters(r0)
            if (r12 == 0) goto L72
        L61:
            int r0 = atd.p.AuthenticationRequestParameters.getSDKTransactionID
            int r0 = r0 + 77
            int r0 = r0 % 128
            atd.p.AuthenticationRequestParameters.ChallengeResultCancelled = r0
            java.lang.String r12 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r12)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$StringValue r12 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r12)
            return r12
        L72:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r12 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r12.<init>(r0)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.p.AuthenticationRequestParameters.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKAppID {
        private getSDKAppID() {
        }

        public /* synthetic */ getSDKAppID(byte b) {
            this();
        }
    }

    public /* synthetic */ AuthenticationRequestParameters(Application application) {
        this(application, new atd.t.getSDKAppID(application));
    }
}
