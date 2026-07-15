package atd.k;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKTransactionID extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static int getSDKReferenceNumber;
    private static int getSDKTransactionID;
    private final Calendar getDeviceData;

    private static String $$d(short s, int i, short s2) {
        byte[] bArr = $$a;
        int i2 = s * 2;
        int i3 = (s2 * 2) + 4;
        int i4 = (i * 2) + 98;
        byte[] bArr2 = new byte[i2 + 1];
        int i5 = -1;
        if (bArr == null) {
            i3++;
            i4 = i3 + (-i2);
        }
        while (true) {
            int i6 = i3;
            int i7 = i4;
            i5++;
            bArr2[i5] = (byte) i7;
            if (i5 == i2) {
                return new String(bArr2, 0);
            }
            i3 = i6 + 1;
            i4 = i7 + (-bArr[i6]);
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        AuthenticationRequestParameters = 0;
        getSDKEphemeralPublicKey = 1;
        getSDKReferenceNumber = 0;
        getSDKTransactionID = 1;
        getSDKAppID();
        TextUtils.lastIndexOf("", '0', 0);
        ViewConfiguration.getWindowTouchSlop();
        ViewConfiguration.getScrollFriction();
        new getSDKAppID((byte) 0);
        int i = getSDKEphemeralPublicKey + FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            int i2 = 17 / 0;
        }
    }

    private getSDKTransactionID(Calendar calendar) {
        calendar.getClass();
        this.getDeviceData = calendar;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(int r23, int r24, java.lang.String r25, int r26, boolean r27, java.lang.Object[] r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 327
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.k.getSDKTransactionID.b(int, int, java.lang.String, int, boolean, java.lang.Object[]):void");
    }

    public static void getSDKAppID() {
        getSDKAppID = 711855197;
    }

    public static void init$0() {
        $$a = new byte[]{80, -63, 35, 89};
        $$b = 8;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() throws Throwable {
        Object[] objArr = new Object[1];
        b(Gravity.getAbsoluteGravity(0, 0) + 11, ExpandableListView.getPackedPositionType(0L) + UserVerificationMethods.USER_VERIFY_HANDPRINT, "\u0013\uffe7\uffe7\ufffe\ufffe￢￢\u0007\u0007\r\r\u0013\u0013\u0013", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 13, false, objArr);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(((String) objArr[0]).intern(), Locale.getDefault());
        Object[] objArr2 = new Object[1];
        b(-TextUtils.lastIndexOf("", '0'), 232 - (ViewConfiguration.getJumpTapTimeout() >> 16), "\ufff5\u0007\u0006", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 3, false, objArr2);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone(((String) objArr2[0]).intern()));
        String str = simpleDateFormat.format(this.getDeviceData.getTime());
        str.getClass();
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl(str));
        getSDKReferenceNumber = (getSDKTransactionID + 49) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return stringValueM50boximpl;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class getSDKAppID {
        private getSDKAppID() {
        }

        public /* synthetic */ getSDKAppID(byte b) {
            this();
        }
    }

    public /* synthetic */ getSDKTransactionID(byte b) {
        this(Calendar.getInstance());
    }

    public getSDKTransactionID() {
        this((byte) 0);
    }
}
