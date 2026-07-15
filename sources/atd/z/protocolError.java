package atd.z;

import android.app.Application;
import android.graphics.Color;
import android.graphics.PointF;
import android.net.wifi.WifiManager;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class protocolError implements getTransactionID {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char AuthenticationRequestParameters;
    private static int ChallengeResultCancelled;
    private static char getDeviceData;
    private static char getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static char getSDKReferenceNumber;
    private final Application getSDKTransactionID;

    private static String $$c(int i, int i2, int i3) {
        byte[] bArr = $$a;
        int i4 = i2 * 2;
        int i5 = (i3 * 3) + 66;
        int i6 = 4 - (i * 4);
        byte[] bArr2 = new byte[1 - i4];
        int i7 = 0 - i4;
        int i8 = -1;
        if (bArr == null) {
            i5 = (-i5) + i7;
            i6++;
            bArr = bArr;
            i8 = -1;
        }
        while (true) {
            int i9 = i8 + 1;
            bArr2[i9] = (byte) i5;
            if (i9 == i7) {
                return new String(bArr2, 0);
            }
            i5 = (-bArr[i6]) + i5;
            i6++;
            bArr = bArr;
            i8 = i9;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKEphemeralPublicKey = 0;
        ChallengeResultCancelled = 1;
        getSDKAppID = (char) 4970;
        getDeviceData = (char) 23669;
        getSDKReferenceNumber = (char) 30293;
        AuthenticationRequestParameters = (char) 48149;
    }

    public protocolError(Application application) {
        application.getClass();
        this.getSDKTransactionID = application;
    }

    private static void a(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            $10 = ($11 + 39) % UserVerificationMethods.USER_VERIFY_PATTERN;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        atd.bb.ChallengeResultCompleted challengeResultCompleted = new atd.bb.ChallengeResultCompleted();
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
            cArr3[0] = cArr[i3];
            int i4 = 1;
            cArr3[1] = cArr[i3 + 1];
            $11 = ($10 + 39) % UserVerificationMethods.USER_VERIFY_PATTERN;
            int i5 = 58224;
            int i6 = 0;
            while (i6 < 16) {
                $11 = ($10 + 33) % UserVerificationMethods.USER_VERIFY_PATTERN;
                char c = cArr3[i4];
                char c2 = cArr3[0];
                int i7 = (c2 + i5) ^ ((c2 << 4) + ((char) (((long) getSDKReferenceNumber) ^ 5320350835299930193L)));
                int i8 = c2 >>> 5;
                int i9 = i4;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(AuthenticationRequestParameters);
                    objArr2[i2] = Integer.valueOf(i8);
                    objArr2[i9] = Integer.valueOf(i7);
                    objArr2[0] = Integer.valueOf(c);
                    Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(906025703);
                    Class cls = Integer.TYPE;
                    if (sDKTransactionID == null) {
                        sDKTransactionID = atd.e.ChallengeResult.getDeviceData(ExpandableListView.getPackedPositionGroup(0L) + 2828, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), Color.argb(0, 0, 0, 0) + 27, -362226441, false, $$c(0, 0, 0), new Class[]{cls, cls, cls, cls});
                    }
                    char cCharValue = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                    cArr3[i9] = cCharValue;
                    char c3 = cArr3[0];
                    int i10 = i2;
                    char[] cArr4 = cArr3;
                    int i11 = (cCharValue + i5) ^ ((cCharValue << 4) + ((char) (((long) getSDKAppID) ^ 5320350835299930193L)));
                    int i12 = cCharValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(getDeviceData);
                    objArr3[i10] = Integer.valueOf(i12);
                    objArr3[i9] = Integer.valueOf(i11);
                    objArr3[0] = Integer.valueOf(c3);
                    Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(906025703);
                    if (sDKTransactionID2 == null) {
                        sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(KeyEvent.normalizeMetaState(0) + 2828, (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), 28 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), -362226441, false, $$c(0, 0, 0), new Class[]{cls, cls, cls, cls});
                    }
                    cArr4[0] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
                    i5 -= 40503;
                    i6++;
                    i4 = i9;
                    i2 = i10;
                    cArr3 = cArr4;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            int i13 = i2;
            char[] cArr5 = cArr3;
            int i14 = i4;
            int i15 = challengeResultCompleted.getDeviceData;
            cArr2[i15] = cArr5[0];
            cArr2[i15 + 1] = cArr5[i14];
            i2 = i13;
            Object[] objArr4 = new Object[i2];
            objArr4[i14] = challengeResultCompleted;
            objArr4[0] = challengeResultCompleted;
            Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(-1859796622);
            if (sDKTransactionID3 == null) {
                sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(3155 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) (25798 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), 27 - View.resolveSizeAndState(0, 0, 0), 1296942946, false, $$c(0, 0, i14), new Class[]{Object.class, Object.class});
            }
            ((Method) sDKTransactionID3).invoke(null, objArr4);
            cArr3 = cArr5;
        }
    }

    public static void init$0() {
        $$a = new byte[]{53, -94, 71, -95};
        $$b = 51;
    }

    @Override // atd.z.getTransactionID
    public final Boolean getDeviceData() throws Throwable {
        getSDKEphemeralPublicKey = (ChallengeResultCancelled + 115) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Application application = this.getSDKTransactionID;
        Object[] objArr = new Object[1];
        a("㣭\uf484硞讫", (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 4, objArr);
        Object systemService = application.getSystemService(((String) objArr[0]).intern());
        WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
        if (wifiManager == null) {
            return null;
        }
        ChallengeResultCancelled = (getSDKEphemeralPublicKey + 29) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Boolean boolValueOf = Boolean.valueOf(wifiManager.is6GHzBandSupported());
        ChallengeResultCancelled = (getSDKEphemeralPublicKey + 5) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return boolValueOf;
    }
}
