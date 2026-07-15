package atd.n;

import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getAdditionalDetails extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int getDeviceData;
    private static int getSDKAppID;
    private static int[] getSDKReferenceNumber;
    private static int getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$d(short r7, int r8, short r9) {
        /*
            byte[] r0 = atd.n.getAdditionalDetails.$$a
            int r7 = 114 - r7
            int r8 = r8 * 2
            int r8 = 1 - r8
            int r9 = r9 * 3
            int r9 = 4 - r9
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r8
            r7 = r9
            r4 = r2
            goto L28
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r9]
            r6 = r9
            r9 = r7
            r7 = r6
        L28:
            int r3 = -r3
            int r9 = r9 + r3
            int r7 = r7 + 1
            r3 = r9
            r9 = r7
            r7 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.n.getAdditionalDetails.$$d(short, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getDeviceData = 0;
        getSDKTransactionID = 1;
        getSDKAppID = 0;
        AuthenticationRequestParameters = 1;
        getSDKAppID();
        View.resolveSizeAndState(0, 0, 0);
        new AuthenticationRequestParameters((byte) 0);
        getDeviceData = (getSDKTransactionID + 51) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private static void b(int[] iArr, int i, Object[] objArr) throws Throwable {
        int i2;
        int i3;
        short s;
        int i4;
        atd.bb.getMessageVersion getmessageversion = new atd.bb.getMessageVersion();
        char[] cArr = new char[4];
        short s2 = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = getSDKReferenceNumber;
        int i5 = -1667528016;
        Class cls = Integer.TYPE;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i6 = 0;
            while (i6 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i6])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(i5);
                    if (sDKTransactionID == null) {
                        i4 = i5;
                        s = s2;
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(TextUtils.indexOf((CharSequence) "", '0') + 2224, (char) (53070 - View.resolveSizeAndState(0, 0, 0)), TextUtils.indexOf((CharSequence) "", '0') + 22, 1089703072, false, $$d((short) 0, 0, (short) 0), new Class[]{cls});
                    } else {
                        s = s2;
                        i4 = i5;
                    }
                    iArr3[i6] = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                    i6++;
                    i5 = i4;
                    s2 = s;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            iArr2 = iArr3;
        }
        short s3 = s2;
        int i7 = i5;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = getSDKReferenceNumber;
        if (iArr5 != null) {
            $10 = ($11 + 105) % UserVerificationMethods.USER_VERIFY_PATTERN;
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            for (int i8 = 0; i8 < length3; i8++) {
                Object[] objArr3 = {Integer.valueOf(iArr5[i8])};
                Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(i7);
                if (sDKTransactionID2 == null) {
                    sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(2224 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) (53069 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), ImageFormat.getBitsPerPixel(0) + 22, 1089703072, false, $$d((short) 0, 0, (short) 0), new Class[]{cls});
                }
                iArr6[i8] = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
            }
            iArr5 = iArr6;
        }
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        getmessageversion.getSDKAppID = 0;
        while (true) {
            int i9 = getmessageversion.getSDKAppID;
            if (i9 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            $11 = ($10 + 73) % UserVerificationMethods.USER_VERIFY_PATTERN;
            int i10 = iArr[i9];
            char c = (char) (i10 >> 16);
            cArr[0] = c;
            char c2 = (char) i10;
            cArr[1] = c2;
            int i11 = 16;
            char c3 = (char) (iArr[i9 + 1] >> 16);
            cArr[s3] = c3;
            char c4 = (char) iArr[i9 + 1];
            cArr[3] = c4;
            getmessageversion.getDeviceData = (c << 16) + c2;
            getmessageversion.AuthenticationRequestParameters = (c3 << 16) + c4;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr4);
            int i12 = 0;
            while (true) {
                i2 = getmessageversion.getDeviceData;
                if (i12 >= i11) {
                    break;
                }
                int i13 = i2 ^ iArr4[i12];
                getmessageversion.getDeviceData = i13;
                int sDKReferenceNumber = atd.bb.getMessageVersion.getSDKReferenceNumber(i13);
                Object[] objArr4 = new Object[4];
                objArr4[3] = getmessageversion;
                objArr4[s3] = getmessageversion;
                objArr4[1] = Integer.valueOf(sDKReferenceNumber);
                objArr4[0] = getmessageversion;
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1513246698);
                if (sDKTransactionID3 == null) {
                    i3 = i11;
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(Gravity.getAbsoluteGravity(0, 0) + 2386, (char) TextUtils.getOffsetBefore("", 0), 19 - View.MeasureSpec.getMode(0), -2040903174, false, $$d(s3, 0, (short) 0), new Class[]{Object.class, cls, Object.class, Object.class});
                } else {
                    i3 = i11;
                }
                int iIntValue = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                getmessageversion.getDeviceData = getmessageversion.AuthenticationRequestParameters;
                getmessageversion.AuthenticationRequestParameters = iIntValue;
                i12++;
                i11 = i3;
                s3 = 2;
            }
            int i14 = getmessageversion.AuthenticationRequestParameters;
            getmessageversion.getDeviceData = i14;
            getmessageversion.AuthenticationRequestParameters = i2;
            int i15 = i2 ^ iArr4[i11];
            getmessageversion.AuthenticationRequestParameters = i15;
            int i16 = i14 ^ iArr4[17];
            getmessageversion.getDeviceData = i16;
            cArr[0] = (char) (i16 >>> 16);
            cArr[1] = (char) i16;
            cArr[2] = (char) (i15 >>> 16);
            cArr[3] = (char) i15;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr4);
            int i17 = getmessageversion.getSDKAppID;
            cArr2[i17 * 2] = cArr[0];
            cArr2[(i17 * 2) + 1] = cArr[1];
            cArr2[(i17 * 2) + 2] = cArr[2];
            cArr2[(i17 * 2) + 3] = cArr[3];
            Object[] objArr5 = {getmessageversion, getmessageversion};
            Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(35442447);
            if (sDKTransactionID4 == null) {
                sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(((Process.getThreadPriority(0) + 20) >> 6) + 1861, (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), (ViewConfiguration.getLongPressTimeout() >> 16) + 40, -562771681, false, $$d((short) 1, 0, (short) 0), new Class[]{Object.class, Object.class});
            }
            ((Method) sDKTransactionID4).invoke(null, objArr5);
            s3 = 2;
        }
    }

    public static void getSDKAppID() {
        getSDKReferenceNumber = new int[]{-1848522606, 110520666, 526282119, -998762175, -1184953075, 1137066672, 763650363, -1679376778, -448087320, -2109578849, 1275517864, -618403402, -1427906319, 905739184, 529167191, -924927861, -1202666371, -396427672};
    }

    public static void init$0() {
        $$a = new byte[]{121, -69, 41, 13};
        $$b = 24;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult getSDKReferenceNumber() throws java.lang.Throwable {
        /*
            r4 = this;
            int r4 = atd.n.getAdditionalDetails.getSDKAppID
            int r4 = r4 + 103
            int r4 = r4 % 128
            atd.n.getAdditionalDetails.AuthenticationRequestParameters = r4
            int r4 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            if (r4 >= r0) goto L16
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r4 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED
            r4.<init>(r0)
            return r4
        L16:
            java.lang.String r4 = android.os.Build.SKU
            r0 = 867495657(0x33b4eee9, float:8.425361E-8)
            r1 = -1688766328(0xffffffff9b577888, float:-1.7823329E-22)
            r2 = 1939249280(0x73969880, float:2.3862842E31)
            r3 = -1155729284(0xffffffffbb1cf87c, float:-0.002395182)
            int[] r0 = new int[]{r2, r3, r0, r1}
            float r1 = android.view.ViewConfiguration.getScrollFriction()
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            int r1 = 8 - r1
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            b(r0, r1, r2)
            r0 = 0
            r0 = r2[r0]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            boolean r0 = kotlin.jvm.internal.n.d(r4, r0)
            if (r0 != 0) goto L5a
            int r0 = atd.n.getAdditionalDetails.AuthenticationRequestParameters
            int r1 = r0 + 95
            int r2 = r1 % 128
            atd.n.getAdditionalDetails.getSDKAppID = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L53
            goto L5a
        L53:
            int r0 = r0 + 113
            int r0 = r0 % 128
            atd.n.getAdditionalDetails.getSDKAppID = r0
            goto L5b
        L5a:
            r4 = 0
        L5b:
            if (r4 == 0) goto L66
            java.lang.String r4 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m51constructorimpl(r4)
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$StringValue r4 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringValue.m50boximpl(r4)
            return r4
        L66:
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure r4 = new com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure
            com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Failure$Reason r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.NULL_OR_BLANK
            r4.<init>(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.n.getAdditionalDetails.getSDKReferenceNumber():com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult");
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AuthenticationRequestParameters {
        private AuthenticationRequestParameters() {
        }

        public /* synthetic */ AuthenticationRequestParameters(byte b) {
            this();
        }
    }
}
