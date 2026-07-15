package atd.c;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.room.coroutines.f;
import androidx.transition.l0;
import atd.l.getSDKReferenceNumber;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import kotlinx.serialization.json.a0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class getSDKTransactionID implements Parcelable {
    private static final byte[] $$c = null;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static int AuthenticationRequestParameters;
    public static final Parcelable.Creator<getSDKTransactionID> CREATOR;
    private static int getDeviceData;
    private static int getMessageVersion;
    private static int getSDKAppID;
    private static int[] getSDKReferenceNumber;
    private atd.h.getSDKTransactionID getSDKTransactionID;

    /* JADX INFO: renamed from: atd.c.getSDKTransactionID$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static /* synthetic */ class AnonymousClass2 {
        private static int AuthenticationRequestParameters = 1;
        private static int getDeviceData;
        static final /* synthetic */ int[] getSDKTransactionID;

        static {
            int[] iArr = new int[atd.h.getSDKTransactionID.values().length];
            getSDKTransactionID = iArr;
            try {
                iArr[atd.h.getSDKTransactionID.SINGLE_TEXT_INPUT.ordinal()] = 1;
                int i = AuthenticationRequestParameters;
                int i2 = i ^ 69;
                int i3 = ((i & 69) | i2) << 1;
                int i4 = -i2;
                getDeviceData = ((i3 & i4) + (i3 | i4)) % UserVerificationMethods.USER_VERIFY_PATTERN;
            } catch (NoSuchFieldError unused) {
            }
            try {
                getSDKTransactionID[atd.h.getSDKTransactionID.SINGLE_SELECT.ordinal()] = 2;
                int i5 = AuthenticationRequestParameters;
                int i6 = ((i5 ^ 27) | (i5 & 27)) << 1;
                int i7 = -(((~i5) & 27) | (i5 & (-28)));
                getDeviceData = (((i6 | i7) << 1) - (i7 ^ i6)) % UserVerificationMethods.USER_VERIFY_PATTERN;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                getSDKTransactionID[atd.h.getSDKTransactionID.MULTI_SELECT.ordinal()] = 3;
                int i8 = getDeviceData + 98;
                AuthenticationRequestParameters = ((i8 ^ (-1)) + (i8 << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                getSDKTransactionID[atd.h.getSDKTransactionID.OUT_OF_BAND.ordinal()] = 4;
                int i9 = AuthenticationRequestParameters;
                int i10 = i9 ^ 3;
                int i11 = ((3 & i9) | i10) << 1;
                int i12 = -i10;
                getDeviceData = (((i11 | i12) << 1) - (i11 ^ i12)) % UserVerificationMethods.USER_VERIFY_PATTERN;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                getSDKTransactionID[atd.h.getSDKTransactionID.HTML_UI.ordinal()] = 5;
                int i13 = AuthenticationRequestParameters;
                int i14 = ((i13 ^ 48) + ((i13 & 48) << 1)) - 1;
                getDeviceData = i14 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i14 % 2 != 0) {
                    throw null;
                }
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(short r5, int r6, byte r7) {
        /*
            byte[] r0 = atd.c.getSDKTransactionID.$$c
            int r7 = r7 * 2
            int r1 = r7 + 1
            int r5 = r5 + 112
            int r6 = r6 * 4
            int r6 = 4 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L14
            r4 = r7
            r3 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r7) goto L20
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L20:
            int r3 = r3 + 1
            r4 = r0[r6]
        L24:
            int r6 = r6 + 1
            int r5 = r5 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.c.getSDKTransactionID.$$g(short, int, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        getSDKAppID = 0;
        getMessageVersion = 1;
        getDeviceData = 0;
        AuthenticationRequestParameters = 1;
        AuthenticationRequestParameters();
        CREATOR = new Parcelable.Creator<getSDKTransactionID>() { // from class: atd.c.getSDKTransactionID.4
            private static int AuthenticationRequestParameters = 1;
            private static int getSDKAppID;

            private static /* synthetic */ Object AuthenticationRequestParameters(Object[] objArr) {
                Parcel parcel = (Parcel) objArr[1];
                int i = AuthenticationRequestParameters;
                int i2 = ((i | 43) << 1) - (((~i) & 43) | (i & (-44)));
                getSDKAppID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i2 % 2 == 0) {
                    int iAuthenticationRequestParameters = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                    int iAuthenticationRequestParameters2 = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                    int iAuthenticationRequestParameters3 = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                    return (getSDKTransactionID) getDeviceData(iAuthenticationRequestParameters, getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters(), iAuthenticationRequestParameters3, 116993969, new Object[]{parcel}, iAuthenticationRequestParameters2, -116993966);
                }
                int iAuthenticationRequestParameters4 = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                int iAuthenticationRequestParameters5 = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                int iAuthenticationRequestParameters6 = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                throw null;
            }

            public static /* synthetic */ Object getDeviceData(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
                int i7 = ~i;
                int i8 = (~(i7 | i4)) | i6;
                int i9 = ~i6;
                int i10 = ~(i9 | i4 | i);
                int i11 = (~(i | i9)) | i4 | (~(i7 | i6));
                int i12 = (808452096 * i2) + (1454768128 * i3) + (1303248896 * i5) + ((-14360446) * i11) + (14360446 * i10) + (i8 * 14360446) + (1288888451 * i6) + (1317609343 * i4) + 1063714816;
                int iC = f.c(i2, -2062754392, ((-381402339) * i3) + i4 + i6 + i5);
                int i13 = i3 * (-1583251481);
                int i14 = i2 * 1682205048;
                int iE = f.e(iC, -427491328, i14 + i13 + (i5 * (-1355236397)) + (i11 * 294) + (i10 * (-294)) + (i8 * (-294)) + (i6 * (-1355236103)) + ((i4 * (-1355236691)) - 921838429), 844169216, ((-1790509056) * iC) + i12);
                return iE != 1 ? iE != 2 ? iE != 3 ? AuthenticationRequestParameters(objArr) : getSDKAppID(objArr) : getSDKTransactionID(objArr) : getSDKReferenceNumber(objArr);
            }

            private static getSDKTransactionID getSDKAppID(Parcel parcel) {
                int iAuthenticationRequestParameters = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                int iAuthenticationRequestParameters2 = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                int iAuthenticationRequestParameters3 = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                return (getSDKTransactionID) getDeviceData(iAuthenticationRequestParameters, getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters(), iAuthenticationRequestParameters3, 116993969, new Object[]{parcel}, iAuthenticationRequestParameters2, -116993966);
            }

            private static /* synthetic */ Object getSDKReferenceNumber(Object[] objArr) {
                int iIntValue = ((Number) objArr[1]).intValue();
                int i = AuthenticationRequestParameters;
                getSDKAppID = f.d((i | 124) << 1, i ^ 124, 1, UserVerificationMethods.USER_VERIFY_PATTERN);
                Object[] objArr2 = {Integer.valueOf(iIntValue)};
                int iAuthenticationRequestParameters = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                int iAuthenticationRequestParameters2 = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                getSDKTransactionID[] getsdktransactionidArr = (getSDKTransactionID[]) getDeviceData(iAuthenticationRequestParameters, getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters(), getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters(), -576007784, objArr2, iAuthenticationRequestParameters2, 576007786);
                int i2 = AuthenticationRequestParameters;
                int i3 = i2 ^ FacebookMediationAdapter.ERROR_NULL_CONTEXT;
                int i4 = i2 & FacebookMediationAdapter.ERROR_NULL_CONTEXT;
                int i5 = (i3 | i4) << 1;
                int i6 = -((i2 | FacebookMediationAdapter.ERROR_NULL_CONTEXT) & (~i4));
                int i7 = ((i5 | i6) << 1) - (i6 ^ i5);
                getSDKAppID = i7 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i7 % 2 != 0) {
                    int i8 = 93 / 0;
                }
                return getsdktransactionidArr;
            }

            private static /* synthetic */ Object getSDKTransactionID(Object[] objArr) {
                int iIntValue = ((Number) objArr[0]).intValue();
                int i = getSDKAppID;
                int i2 = ((i ^ 66) + ((i & 66) << 1)) - 1;
                AuthenticationRequestParameters = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                getSDKTransactionID[] getsdktransactionidArr = new getSDKTransactionID[iIntValue];
                if (i2 % 2 != 0) {
                    return getsdktransactionidArr;
                }
                throw null;
            }

            /* JADX WARN: Type inference failed for: r7v1, types: [atd.c.getSDKTransactionID, java.lang.Object] */
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ getSDKTransactionID createFromParcel(Parcel parcel) {
                int iAuthenticationRequestParameters = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                int iAuthenticationRequestParameters2 = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                int iAuthenticationRequestParameters3 = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                return getDeviceData(iAuthenticationRequestParameters, getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters(), iAuthenticationRequestParameters3, 1637292373, new Object[]{this, parcel}, iAuthenticationRequestParameters2, -1637292373);
            }

            /* JADX WARN: Type inference failed for: r7v2, types: [atd.c.getSDKTransactionID[], java.lang.Object[]] */
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ getSDKTransactionID[] newArray(int i) {
                Object[] objArr = {this, Integer.valueOf(i)};
                int iAuthenticationRequestParameters = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                int iAuthenticationRequestParameters2 = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                return (Object[]) getDeviceData(iAuthenticationRequestParameters, getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters(), getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters(), 9650903, objArr, iAuthenticationRequestParameters2, -9650902);
            }

            private static /* synthetic */ Object getSDKAppID(Object[] objArr) {
                getSDKTransactionID getsdktransactionid = new getSDKTransactionID((Parcel) objArr[0]);
                int i = getSDKAppID;
                int i2 = (i ^ 75) + ((i & 75) << 1);
                AuthenticationRequestParameters = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i2 % 2 != 0) {
                    return getsdktransactionid;
                }
                throw null;
            }

            private static getSDKTransactionID[] getDeviceData(int i) {
                Object[] objArr = {Integer.valueOf(i)};
                int iAuthenticationRequestParameters = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                int iAuthenticationRequestParameters2 = getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters();
                return (getSDKTransactionID[]) getDeviceData(iAuthenticationRequestParameters, getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters(), getSDKReferenceNumber.getDeviceData.AuthenticationRequestParameters(), -576007784, objArr, iAuthenticationRequestParameters2, 576007786);
            }
        };
        getMessageVersion = (getSDKAppID + FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public getSDKTransactionID(a0 a0Var) {
        this.getSDKTransactionID = atd.h.getSDKTransactionID.getSDKReferenceNumber(atd.d.getSDKEphemeralPublicKey.getDeviceData(a0Var, atd.am.getSDKReferenceNumber.ACS_UI_TYPE).getSDKAppID().intValue());
    }

    public static void AuthenticationRequestParameters() {
        getSDKReferenceNumber = new int[]{1459513734, 1274047994, 971388429, 2090270686, -223757674, 378174425, -42860728, 977521125, -1763747201, -127011057, 2078226991, -1724346636, -421621399, 725313949, -1971703369, -1334008160, 1834857517, 1918785651};
    }

    private static void a(int[] iArr, int i, Object[] objArr) throws Throwable {
        long j;
        int i2;
        char[] cArr;
        int[] iArr2;
        int i3;
        int i4;
        int i5;
        atd.bb.getMessageVersion getmessageversion = new atd.bb.getMessageVersion();
        char[] cArr2 = new char[4];
        int i6 = 2;
        char[] cArr3 = new char[iArr.length * 2];
        int[] iArr3 = getSDKReferenceNumber;
        Class cls = Integer.TYPE;
        int i7 = 16;
        int i8 = 0;
        if (iArr3 != null) {
            int length = iArr3.length;
            j = 0;
            int[] iArr4 = new int[length];
            int i9 = 0;
            while (i9 < length) {
                int i10 = $10 + 77;
                $11 = i10 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i10 % i6 == 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr3[i9])};
                        Object sDKTransactionID = atd.e.ChallengeResult.getSDKTransactionID(-1667528016);
                        if (sDKTransactionID == null) {
                            int pressedStateDuration = 2223 - (ViewConfiguration.getPressedStateDuration() >> i7);
                            i3 = i6;
                            char cAlpha = (char) (Color.alpha(i8) + 53070);
                            int bitsPerPixel = ImageFormat.getBitsPerPixel(i8) + 22;
                            byte b = (byte) ($$f & 7);
                            i4 = i7;
                            byte b2 = (byte) (b - 2);
                            i5 = i8;
                            sDKTransactionID = atd.e.ChallengeResult.getDeviceData(pressedStateDuration, cAlpha, bitsPerPixel, 1089703072, false, $$g(b, b2, b2), new Class[]{cls});
                        } else {
                            i3 = i6;
                            i4 = i7;
                            i5 = i8;
                        }
                        iArr4[i9] = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    i3 = i6;
                    i4 = i7;
                    i5 = i8;
                    Object[] objArr3 = {Integer.valueOf(iArr3[i9])};
                    Object sDKTransactionID2 = atd.e.ChallengeResult.getSDKTransactionID(-1667528016);
                    if (sDKTransactionID2 == null) {
                        int i11 = 2224 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                        char size = (char) (View.MeasureSpec.getSize(i5) + 53070);
                        int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 21;
                        byte b3 = (byte) ($$f & 7);
                        byte b4 = (byte) (b3 - 2);
                        sDKTransactionID2 = atd.e.ChallengeResult.getDeviceData(i11, size, longPressTimeout, 1089703072, false, $$g(b3, b4, b4), new Class[]{cls});
                    }
                    iArr4[i9] = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                    i9++;
                }
                i6 = i3;
                i7 = i4;
                i8 = i5;
            }
            iArr3 = iArr4;
        } else {
            j = 0;
        }
        int i12 = i6;
        int i13 = i7;
        int i14 = i8;
        int length2 = iArr3.length;
        int[] iArr5 = new int[length2];
        int[] iArr6 = getSDKReferenceNumber;
        if (iArr6 != null) {
            int length3 = iArr6.length;
            int[] iArr7 = new int[length3];
            int i15 = i14;
            while (i15 < length3) {
                $10 = ($11 + 69) % UserVerificationMethods.USER_VERIFY_PATTERN;
                Object[] objArr4 = {Integer.valueOf(iArr6[i15])};
                Object sDKTransactionID3 = atd.e.ChallengeResult.getSDKTransactionID(-1667528016);
                if (sDKTransactionID3 == null) {
                    int windowTouchSlop = 2223 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    char packedPositionGroup = (char) (ExpandableListView.getPackedPositionGroup(j) + 53070);
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 22;
                    byte b5 = (byte) ($$f & 7);
                    cArr = cArr2;
                    byte b6 = (byte) (b5 - 2);
                    iArr2 = iArr6;
                    sDKTransactionID3 = atd.e.ChallengeResult.getDeviceData(windowTouchSlop, packedPositionGroup, iLastIndexOf, 1089703072, false, $$g(b5, b6, b6), new Class[]{cls});
                } else {
                    cArr = cArr2;
                    iArr2 = iArr6;
                }
                iArr7[i15] = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                i15++;
                $10 = ($11 + 79) % UserVerificationMethods.USER_VERIFY_PATTERN;
                cArr2 = cArr;
                iArr6 = iArr2;
            }
            iArr6 = iArr7;
        }
        char[] cArr4 = cArr2;
        int i16 = i14;
        System.arraycopy(iArr6, i16, iArr5, i16, length2);
        getmessageversion.getSDKAppID = i16;
        while (true) {
            int i17 = getmessageversion.getSDKAppID;
            if (i17 >= iArr.length) {
                objArr[0] = new String(cArr3, 0, i);
                return;
            }
            int i18 = iArr[i17];
            char c = (char) (i18 >> 16);
            cArr4[i16] = c;
            char c2 = (char) i18;
            cArr4[1] = c2;
            char c3 = (char) (iArr[i17 + 1] >> 16);
            cArr4[i12] = c3;
            char c4 = (char) iArr[i17 + 1];
            cArr4[3] = c4;
            getmessageversion.getDeviceData = (c << 16) + c2;
            getmessageversion.AuthenticationRequestParameters = (c3 << 16) + c4;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr5);
            int i19 = 0;
            while (true) {
                i2 = getmessageversion.getDeviceData;
                if (i19 >= i13) {
                    break;
                }
                int i20 = i2 ^ iArr5[i19];
                getmessageversion.getDeviceData = i20;
                int sDKReferenceNumber = atd.bb.getMessageVersion.getSDKReferenceNumber(i20);
                Object[] objArr5 = new Object[4];
                objArr5[3] = getmessageversion;
                objArr5[i12] = getmessageversion;
                objArr5[1] = Integer.valueOf(sDKReferenceNumber);
                objArr5[0] = getmessageversion;
                Object sDKTransactionID4 = atd.e.ChallengeResult.getSDKTransactionID(1513246698);
                if (sDKTransactionID4 == null) {
                    sDKTransactionID4 = atd.e.ChallengeResult.getDeviceData((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 2386, (char) (ExpandableListView.getPackedPositionForGroup(0) > j ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == j ? 0 : -1)), 19 - TextUtils.getCapsMode("", 0, 0), -2040903174, false, $$g((short) 0, 0, (byte) 0), new Class[]{Object.class, cls, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                getmessageversion.getDeviceData = getmessageversion.AuthenticationRequestParameters;
                getmessageversion.AuthenticationRequestParameters = iIntValue;
                i19++;
                i13 = 16;
            }
            int i21 = getmessageversion.AuthenticationRequestParameters;
            getmessageversion.getDeviceData = i21;
            getmessageversion.AuthenticationRequestParameters = i2;
            i13 = 16;
            int i22 = i2 ^ iArr5[16];
            getmessageversion.AuthenticationRequestParameters = i22;
            int i23 = i21 ^ iArr5[17];
            getmessageversion.getDeviceData = i23;
            cArr4[0] = (char) (i23 >>> 16);
            cArr4[1] = (char) i23;
            cArr4[i12] = (char) (i22 >>> 16);
            cArr4[3] = (char) i22;
            atd.bb.getMessageVersion.getSDKTransactionID(iArr5);
            int i24 = getmessageversion.getSDKAppID;
            cArr3[i24 * 2] = cArr4[0];
            cArr3[(i24 * 2) + 1] = cArr4[1];
            cArr3[(i24 * 2) + 2] = cArr4[i12];
            cArr3[(i24 * 2) + 3] = cArr4[3];
            int i25 = i12;
            Object[] objArr6 = new Object[i25];
            objArr6[1] = getmessageversion;
            objArr6[0] = getmessageversion;
            Object sDKTransactionID5 = atd.e.ChallengeResult.getSDKTransactionID(35442447);
            if (sDKTransactionID5 == null) {
                sDKTransactionID5 = atd.e.ChallengeResult.getDeviceData(1861 - (TypedValue.complexToFloat(0) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFloat(0) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), (char) (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), Color.blue(0) + 40, -562771681, false, $$g((short) 1, 0, (byte) 0), new Class[]{Object.class, Object.class});
            }
            ((Method) sDKTransactionID5).invoke(null, objArr6);
            i12 = i25;
            i16 = 0;
        }
    }

    public static getSDKTransactionID getSDKAppID(a0 a0Var) throws Throwable {
        int i = AuthenticationRequestParameters + 73;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            int i2 = AnonymousClass2.getSDKTransactionID[atd.h.getSDKTransactionID.getSDKReferenceNumber(atd.d.getSDKEphemeralPublicKey.getDeviceData(a0Var, atd.am.getSDKReferenceNumber.ACS_UI_TYPE).getSDKAppID().intValue()).ordinal()];
            throw null;
        }
        int iIntValue = atd.d.getSDKEphemeralPublicKey.getDeviceData(a0Var, atd.am.getSDKReferenceNumber.ACS_UI_TYPE).getSDKAppID().intValue();
        int i3 = AnonymousClass2.getSDKTransactionID[atd.h.getSDKTransactionID.getSDKReferenceNumber(iIntValue).ordinal()];
        if (i3 == 1) {
            return new onCompletion(a0Var);
        }
        if (i3 == 2 || i3 == 3) {
            getAdditionalDetails getadditionaldetails = new getAdditionalDetails(a0Var);
            int i4 = AuthenticationRequestParameters + 43;
            getDeviceData = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i4 % 2 == 0) {
                return getadditionaldetails;
            }
            throw null;
        }
        if (i3 == 4) {
            return new ChallengeResultCompleted(a0Var);
        }
        if (i3 == 5) {
            return new ChallengeResult(a0Var);
        }
        Object[] objArr = new Object[1];
        a(new int[]{-301932585, 1428067896, -12159217, 1175733304, -1119528235, -865837606, 2069490334, 22860223, 1665519041, 48478240, -1159955770, -257915455}, TextUtils.getCapsMode("", 0, 0) + 23, objArr);
        String strIntern = ((String) objArr[0]).intern();
        StringBuilder sb = new StringBuilder();
        sb.append(strIntern);
        sb.append(iIntValue);
        throw new RuntimeException(sb.toString());
    }

    public static void init$0() {
        $$c = new byte[]{63, -107, 81, -105};
        $$f = 186;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        int i = (getDeviceData + 65) % UserVerificationMethods.USER_VERIFY_PATTERN;
        AuthenticationRequestParameters = i;
        getDeviceData = (i + FacebookMediationAdapter.ERROR_NULL_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return 0;
    }

    public boolean equals(Object obj) {
        int i = AuthenticationRequestParameters + 67;
        int i2 = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        getDeviceData = i2;
        if (i % 2 != 0) {
            throw null;
        }
        if (this == obj) {
            AuthenticationRequestParameters = (i2 + 73) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return true;
        }
        if (obj != null) {
            int i3 = i2 + 3;
            AuthenticationRequestParameters = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i3 % 2 == 0) {
                throw null;
            }
            if (getClass() != obj.getClass() || this.getSDKTransactionID == ((getSDKTransactionID) obj).getSDKTransactionID) {
                return false;
            }
            int i4 = AuthenticationRequestParameters + 13;
            getDeviceData = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i4 % 2 != 0) {
                int i5 = 32 / 0;
            }
            return true;
        }
        return false;
    }

    public void getDeviceData() {
        int i = getDeviceData;
        this.getSDKTransactionID = null;
        AuthenticationRequestParameters = (i + 55) % UserVerificationMethods.USER_VERIFY_PATTERN;
    }

    public final atd.h.getSDKTransactionID getSDKTransactionID() {
        int i = getDeviceData + 91;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        atd.h.getSDKTransactionID getsdktransactionid = this.getSDKTransactionID;
        if (i2 == 0) {
            int i3 = 70 / 0;
        }
        return getsdktransactionid;
    }

    public int hashCode() {
        atd.h.getSDKTransactionID getsdktransactionid = this.getSDKTransactionID;
        if (getsdktransactionid != null) {
            getDeviceData = (AuthenticationRequestParameters + 1) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return getsdktransactionid.hashCode();
        }
        int i = getDeviceData + 39;
        AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 != 0) {
            return 0;
        }
        throw null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int i2 = getDeviceData + 55;
        AuthenticationRequestParameters = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i3 = i2 % 2;
        atd.h.getSDKTransactionID getsdktransactionid = this.getSDKTransactionID;
        if (i3 != 0) {
            parcel.writeInt(getsdktransactionid.getSDKReferenceNumber());
        } else {
            parcel.writeInt(getsdktransactionid.getSDKReferenceNumber());
            throw null;
        }
    }

    public getSDKTransactionID(Parcel parcel) {
        try {
            this.getSDKTransactionID = atd.h.getSDKTransactionID.getSDKReferenceNumber(parcel.readInt());
        } catch (atd.ac.getSDKAppID e) {
            l0.n(e.getMessage(), e);
            throw null;
        }
    }
}
