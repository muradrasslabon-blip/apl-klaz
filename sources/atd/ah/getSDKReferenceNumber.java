package atd.ah;

import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
final class getSDKReferenceNumber extends getDeviceData {
    private static final byte[] $$c = null;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static long AuthenticationRequestParameters;
    private static int getDeviceData;
    private static int getMessageVersion;
    private static char[] getSDKAppID;
    private static int getSDKReferenceNumber;
    private static int getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(short r6, byte r7, short r8) {
        /*
            byte[] r0 = atd.ah.getSDKReferenceNumber.$$c
            int r6 = r6 * 2
            int r6 = 1 - r6
            int r7 = 106 - r7
            int r8 = r8 * 4
            int r8 = 3 - r8
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r0
            r4 = r2
            r0 = r8
            goto L2d
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r8 = r8 + 1
            int r3 = r3 + 1
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r4 = r0[r8]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L2d:
            int r7 = -r7
            int r7 = r7 + r8
            r8 = r0
            r0 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.ah.getSDKReferenceNumber.$$g(short, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKReferenceNumber = 0;
        getMessageVersion = 1;
        getDeviceData = 0;
        getSDKTransactionID = 1;
        ChallengeResultCancelled();
        ViewConfiguration.getKeyRepeatTimeout();
        ViewConfiguration.getKeyRepeatTimeout();
        ViewConfiguration.getTouchSlop();
        ViewConfiguration.getMinimumFlingVelocity();
        PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
        TextUtils.lastIndexOf("", '0');
        TextUtils.lastIndexOf("", '0', 0, 0);
        ExpandableListView.getPackedPositionGroup(0L);
        ViewConfiguration.getFadingEdgeLength();
        ViewConfiguration.getMinimumFlingVelocity();
        ViewConfiguration.getScrollDefaultDelay();
        ImageFormat.getBitsPerPixel(0);
        getMessageVersion = (getSDKReferenceNumber + 57) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public static void ChallengeResultCancelled() {
        getSDKAppID = new char[]{32817, 28515, 24070, 19758, 15547, 11160, 6911, 2483, 63784, 59409, 55062, 50739, 46558, 62543, 7017, 10777, 50782, 10616, 6152, 2902, 31444, 28151, 23696, 20446, 48991, 44646, 37128, 32826, 62386, 58101, 54658, 50341, 13435, 10004, 5685, 31198, 62534, 6977, 10795, 14603, 18645, 24556, 28291, 32210, 36139, 39946};
        AuthenticationRequestParameters = 4505406450332801836L;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x026f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r30, char r31, int r32, java.lang.Object[] r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 632
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.ah.getSDKReferenceNumber.a(int, char, int, java.lang.Object[]):void");
    }

    public static void init$0() {
        $$c = new byte[]{116, -8, -122, 111};
        $$f = 8;
    }

    @Override // atd.ad.AuthenticationRequestParameters
    public final String AuthenticationRequestParameters() throws Throwable {
        getDeviceData = (getSDKTransactionID + 53) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Object[] objArr = new Object[1];
        a(ViewConfiguration.getMaximumDrawingCacheSize() >> 24, (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 29822), 12 - TextUtils.lastIndexOf("", '0', 0), objArr);
        String strIntern = ((String) objArr[0]).intern();
        getDeviceData = (getSDKTransactionID + 45) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return strIntern;
    }

    @Override // atd.ah.getDeviceData
    public final int BuildConfig() {
        int i = (getSDKTransactionID + 115) % UserVerificationMethods.USER_VERIFY_PATTERN;
        getDeviceData = i;
        int i2 = i + 61;
        getSDKTransactionID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            int i3 = 77 / 0;
        }
        return 16;
    }

    @Override // atd.ah.getDeviceData
    public final String getDeviceData() throws Throwable {
        Object obj;
        int i = getSDKTransactionID + FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            Object[] objArr = new Object[1];
            a(98 % TextUtils.indexOf("", "", 1, 1), (char) (17829 >>> (ViewConfiguration.getScrollDefaultDelay() - 114)), Drawable.resolveOpacity(1, 1) + 55, objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            a(16 - TextUtils.indexOf("", "", 0, 0), (char) (12817 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), 20 - Drawable.resolveOpacity(0, 0), objArr2);
            obj = objArr2[0];
        }
        return ((String) obj).intern();
    }

    @Override // atd.ah.getDeviceData
    public final String getSDKAppID() throws Throwable {
        getSDKTransactionID = (getDeviceData + 83) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Object[] objArr = new Object[1];
        a(View.resolveSizeAndState(0, 0, 0) + 13, (char) View.MeasureSpec.getSize(0), 3 - ExpandableListView.getPackedPositionGroup(0L), objArr);
        String strIntern = ((String) objArr[0]).intern();
        getSDKTransactionID = (getDeviceData + 89) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return strIntern;
    }

    @Override // atd.ah.getDeviceData
    public final String getSDKEphemeralPublicKey() throws Throwable {
        Object obj;
        int i = getDeviceData + 73;
        getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            Object[] objArr = new Object[1];
            a((AudioTrack.getMinVolume() > 1.0f ? 1 : (AudioTrack.getMinVolume() == 1.0f ? 0 : -1)) * 112, (char) (ViewConfiguration.getJumpTapTimeout() / 97), 111 - (ViewConfiguration.getScrollBarSize() * 38), objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            a(36 - (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), (char) (ViewConfiguration.getJumpTapTimeout() >> 16), (ViewConfiguration.getScrollBarSize() >> 8) + 10, objArr2);
            obj = objArr2[0];
        }
        return ((String) obj).intern();
    }

    @Override // atd.ah.getDeviceData
    public final int getSDKReferenceNumber() {
        int i = getSDKTransactionID + FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            return UserVerificationMethods.USER_VERIFY_HANDPRINT;
        }
        throw null;
    }

    @Override // atd.ah.getDeviceData
    public final int getSDKTransactionID() {
        getDeviceData = (getSDKTransactionID + 113) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return 16;
    }
}
