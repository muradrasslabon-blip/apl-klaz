package atd.p;

import android.app.Application;
import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeResultError extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    private static int ChallengeResultCancelled;
    private static int getSDKAppID;
    private static int getSDKReferenceNumber;
    private static int[] getSDKTransactionID;
    private final atd.t.getSDKReferenceNumber getDeviceData;

    private static String $$d(int i, byte b, int i2) {
        byte[] bArr = $$a;
        int i3 = 114 - b;
        int i4 = (i * 2) + 4;
        int i5 = i2 * 4;
        byte[] bArr2 = new byte[1 - i5];
        int i6 = 0 - i5;
        int i7 = -1;
        if (bArr == null) {
            i3 = (-i4) + i3;
            i4++;
            bArr = bArr;
            i7 = -1;
        }
        while (true) {
            int i8 = i7 + 1;
            bArr2[i8] = (byte) i3;
            if (i8 == i6) {
                return new String(bArr2, 0);
            }
            int i9 = i3;
            byte[] bArr3 = bArr;
            i3 = (-bArr[i4]) + i9;
            i4++;
            bArr = bArr3;
            i7 = i8;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKAppID = 0;
        ChallengeResultCancelled = 1;
        getSDKReferenceNumber = 0;
        AuthenticationRequestParameters = 1;
        getSDKTransactionID();
        ExpandableListView.getPackedPositionForChild(0, 0);
        new AuthenticationRequestParameters((byte) 0);
        ChallengeResultCancelled = (getSDKAppID + 49) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    private ChallengeResultError(Application application, atd.t.getSDKReferenceNumber getsdkreferencenumber) {
        application.getClass();
        getsdkreferencenumber.getClass();
        this.getDeviceData = getsdkreferencenumber;
    }

    private static void b(int[] iArr, int i, Object[] objArr) throws Throwable {
        int i2;
        int i3;
        atd.bb.getMessageVersion getmessageversion = new atd.bb.getMessageVersion();
        char[] cArr = new char[4];
        byte b = 2;
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = getSDKTransactionID;
        Class cls = Integer.TYPE;
        int i4 = 16;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i5 = 0;
            i2 = 53070;
            while (i5 < length) {
                int i6 = $11 + 5;
                byte b2 = b;
                $10 = i6 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i6 % 2 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr2[i5])};
                        Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(-1667528016);
                        if (sDKTransactionID == null) {
                            sDKTransactionID = atd.e.ChallengeResult.getDeviceData(TextUtils.getTrimmedLength("") + 2223, (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 53070), 21 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 1089703072, false, $$d(0, (byte) 0, 0), new Class[]{cls});
                        }
                        iArr3[i5] = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr3 = {Integer.valueOf(iArr2[i5])};
                    Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(-1667528016);
                    if (sDKTransactionID2 == null) {
                        sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(View.MeasureSpec.getMode(0) + 2223, (char) (Color.red(0) + 53070), (Process.myTid() >> 22) + 21, 1089703072, false, $$d(0, (byte) 0, 0), new Class[]{cls});
                    }
                    iArr3[i5] = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                    i5++;
                }
                $11 = ($10 + 83) % UserVerificationMethods.USER_VERIFY_PATTERN;
                b = b2;
            }
            iArr2 = iArr3;
        } else {
            i2 = 53070;
        }
        byte b3 = b;
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = getSDKTransactionID;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i7 = 0;
            while (i7 < length3) {
                int i8 = i4;
                int i9 = $10 + 69;
                $11 = i9 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i9 % 2 == 0) {
                    Object[] objArr4 = {Integer.valueOf(iArr5[i7])};
                    Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(-1667528016);
                    if (sDKTransactionID3 == null) {
                        sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData((ViewConfiguration.getLongPressTimeout() >> 16) + 2223, (char) (i2 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), TextUtils.getOffsetAfter("", 0) + 21, 1089703072, false, $$d(0, (byte) 0, 0), new Class[]{cls});
                    }
                    iArr6[i7] = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                    i7 <<= 1;
                } else {
                    Object[] objArr5 = {Integer.valueOf(iArr5[i7])};
                    Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(-1667528016);
                    if (sDKTransactionID4 == null) {
                        sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData(2223 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) (TextUtils.indexOf((CharSequence) "", '0') + 53071), 22 - (ViewConfiguration.getScrollFriction() > BitmapDescriptorFactory.HUE_RED ? 1 : (ViewConfiguration.getScrollFriction() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), 1089703072, false, $$d(0, (byte) 0, 0), new Class[]{cls});
                    }
                    iArr6[i7] = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                    i7++;
                }
                i4 = i8;
            }
            iArr5 = iArr6;
        }
        int i10 = i4;
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        getmessageversion.getSDKAppID = 0;
        while (true) {
            int i11 = getmessageversion.getSDKAppID;
            if (i11 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i);
                return;
            }
            $11 = ($10 + 105) % UserVerificationMethods.USER_VERIFY_PATTERN;
            int i12 = iArr[i11];
            char c = (char) (i12 >> 16);
            cArr[0] = c;
            char c2 = (char) i12;
            cArr[1] = c2;
            char c3 = (char) (iArr[i11 + 1] >> 16);
            cArr[b3] = c3;
            char c4 = (char) iArr[i11 + 1];
            cArr[3] = c4;
            getmessageversion.getDeviceData = (c << 16) + c2;
            getmessageversion.AuthenticationRequestParameters = (c3 << 16) + c4;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr4);
            $10 = ($11 + FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) % UserVerificationMethods.USER_VERIFY_PATTERN;
            int i13 = 0;
            while (true) {
                i3 = getmessageversion.getDeviceData;
                if (i13 >= i10) {
                    break;
                }
                int i14 = i3 ^ iArr4[i13];
                getmessageversion.getDeviceData = i14;
                int sDKReferenceNumber = atd.bb.getMessageVersion.getSDKReferenceNumber(i14);
                Object[] objArr6 = new Object[4];
                objArr6[3] = getmessageversion;
                objArr6[b3] = getmessageversion;
                objArr6[1] = Integer.valueOf(sDKReferenceNumber);
                objArr6[0] = getmessageversion;
                Object sDKTransactionID5 = atd.e.ChallengeResult.getSDKTransactionID(1513246698);
                if (sDKTransactionID5 == null) {
                    sDKTransactionID5 = atd.e.ChallengeResult.getDeviceData(2386 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), TextUtils.indexOf((CharSequence) "", '0', 0) + 20, -2040903174, false, $$d(0, b3, 0), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) sDKTransactionID5).invoke(null, objArr6)).intValue();
                getmessageversion.getDeviceData = getmessageversion.AuthenticationRequestParameters;
                getmessageversion.AuthenticationRequestParameters = iIntValue;
                i13++;
                b3 = 2;
                i10 = 16;
            }
            int i15 = getmessageversion.AuthenticationRequestParameters;
            getmessageversion.getDeviceData = i15;
            getmessageversion.AuthenticationRequestParameters = i3;
            int i16 = i3 ^ iArr4[16];
            getmessageversion.AuthenticationRequestParameters = i16;
            int i17 = i15 ^ iArr4[17];
            getmessageversion.getDeviceData = i17;
            cArr[0] = (char) (i17 >>> 16);
            cArr[1] = (char) i17;
            cArr[2] = (char) (i16 >>> 16);
            cArr[3] = (char) i16;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr4);
            int i18 = getmessageversion.getSDKAppID;
            cArr2[i18 * 2] = cArr[0];
            cArr2[(i18 * 2) + 1] = cArr[1];
            cArr2[(i18 * 2) + 2] = cArr[2];
            cArr2[(i18 * 2) + 3] = cArr[3];
            Object[] objArr7 = {getmessageversion, getmessageversion};
            Object sDKTransactionID6 = atd.e.ChallengeResult.getSDKTransactionID(35442447);
            if (sDKTransactionID6 == null) {
                i10 = 16;
                sDKTransactionID6 = atd.e.ChallengeResult.getDeviceData(1861 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) KeyEvent.getDeadChar(0, 0), 39 - Process.getGidForName(""), -562771681, false, $$d(0, (byte) 1, 0), new Class[]{Object.class, Object.class});
            } else {
                i10 = 16;
            }
            ((Method) sDKTransactionID6).invoke(null, objArr7);
            b3 = 2;
        }
    }

    public static void getSDKTransactionID() {
        getSDKTransactionID = new int[]{-1307514216, 293594917, 1686470481, -1990625095, -169548852, 186135114, 369992620, -1150141835, 1377946562, 487480235, -1467610889, 515735991, -1416963950, 98920456, -383914253, -1886155694, 1321396791, -929015229};
    }

    public static void init$0() {
        $$a = new byte[]{6, -26, -55, -87};
        $$b = 175;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final DeviceParameterResult getSDKReferenceNumber() throws Throwable {
        atd.t.getSDKReferenceNumber getsdkreferencenumber = this.getDeviceData;
        Object[] objArr = new Object[1];
        b(new int[]{149548009, 1020970703, 2053480278, -1816418065, -1055231003, 1934757472}, 10 - (KeyEvent.getMaxKeyCode() >> 16), objArr);
        String strAuthenticationRequestParameters = getsdkreferencenumber.AuthenticationRequestParameters(((String) objArr[0]).intern());
        if (strAuthenticationRequestParameters == null) {
            DeviceParameterResult.Failure failure = new DeviceParameterResult.Failure(DeviceParameterResult.Failure.Reason.NULL_OR_BLANK);
            int i = getSDKReferenceNumber + 81;
            AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 != 0) {
                return failure;
            }
            throw null;
        }
        int i2 = getSDKReferenceNumber + 59;
        AuthenticationRequestParameters = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i3 = i2 % 2;
        DeviceParameterResult.Success.StringValue stringValueM50boximpl = DeviceParameterResult.Success.StringValue.m50boximpl(DeviceParameterResult.Success.StringValue.m51constructorimpl(strAuthenticationRequestParameters));
        if (i3 == 0) {
            int i4 = 80 / 0;
        }
        return stringValueM50boximpl;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AuthenticationRequestParameters {
        private AuthenticationRequestParameters() {
        }

        public /* synthetic */ AuthenticationRequestParameters(byte b) {
            this();
        }
    }

    public /* synthetic */ ChallengeResultError(Application application) {
        this(application, new atd.t.getSDKAppID(application));
    }
}
