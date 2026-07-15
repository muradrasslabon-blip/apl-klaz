package atd.z;

import android.app.Application;
import android.graphics.Color;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeStatusHandler implements completed {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int getDeviceData;
    private static int getSDKAppID;
    private static char[] getSDKTransactionID;
    private final Application getSDKReferenceNumber;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r6, byte r7, short r8) {
        /*
            int r8 = r8 * 4
            int r0 = 1 - r8
            byte[] r1 = atd.z.ChallengeStatusHandler.$$a
            int r6 = r6 + 107
            int r7 = r7 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L16
            r6 = r8
            r3 = r1
            r4 = r2
            r1 = r7
            goto L2d
        L16:
            r3 = r2
        L17:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L24:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r1
            r1 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2d:
            int r6 = r6 + r7
            r7 = r1
            r1 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.z.ChallengeStatusHandler.$$c(int, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKAppID = 0;
        getDeviceData = 1;
        getSDKTransactionID = new char[]{63414, 63486, 63486, 63477};
    }

    public ChallengeStatusHandler(Application application) {
        application.getClass();
        this.getSDKReferenceNumber = application;
    }

    private static void a(int[] iArr, String str, boolean z, Object[] objArr) throws Throwable {
        int i;
        byte b;
        int i2;
        int length;
        char[] cArr;
        int i3;
        byte[] bArr;
        int i4;
        String str2 = str;
        int i5 = $10;
        $11 = (i5 + 11) % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i6 = 0;
        Object bytes = str2;
        if (str2 != null) {
            int i7 = i5 + 31;
            $11 = i7 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i7 % 2 == 0) {
                int i8 = 43 / 0;
                bytes = str2.getBytes("ISO-8859-1");
            } else {
                bytes = str2.getBytes("ISO-8859-1");
            }
        }
        byte[] bArr2 = (byte[]) bytes;
        atd.bb.ChallengeResultError challengeResultError = new atd.bb.ChallengeResultError();
        int i9 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        char[] cArr2 = getSDKTransactionID;
        Class cls = Integer.TYPE;
        if (cArr2 != null) {
            int i13 = $10 + 59;
            i = 2;
            $11 = i13 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i13 % 2 == 0) {
                length = cArr2.length;
                cArr = new char[length];
                i3 = 1;
            } else {
                length = cArr2.length;
                cArr = new char[length];
                i3 = 0;
            }
            b = 1;
            int i14 = i3;
            while (i14 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i14])};
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(754517312);
                    if (sDKTransactionID == null) {
                        bArr = bArr2;
                        i4 = length;
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(View.getDefaultSize(i6, i6) + 2943, (char) ((ExpandableListView.getPackedPositionForChild(i6, i6) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i6, i6) == 0L ? 0 : -1)) + 1), 37 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), -258931888, false, $$c(0, (byte) -1, (short) 0), new Class[]{cls});
                    } else {
                        bArr = bArr2;
                        i4 = length;
                    }
                    cArr[i14] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    i14++;
                    bArr2 = bArr;
                    length = i4;
                    i6 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr;
        } else {
            i = 2;
            b = 1;
        }
        byte[] bArr3 = bArr2;
        char[] cArr3 = new char[i10];
        System.arraycopy(cArr2, i9, cArr3, 0, i10);
        if (bArr3 != null) {
            $10 = ($11 + 27) % UserVerificationMethods.USER_VERIFY_PATTERN;
            char[] cArr4 = new char[i10];
            challengeResultError.AuthenticationRequestParameters = 0;
            char c = 0;
            while (true) {
                int i15 = challengeResultError.AuthenticationRequestParameters;
                if (i15 >= i10) {
                    break;
                }
                byte b2 = b;
                if (bArr3[i15] == b2) {
                    char c2 = cArr3[i15];
                    Object[] objArr3 = new Object[i];
                    objArr3[b2] = Integer.valueOf(c);
                    objArr3[0] = Integer.valueOf(c2);
                    Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(788825057);
                    if (sDKTransactionID2 == null) {
                        sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 3096, (char) ((ViewConfiguration.getScrollFriction() > BitmapDescriptorFactory.HUE_RED ? 1 : (ViewConfiguration.getScrollFriction() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 14366), 18 - View.resolveSizeAndState(0, 0, 0), -210991631, false, $$c(1, (byte) -1, (short) 0), new Class[]{cls, cls});
                    }
                    cArr4[i15] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
                } else {
                    Object[] objArr4 = {Integer.valueOf(cArr3[i15]), Integer.valueOf(c)};
                    Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(-565071239);
                    if (sDKTransactionID3 == null) {
                        sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(2773 - Process.getGidForName(""), (char) (TextUtils.getOffsetAfter("", 0) + 13060), 24 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 37336169, false, $$c(3, (byte) -1, (short) 0), new Class[]{cls, cls});
                    }
                    cArr4[i15] = ((Character) ((Method) sDKTransactionID3).invoke(null, objArr4)).charValue();
                }
                c = cArr4[challengeResultError.AuthenticationRequestParameters];
                Object[] objArr5 = {challengeResultError, challengeResultError};
                Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(2107237619);
                if (sDKTransactionID4 == null) {
                    sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(2279 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (65522 - View.MeasureSpec.getMode(0)), Color.blue(0) + 34, -1577983261, false, ApsMetricsDataMap.APSMETRICS_FIELD_METRICS, new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID4).invoke(null, objArr5);
                i = 2;
                b = 1;
            }
            $11 = ($10 + 75) % UserVerificationMethods.USER_VERIFY_PATTERN;
            cArr3 = cArr4;
        }
        if (i12 > 0) {
            char[] cArr5 = new char[i10];
            i2 = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i10);
            int i16 = i10 - i12;
            System.arraycopy(cArr5, 0, cArr3, i16, i12);
            System.arraycopy(cArr5, i12, cArr3, 0, i16);
        } else {
            i2 = 0;
        }
        if (z) {
            $11 = ($10 + 21) % UserVerificationMethods.USER_VERIFY_PATTERN;
            char[] cArr6 = new char[i10];
            challengeResultError.AuthenticationRequestParameters = i2;
            while (true) {
                int i17 = challengeResultError.AuthenticationRequestParameters;
                if (i17 >= i10) {
                    break;
                }
                cArr6[i17] = cArr3[(i10 - i17) - 1];
                challengeResultError.AuthenticationRequestParameters = i17 + 1;
            }
            cArr3 = cArr6;
        }
        if (i11 > 0) {
            $10 = ($11 + 13) % UserVerificationMethods.USER_VERIFY_PATTERN;
            challengeResultError.AuthenticationRequestParameters = 0;
            while (true) {
                int i18 = challengeResultError.AuthenticationRequestParameters;
                if (i18 >= i10) {
                    break;
                }
                cArr3[i18] = (char) (cArr3[i18] - iArr[2]);
                challengeResultError.AuthenticationRequestParameters = i18 + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    public static void init$0() {
        $$a = new byte[]{76, -58, -49, 5};
        $$b = 254;
    }

    @Override // atd.z.completed
    public final String AuthenticationRequestParameters() throws Throwable {
        WifiManager wifiManager;
        Application application = this.getSDKReferenceNumber;
        Object[] objArr = new Object[1];
        a(new int[]{0, 4, 10, 0}, "\u0001\u0001\u0001\u0000", true, objArr);
        Object systemService = application.getSystemService(((String) objArr[0]).intern());
        if (systemService instanceof WifiManager) {
            wifiManager = (WifiManager) systemService;
        } else {
            getDeviceData = (getSDKAppID + 27) % UserVerificationMethods.USER_VERIFY_PATTERN;
            wifiManager = null;
        }
        if (wifiManager != null) {
            int i = getSDKAppID + 93;
            getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 == 0) {
                wifiManager.getConnectionInfo();
                throw null;
            }
            WifiInfo connectionInfo = wifiManager.getConnectionInfo();
            if (connectionInfo != null) {
                return connectionInfo.getPasspointFqdn();
            }
        }
        return null;
    }
}
