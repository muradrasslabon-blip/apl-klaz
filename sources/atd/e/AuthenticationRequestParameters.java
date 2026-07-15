package atd.e;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import atd.bb.getTransactionStatus;
import com.behaviosec.android.IBehavioSecFieldCallback;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRequestParameters {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final /* synthetic */ AuthenticationRequestParameters[] $VALUES;
    private static short[] AuthenticationRequestParameters;
    private static int ChallengeResult;
    private static int ChallengeResultCancelled;
    public static final AuthenticationRequestParameters V2_1_0;
    public static final AuthenticationRequestParameters V2_2_0;
    private static byte[] getDeviceData;
    private static int getMessageVersion;
    private static int getSDKAppID;
    private static int getSDKEphemeralPublicKey;
    private static int getSDKReferenceNumber;
    private static int getSDKTransactionID;
    private final atd.g.getDeviceData mDataVersion;
    private final String mVersion;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r6, int r7, short r8) {
        /*
            int r6 = r6 * 3
            int r6 = 1 - r6
            int r8 = r8 * 4
            int r8 = 105 - r8
            int r7 = r7 * 4
            int r7 = 4 - r7
            byte[] r0 = atd.e.AuthenticationRequestParameters.$$a
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r6
            r5 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r6) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            r3 = r0[r7]
        L26:
            int r7 = r7 + 1
            int r8 = r8 + r3
            r3 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.e.AuthenticationRequestParameters.$$c(int, int, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKEphemeralPublicKey = 0;
        getMessageVersion = 1;
        ChallengeResultCancelled = 0;
        ChallengeResult = 1;
        getSDKAppID();
        Object[] objArr = new Object[1];
        a(ExpandableListView.getPackedPositionGroup(0L) + 316638573, (-27) - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (-1260371488) + ExpandableListView.getPackedPositionChild(0L), (byte) View.MeasureSpec.getSize(0), (short) (84 - (ViewConfiguration.getWindowTouchSlop() >> 8)), objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        a(316638537 - (ViewConfiguration.getTapTimeout() >> 16), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) - 26, (-1260371482) - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (byte) (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), (short) (39 - (ViewConfiguration.getPressedStateDuration() >> 16)), objArr2);
        V2_1_0 = new AuthenticationRequestParameters(strIntern, 0, ((String) objArr2[0]).intern(), atd.g.getDeviceData.V1_6);
        Object[] objArr3 = new Object[1];
        a(Color.green(0) + 316638573, (-26) - TextUtils.indexOf("", "", 0, 0), (-1260371478) - (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), (byte) (ViewConfiguration.getLongPressTimeout() >> 16), (short) ((-121) - View.MeasureSpec.makeMeasureSpec(0, 0)), objArr3);
        String strIntern2 = ((String) objArr3[0]).intern();
        Object[] objArr4 = new Object[1];
        a(316638536 - TextUtils.lastIndexOf("", '0', 0), (ViewConfiguration.getFadingEdgeLength() >> 16) - 26, (KeyEvent.getMaxKeyCode() >> 16) - 1260371472, (byte) Color.blue(0), (short) ((-97) - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), objArr4);
        V2_2_0 = new AuthenticationRequestParameters(strIntern2, 1, ((String) objArr4[0]).intern(), atd.g.getDeviceData.V1_7);
        $VALUES = getSDKReferenceNumber();
        getSDKEphemeralPublicKey = (getMessageVersion + 39) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private AuthenticationRequestParameters(String str, int i, String str2, atd.g.getDeviceData getdevicedata) {
        this.mVersion = str2;
        this.mDataVersion = getdevicedata;
    }

    private static void a(int i, int i2, int i3, byte b, short s, Object[] objArr) throws Throwable {
        int i4;
        long j;
        int i5;
        int i6;
        int i7;
        long j2;
        int i8;
        int i9;
        int length;
        byte[] bArr;
        int length2;
        byte[] bArr2;
        int i10;
        int i11;
        int i12;
        getTransactionStatus gettransactionstatus = new getTransactionStatus();
        StringBuilder sb = new StringBuilder();
        try {
            int i13 = 1;
            Object[] objArr2 = {Integer.valueOf(i2), Integer.valueOf(getSDKAppID)};
            Object sDKTransactionID = ChallengeResult.getSDKTransactionID(-217286249);
            Class cls = Integer.TYPE;
            int i14 = 4;
            if (sDKTransactionID == null) {
                int iMakeMeasureSpec = 33 - View.MeasureSpec.makeMeasureSpec(0, 0);
                byte b2 = (byte) ($$b - 4);
                i4 = -217286249;
                byte b3 = b2;
                j = 0;
                sDKTransactionID = ChallengeResult.getDeviceData(1225 - ExpandableListView.getPackedPositionGroup(0L), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), iMakeMeasureSpec, 795115399, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{cls, cls});
            } else {
                i4 = -217286249;
                j = 0;
            }
            int iIntValue = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                $10 = ($11 + 115) % UserVerificationMethods.USER_VERIFY_PATTERN;
                i5 = 1;
            } else {
                $11 = ($10 + 17) % UserVerificationMethods.USER_VERIFY_PATTERN;
                i5 = 0;
            }
            if (i5 != 0) {
                int i15 = ($10 + 95) % UserVerificationMethods.USER_VERIFY_PATTERN;
                $11 = i15;
                byte[] bArr3 = getDeviceData;
                if (bArr3 != null) {
                    int i16 = i15 + 19;
                    $10 = i16 % UserVerificationMethods.USER_VERIFY_PATTERN;
                    if (i16 % 2 != 0) {
                        length2 = bArr3.length;
                        bArr2 = new byte[length2];
                        i10 = 1;
                    } else {
                        length2 = bArr3.length;
                        bArr2 = new byte[length2];
                        i10 = 0;
                    }
                    j2 = 20070962823959587L;
                    while (i10 < length2) {
                        Object[] objArr3 = {Integer.valueOf(bArr3[i10])};
                        Object sDKTransactionID2 = ChallengeResult.getSDKTransactionID(1659653064);
                        if (sDKTransactionID2 == null) {
                            i11 = i13;
                            i12 = i14;
                            sDKTransactionID2 = ChallengeResult.getDeviceData(3317 - (ViewConfiguration.getGlobalActionKeyTimeout() > j ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j ? 0 : -1)), (char) TextUtils.indexOf("", "", 0, 0), TextUtils.indexOf("", "", 0) + 33, -1098625576, false, IBehavioSecFieldCallback.NORMAL_COLLECTION, new Class[]{cls});
                        } else {
                            i11 = i13;
                            i12 = i14;
                        }
                        bArr2[i10] = ((Byte) ((Method) sDKTransactionID2).invoke(null, objArr3)).byteValue();
                        i10++;
                        i14 = i12;
                        i13 = i11;
                    }
                    bArr3 = bArr2;
                } else {
                    j2 = 20070962823959587L;
                }
                i6 = i13;
                i7 = i14;
                if (bArr3 != null) {
                    byte[] bArr4 = getDeviceData;
                    Object[] objArr4 = new Object[2];
                    objArr4[i6] = Integer.valueOf(getSDKTransactionID);
                    objArr4[0] = Integer.valueOf(i3);
                    Object sDKTransactionID3 = ChallengeResult.getSDKTransactionID(i4);
                    if (sDKTransactionID3 == null) {
                        byte b4 = (byte) ($$b - 4);
                        byte b5 = b4;
                        sDKTransactionID3 = ChallengeResult.getDeviceData(1224 - ImageFormat.getBitsPerPixel(0), (char) KeyEvent.keyCodeFromString(""), TextUtils.getOffsetAfter("", 0) + 33, 795115399, false, $$c(b4, b5, (byte) (b5 + 1)), new Class[]{cls, cls});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr4[((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue()]) ^ j2)) + ((int) (((long) getSDKAppID) ^ j2)));
                } else {
                    iIntValue = (short) (((short) (((long) AuthenticationRequestParameters[i3 + ((int) (((long) getSDKTransactionID) ^ j2))]) ^ j2)) + ((int) (((long) getSDKAppID) ^ j2)));
                }
            } else {
                i6 = 1;
                i7 = 4;
                j2 = 20070962823959587L;
            }
            if (iIntValue > 0) {
                $11 = ($10 + 1) % UserVerificationMethods.USER_VERIFY_PATTERN;
                gettransactionstatus.getDeviceData = ((i3 + iIntValue) - 2) + ((int) (((long) getSDKTransactionID) ^ j2)) + i5;
                int i17 = getSDKReferenceNumber;
                Object[] objArr5 = new Object[i7];
                objArr5[3] = sb;
                objArr5[2] = Integer.valueOf(i17);
                objArr5[i6] = Integer.valueOf(i);
                objArr5[0] = gettransactionstatus;
                Object sDKTransactionID4 = ChallengeResult.getSDKTransactionID(-488867474);
                if (sDKTransactionID4 == null) {
                    byte b6 = (byte) ($$b - 4);
                    byte b7 = b6;
                    sDKTransactionID4 = ChallengeResult.getDeviceData(Color.red(0) + 2158, (char) View.MeasureSpec.getSize(0), (KeyEvent.getMaxKeyCode() >> 16) + 36, 1052016510, false, $$c(b6, b7, b7), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) sDKTransactionID4).invoke(null, objArr5)).append(gettransactionstatus.getSDKAppID);
                gettransactionstatus.getSDKReferenceNumber = gettransactionstatus.getSDKAppID;
                byte[] bArr5 = getDeviceData;
                if (bArr5 != null) {
                    int i18 = $10 + 77;
                    $11 = i18 % UserVerificationMethods.USER_VERIFY_PATTERN;
                    if (i18 % 2 == 0) {
                        length = bArr5.length;
                        bArr = new byte[length];
                    } else {
                        length = bArr5.length;
                        bArr = new byte[length];
                    }
                    for (int i19 = 0; i19 < length; i19++) {
                        bArr[i19] = (byte) (((long) bArr5[i19]) ^ j2);
                    }
                    bArr5 = bArr;
                }
                if (bArr5 != null) {
                    $11 = ($10 + 121) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    i8 = i6;
                    i9 = i8;
                } else {
                    i8 = 0;
                    i9 = i6;
                }
                gettransactionstatus.AuthenticationRequestParameters = i9;
                $11 = ($10 + 83) % UserVerificationMethods.USER_VERIFY_PATTERN;
                while (gettransactionstatus.AuthenticationRequestParameters < iIntValue) {
                    $10 = ($11 + 85) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    int i20 = gettransactionstatus.getDeviceData;
                    if (i8 != 0) {
                        byte[] bArr6 = getDeviceData;
                        gettransactionstatus.getDeviceData = i20 - 1;
                        gettransactionstatus.getSDKAppID = (char) (gettransactionstatus.getSDKReferenceNumber + (((byte) (((byte) (((long) bArr6[i20]) ^ j2)) + s)) ^ b));
                    } else {
                        short[] sArr = AuthenticationRequestParameters;
                        gettransactionstatus.getDeviceData = i20 - 1;
                        gettransactionstatus.getSDKAppID = (char) (gettransactionstatus.getSDKReferenceNumber + (((short) (((short) (((long) sArr[i20]) ^ j2)) + s)) ^ b));
                    }
                    sb.append(gettransactionstatus.getSDKAppID);
                    gettransactionstatus.getSDKReferenceNumber = gettransactionstatus.getSDKAppID;
                    gettransactionstatus.AuthenticationRequestParameters++;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    public static AuthenticationRequestParameters[] getDeviceData() {
        ChallengeResult = (ChallengeResultCancelled + 63) % UserVerificationMethods.USER_VERIFY_PATTERN;
        AuthenticationRequestParameters[] authenticationRequestParametersArrValues = values();
        ChallengeResultCancelled = (ChallengeResult + 39) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return authenticationRequestParametersArrValues;
    }

    public static void getSDKAppID() {
        getSDKTransactionID = 2054400514;
        getSDKAppID = 829166650;
        getSDKReferenceNumber = -598970678;
        getDeviceData = new byte[]{-50, 94, -7, 93, -6, -85, -49, -8, -11, -1, -10, -50, 105, -123, 111, -123, 118, -49, 71, 125, 69, 125};
    }

    private static /* synthetic */ AuthenticationRequestParameters[] getSDKReferenceNumber() {
        int i = (ChallengeResultCancelled + 87) % UserVerificationMethods.USER_VERIFY_PATTERN;
        ChallengeResult = i;
        AuthenticationRequestParameters[] authenticationRequestParametersArr = {V2_1_0, V2_2_0};
        int i2 = i + 37;
        ChallengeResultCancelled = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            return authenticationRequestParametersArr;
        }
        throw null;
    }

    public static AuthenticationRequestParameters getSDKTransactionID(String str) {
        AuthenticationRequestParameters[] authenticationRequestParametersArrValues;
        int length;
        int i;
        if (!TextUtils.isEmpty(str)) {
            int i2 = ChallengeResultCancelled + 31;
            ChallengeResult = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i2 % 2 == 0) {
                authenticationRequestParametersArrValues = values();
                length = authenticationRequestParametersArrValues.length;
                i = 1;
            } else {
                authenticationRequestParametersArrValues = values();
                length = authenticationRequestParametersArrValues.length;
                i = 0;
            }
            while (i < length) {
                AuthenticationRequestParameters authenticationRequestParameters = authenticationRequestParametersArrValues[i];
                if (authenticationRequestParameters.AuthenticationRequestParameters().equals(str)) {
                    int i3 = ChallengeResult + 87;
                    ChallengeResultCancelled = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
                    if (i3 % 2 == 0) {
                        return authenticationRequestParameters;
                    }
                    throw null;
                }
                i++;
            }
        }
        throw atd.aa.getDeviceData.MESSAGE_VERSION.getSDKAppID();
    }

    public static void init$0() {
        $$a = new byte[]{29, 9, 51, -111};
        $$b = 4;
    }

    public static AuthenticationRequestParameters valueOf(String str) {
        ChallengeResultCancelled = (ChallengeResult + 123) % UserVerificationMethods.USER_VERIFY_PATTERN;
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) Enum.valueOf(AuthenticationRequestParameters.class, str);
        int i = ChallengeResultCancelled + 15;
        ChallengeResult = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            int i2 = 63 / 0;
        }
        return authenticationRequestParameters;
    }

    public static AuthenticationRequestParameters[] values() {
        ChallengeResult = (ChallengeResultCancelled + 1) % UserVerificationMethods.USER_VERIFY_PATTERN;
        AuthenticationRequestParameters[] authenticationRequestParametersArr = (AuthenticationRequestParameters[]) $VALUES.clone();
        ChallengeResult = (ChallengeResultCancelled + 77) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return authenticationRequestParametersArr;
    }

    public final String AuthenticationRequestParameters() {
        int i = (ChallengeResult + 59) % UserVerificationMethods.USER_VERIFY_PATTERN;
        ChallengeResultCancelled = i;
        String str = this.mVersion;
        int i2 = i + 43;
        ChallengeResult = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 != 0) {
            return str;
        }
        throw null;
    }

    @Override // java.lang.Enum
    public final String toString() {
        int i = ChallengeResultCancelled + 75;
        ChallengeResult = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            AuthenticationRequestParameters();
            throw null;
        }
        String strAuthenticationRequestParameters = AuthenticationRequestParameters();
        ChallengeResult = (ChallengeResultCancelled + 117) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return strAuthenticationRequestParameters;
    }

    public final atd.g.getDeviceData getSDKTransactionID() {
        int i = (ChallengeResultCancelled + 105) % UserVerificationMethods.USER_VERIFY_PATTERN;
        ChallengeResult = i;
        atd.g.getDeviceData getdevicedata = this.mDataVersion;
        ChallengeResultCancelled = (i + 13) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return getdevicedata;
    }
}
