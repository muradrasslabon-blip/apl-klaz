package atd.n;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeResultError extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int[] getDeviceData;
    private static int getSDKAppID;
    private static int getSDKReferenceNumber;
    private static int getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$d(int r7, int r8, byte r9) {
        /*
            int r9 = r9 * 3
            int r9 = 4 - r9
            int r7 = r7 * 2
            int r7 = 1 - r7
            byte[] r0 = atd.n.ChallengeResultError.$$a
            int r8 = r8 + 112
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r5 = r2
            r0 = r9
            goto L29
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r9]
            r6 = r0
            r0 = r9
            r9 = r3
            r3 = r6
        L29:
            int r8 = r8 + r9
            int r9 = r0 + 1
            r0 = r3
            r3 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.n.ChallengeResultError.$$d(int, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKReferenceNumber = 0;
        getSDKAppID = 1;
        AuthenticationRequestParameters = 0;
        getSDKTransactionID = 1;
        getSDKAppID();
        Color.blue(0);
        new getDeviceData((byte) 0);
        getSDKReferenceNumber = (getSDKAppID + 17) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private static void b(int[] iArr, int i, Object[] objArr) throws Throwable {
        float f;
        long j;
        int i2;
        int i3;
        int i4;
        atd.bb.getMessageVersion getmessageversion = new atd.bb.getMessageVersion();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = getDeviceData;
        int i5 = -1667528016;
        Class cls = Integer.TYPE;
        int i6 = 16;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i7 = $11;
            f = BitmapDescriptorFactory.HUE_RED;
            $10 = (i7 + 31) % UserVerificationMethods.USER_VERIFY_PATTERN;
            int i8 = 0;
            while (i8 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i8])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(i5);
                    if (sDKTransactionID == null) {
                        i4 = i5;
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(KeyEvent.keyCodeFromString("") + 2223, (char) (53070 - (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1))), (ViewConfiguration.getTapTimeout() >> 16) + 21, 1089703072, false, $$d(0, 2, (byte) 0), new Class[]{cls});
                    } else {
                        i4 = i5;
                    }
                    iArr3[i8] = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                    i8++;
                    i5 = i4;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            iArr2 = iArr3;
        } else {
            f = BitmapDescriptorFactory.HUE_RED;
        }
        int i9 = i5;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = getDeviceData;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i10 = 0;
            j = 0;
            while (i10 < length3) {
                Object[] objArr3 = {Integer.valueOf(iArr5[i10])};
                Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(i9);
                if (sDKTransactionID2 == null) {
                    i3 = i6;
                    sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(2222 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (53070 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), 21 - (ViewConfiguration.getEdgeSlop() >> 16), 1089703072, false, $$d(0, 2, (byte) 0), new Class[]{cls});
                } else {
                    i3 = i6;
                }
                iArr6[i10] = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                i10++;
                i6 = i3;
            }
            iArr5 = iArr6;
        } else {
            j = 0;
        }
        int i11 = i6;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        getmessageversion.getSDKAppID = 0;
        while (true) {
            int i12 = getmessageversion.getSDKAppID;
            if (i12 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            $11 = ($10 + 71) % UserVerificationMethods.USER_VERIFY_PATTERN;
            int i13 = iArr[i12];
            char c = (char) (i13 >> 16);
            cArr[0] = c;
            char c2 = (char) i13;
            cArr[1] = c2;
            char c3 = (char) (iArr[i12 + 1] >> 16);
            cArr[2] = c3;
            char c4 = (char) iArr[i12 + 1];
            cArr[3] = c4;
            getmessageversion.getDeviceData = (c << 16) + c2;
            getmessageversion.AuthenticationRequestParameters = (c3 << 16) + c4;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr4);
            $11 = ($10 + 15) % UserVerificationMethods.USER_VERIFY_PATTERN;
            int i14 = 0;
            while (true) {
                i2 = getmessageversion.getDeviceData;
                if (i14 >= i11) {
                    break;
                }
                int i15 = i2 ^ iArr4[i14];
                getmessageversion.getDeviceData = i15;
                Object[] objArr4 = {getmessageversion, Integer.valueOf(atd.bb.getMessageVersion.getSDKReferenceNumber(i15)), getmessageversion, getmessageversion};
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(1513246698);
                if (sDKTransactionID3 == null) {
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(Drawable.resolveOpacity(0, 0) + 2386, (char) (AudioTrack.getMinVolume() > f ? 1 : (AudioTrack.getMinVolume() == f ? 0 : -1)), (Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1)) + 18, -2040903174, false, $$d(0, 0, (byte) 0), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                getmessageversion.getDeviceData = getmessageversion.AuthenticationRequestParameters;
                getmessageversion.AuthenticationRequestParameters = iIntValue;
                i14++;
                i11 = 16;
            }
            int i16 = getmessageversion.AuthenticationRequestParameters;
            getmessageversion.getDeviceData = i16;
            getmessageversion.AuthenticationRequestParameters = i2;
            i11 = 16;
            int i17 = i2 ^ iArr4[16];
            getmessageversion.AuthenticationRequestParameters = i17;
            int i18 = i16 ^ iArr4[17];
            getmessageversion.getDeviceData = i18;
            cArr[0] = (char) (i18 >>> 16);
            cArr[1] = (char) i18;
            cArr[2] = (char) (i17 >>> 16);
            cArr[3] = (char) i17;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr4);
            int i19 = getmessageversion.getSDKAppID;
            cArr2[i19 * 2] = cArr[0];
            cArr2[(i19 * 2) + 1] = cArr[1];
            cArr2[(i19 * 2) + 2] = cArr[2];
            cArr2[(i19 * 2) + 3] = cArr[3];
            Object[] objArr5 = {getmessageversion, getmessageversion};
            Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(35442447);
            if (sDKTransactionID4 == null) {
                sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(1861 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 40 - (Process.myPid() >> 22), -562771681, false, $$d(0, 1, (byte) 0), new Class[]{Object.class, Object.class});
            }
            ((Method) sDKTransactionID4).invoke(null, objArr5);
        }
    }

    public static void getSDKAppID() {
        getDeviceData = new int[]{-333160506, 2055786185, 1196929469, 1428322753, 716959040, -1698438956, 56869425, -1856885285, -1928729876, -590843569, 1887594725, 1602716009, -1541579099, 780933459, 862204437, -255815410, 205541301, -528182226};
    }

    private static String getSDKTransactionID() {
        AuthenticationRequestParameters = (getSDKTransactionID + 19) % UserVerificationMethods.USER_VERIFY_PATTERN;
        String serial = Build.getSerial();
        getSDKTransactionID = (AuthenticationRequestParameters + 15) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return serial;
    }

    public static void init$0() {
        $$a = new byte[]{76, -80, -40, -9};
        $$b = 23;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() throws Throwable {
        if (Build.VERSION.SDK_INT < 26) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.UNSUPPORTED_OR_DEPRECATED);
        }
        try {
            String sDKTransactionID = getSDKTransactionID();
            Object[] objArr = new Object[1];
            b(new int[]{-1515695206, 546028733, 1506804148, 45731863}, 7 - View.MeasureSpec.getSize(0), objArr);
            if (n.d(sDKTransactionID, ((String) objArr[0]).intern())) {
                sDKTransactionID = null;
            } else {
                AuthenticationRequestParameters = (getSDKTransactionID + 73) % UserVerificationMethods.USER_VERIFY_PATTERN;
            }
            return sDKTransactionID != null ? DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl(sDKTransactionID)) : new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.MISSING_PERMISSION);
        } catch (SecurityException unused) {
            return new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.MISSING_PERMISSION);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getDeviceData {
        public static int getSDKReferenceNumber;
        public static int getSDKTransactionID;

        private getDeviceData() {
        }

        public static int getSDKAppID() {
            int i = getSDKTransactionID;
            int i2 = i % 7994868;
            getSDKTransactionID = i + 1;
            if (i2 != 0) {
                return getSDKReferenceNumber;
            }
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            getSDKReferenceNumber = iElapsedRealtime;
            return iElapsedRealtime;
        }

        public /* synthetic */ getDeviceData(byte b) {
            this();
        }
    }
}
