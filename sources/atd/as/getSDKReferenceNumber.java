package atd.as;

import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.Warning;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKReferenceNumber implements getSDKTransactionID {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    public static final getSDKReferenceNumber getDeviceData;
    private static int getMessageVersion;
    private static int getSDKAppID;
    private static int getSDKReferenceNumber;
    private static int getSDKTransactionID;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r5, int r6, byte r7) {
        /*
            byte[] r0 = atd.as.getSDKReferenceNumber.$$a
            int r7 = r7 * 4
            int r7 = 4 - r7
            int r5 = r5 * 4
            int r1 = 1 - r5
            int r6 = r6 * 2
            int r6 = r6 + 98
            byte[] r1 = new byte[r1]
            r2 = 0
            int r5 = 0 - r5
            if (r0 != 0) goto L19
            r6 = r5
            r4 = r7
            r3 = r2
            goto L29
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r5) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L25:
            r4 = r0[r7]
            int r3 = r3 + 1
        L29:
            int r7 = r7 + 1
            int r6 = r6 + r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.as.getSDKReferenceNumber.$$c(int, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        AuthenticationRequestParameters = 0;
        getMessageVersion = 1;
        getSDKReferenceNumber = 0;
        getSDKTransactionID = 1;
        getSDKAppID();
        getDeviceData = new getSDKReferenceNumber();
        AuthenticationRequestParameters = (getMessageVersion + 87) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private getSDKReferenceNumber() {
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(boolean r23, int r24, java.lang.String r25, int r26, int r27, java.lang.Object[] r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.as.getSDKReferenceNumber.a(boolean, int, java.lang.String, int, int, java.lang.Object[]):void");
    }

    public static void getSDKAppID() {
        getSDKAppID = 711855267;
    }

    public static void init$0() {
        $$a = new byte[]{49, -90, -82, 29};
        $$b = 195;
    }

    @Override // com.adyen.threeds2.Warning
    public final String getID() throws Throwable {
        getSDKTransactionID = (getSDKReferenceNumber + 3) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Object[] objArr = new Object[1];
        a(false, ((Process.getThreadPriority(0) + 20) >> 6) + 166, "\uffef\u0011\u0015￮", 1 - KeyEvent.keyCodeFromString(""), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 5, objArr);
        String strIntern = ((String) objArr[0]).intern();
        int i = getSDKTransactionID + 87;
        getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.adyen.threeds2.Warning
    public final String getMessage() throws Throwable {
        getSDKReferenceNumber = (getSDKTransactionID + 5) % UserVerificationMethods.USER_VERIFY_PATTERN;
        Object[] objArr = new Object[1];
        a(true, 192 - MotionEvent.axisFromString(""), "\u0012\u0006ￃ\u0015\u0012ￃ\u0007\b\u0017\u0012\u0012\u0015ￃ\u0016\fￃ\u0017\fￃ\u0017\u0004\u000b\u0017ￃ\b\u0017\u0004\u0006\f\u0007\u0011\fￃ\u001c\u0004\u0010ￃ\u000b\u0006\f\u000b\u001aￃￏ\u0007\b\u000e\u0006\u0012\u000f\u0011\u0018ￃ\u0016\fￃ\u0015\b\u0007\u0004\u0012\u000f\u0017\u0012\u0012\u0005ￃ\u0016ￊ\b\u0006\f\u0019\b\u0007ￃ\b\u000b\ufff7\uffd1\u0007\b\u0016\f\u0010\u0012\u0015\u0013\u0010", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 80, 90 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr);
        String strIntern = ((String) objArr[0]).intern();
        int i = getSDKReferenceNumber + 121;
        getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.adyen.threeds2.Warning
    public final Warning.Severity getSeverity() {
        int i = getSDKTransactionID + 75;
        getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            return Warning.Severity.HIGH;
        }
        int i2 = 1 / 0;
        return Warning.Severity.HIGH;
    }
}
