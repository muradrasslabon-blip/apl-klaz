package atd.av;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.room.coroutines.f;
import atd.bb.ChallengeResultCompleted;
import atd.d.getAdditionalDetails;
import atd.e.ChallengeResult;
import com.adyen.threeds2.R;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getDeviceData extends View {
    private static int AuthenticationRequestParameters = 0;
    private static int BuildConfig = 1;
    private static int ChallengeResult = 1;
    private static int ChallengeResultCancelled;
    private static final EnumC0003getDeviceData getSDKAppID = EnumC0003getDeviceData.HORIZONTAL;
    private int getDeviceData;
    private int getSDKReferenceNumber;
    private EnumC0003getDeviceData getSDKTransactionID;

    /* JADX INFO: renamed from: atd.av.getDeviceData$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] getDeviceData;
        private static int getSDKAppID = 1;
        private static int getSDKReferenceNumber;

        static {
            int[] iArr = new int[EnumC0003getDeviceData.values().length];
            getDeviceData = iArr;
            try {
                iArr[EnumC0003getDeviceData.HORIZONTAL.ordinal()] = 1;
                int i = getSDKReferenceNumber;
                getSDKAppID = ((i ^ FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) + ((i & FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
            } catch (NoSuchFieldError unused) {
            }
            try {
                getDeviceData[EnumC0003getDeviceData.VERTICAL.ordinal()] = 2;
                int i2 = getSDKAppID;
                getSDKReferenceNumber = ((i2 & 35) + (i2 | 35)) % UserVerificationMethods.USER_VERIFY_PATTERN;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: atd.av.getDeviceData$getDeviceData, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class EnumC0003getDeviceData {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static final /* synthetic */ EnumC0003getDeviceData[] $VALUES;
        private static char AuthenticationRequestParameters;
        private static int BuildConfig;
        private static int ChallengeResult;
        public static final EnumC0003getDeviceData HORIZONTAL;
        public static final EnumC0003getDeviceData VERTICAL;
        private static char getDeviceData;
        private static char getSDKAppID;
        private static int getSDKEphemeralPublicKey;
        private static int getSDKReferenceNumber;
        private static char getSDKTransactionID;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0030). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$c(int r6, int r7, byte r8) {
            /*
                int r7 = r7 * 4
                int r0 = 1 - r7
                byte[] r1 = atd.av.getDeviceData.EnumC0003getDeviceData.$$a
                int r8 = r8 + 4
                int r6 = r6 * 3
                int r6 = 69 - r6
                byte[] r0 = new byte[r0]
                r2 = 0
                int r7 = 0 - r7
                if (r1 != 0) goto L18
                r3 = r1
                r4 = r2
                r1 = r8
                r8 = r7
                goto L30
            L18:
                r3 = r2
            L19:
                byte r4 = (byte) r6
                r0[r3] = r4
                int r8 = r8 + 1
                if (r3 != r7) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L26:
                r4 = r1[r8]
                int r3 = r3 + 1
                r5 = r8
                r8 = r6
                r6 = r4
                r4 = r3
                r3 = r1
                r1 = r5
            L30:
                int r6 = -r6
                int r6 = r6 + r8
                r8 = r1
                r1 = r3
                r3 = r4
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: atd.av.getDeviceData.EnumC0003getDeviceData.$$c(int, int, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            getSDKEphemeralPublicKey = 0;
            BuildConfig = 1;
            getSDKReferenceNumber = 0;
            ChallengeResult = 1;
            getSDKAppID();
            Object[] objArr = new Object[1];
            a("愗值⒳\ud9f5袨庾\ue316Ⲍ쇊堨", 10 - (Process.myPid() >> 22), objArr);
            HORIZONTAL = new EnumC0003getDeviceData(((String) objArr[0]).intern(), 0);
            Object[] objArr2 = new Object[1];
            a("㴱脪ꢊ鱤⭛䗽쇊堨", Color.alpha(0) + 8, objArr2);
            VERTICAL = new EnumC0003getDeviceData(((String) objArr2[0]).intern(), 1);
            $VALUES = getDeviceData();
            int i = getSDKEphemeralPublicKey + FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION;
            BuildConfig = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 == 0) {
                int i2 = 23 / 0;
            }
        }

        private EnumC0003getDeviceData(String str, int i) {
        }

        private static void a(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            int i2;
            int i3;
            int i4;
            Object obj = null;
            int i5 = 2;
            if (str != null) {
                int i6 = $11 + 85;
                $10 = i6 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i6 % 2 != 0) {
                    str.toCharArray();
                    throw null;
                }
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            ChallengeResultCompleted challengeResultCompleted = new ChallengeResultCompleted();
            char[] cArr2 = new char[cArr.length];
            int i7 = 0;
            challengeResultCompleted.getDeviceData = 0;
            char[] cArr3 = new char[2];
            while (true) {
                int i8 = challengeResultCompleted.getDeviceData;
                if (i8 >= cArr.length) {
                    objArr[0] = new String(cArr2, 0, i);
                    return;
                }
                $11 = ($10 + 25) % UserVerificationMethods.USER_VERIFY_PATTERN;
                cArr3[i7] = cArr[i8];
                char c = 1;
                cArr3[1] = cArr[i8 + 1];
                int i9 = 58224;
                int i10 = i7;
                while (i10 < 16) {
                    $10 = ($11 + 61) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    char c2 = cArr3[c];
                    char c3 = cArr3[i7];
                    char c4 = c;
                    int i11 = (c3 + i9) ^ ((c3 << 4) + ((char) (((long) getDeviceData) ^ 5320350835299930193L)));
                    int i12 = c3 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(getSDKAppID);
                        objArr2[i5] = Integer.valueOf(i12);
                        objArr2[c4] = Integer.valueOf(i11);
                        objArr2[i7] = Integer.valueOf(c2);
                        Object sDKTransactionID = ChallengeResult.getSDKTransactionID(906025703);
                        Class cls = Integer.TYPE;
                        if (sDKTransactionID == null) {
                            int i13 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 2827;
                            char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(0L));
                            int size = View.MeasureSpec.getSize(i7) + 27;
                            i4 = 906025703;
                            byte b = (byte) ($$b & 5);
                            i2 = i5;
                            byte b2 = (byte) (b - 1);
                            i3 = i7;
                            sDKTransactionID = ChallengeResult.getDeviceData(i13, packedPositionChild, size, -362226441, false, $$c(b, b2, (byte) (b2 - 1)), new Class[]{cls, cls, cls, cls});
                        } else {
                            i2 = i5;
                            i3 = i7;
                            i4 = 906025703;
                        }
                        char cCharValue = ((Character) ((Method) sDKTransactionID).invoke(obj, objArr2)).charValue();
                        cArr3[c4] = cCharValue;
                        char c5 = cArr3[i3];
                        int i14 = (cCharValue + i9) ^ ((cCharValue << 4) + ((char) (((long) AuthenticationRequestParameters) ^ 5320350835299930193L)));
                        int i15 = cCharValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(getSDKTransactionID);
                        objArr3[i2] = Integer.valueOf(i15);
                        objArr3[c4] = Integer.valueOf(i14);
                        objArr3[i3] = Integer.valueOf(c5);
                        Object sDKTransactionID2 = ChallengeResult.getSDKTransactionID(i4);
                        if (sDKTransactionID2 == null) {
                            int i16 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 2827;
                            int i17 = i3;
                            char cArgb = (char) Color.argb(i17, i17, i17, i17);
                            int i18 = 27 - (TypedValue.complexToFloat(i17) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFloat(i17) == BitmapDescriptorFactory.HUE_RED ? 0 : -1));
                            byte b3 = (byte) ($$b & 5);
                            byte b4 = (byte) (b3 - 1);
                            sDKTransactionID2 = ChallengeResult.getDeviceData(i16, cArgb, i18, -362226441, false, $$c(b3, b4, (byte) (b4 - 1)), new Class[]{cls, cls, cls, cls});
                        }
                        cArr3[0] = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
                        i9 -= 40503;
                        i10++;
                        c = c4;
                        i5 = i2;
                        obj = null;
                        i7 = 0;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }
                int i19 = i5;
                char c6 = c;
                int i20 = challengeResultCompleted.getDeviceData;
                cArr2[i20] = cArr3[0];
                cArr2[i20 + 1] = cArr3[c6];
                Object[] objArr4 = new Object[i19];
                objArr4[c6] = challengeResultCompleted;
                objArr4[0] = challengeResultCompleted;
                Object sDKTransactionID3 = ChallengeResult.getSDKTransactionID(-1859796622);
                if (sDKTransactionID3 == null) {
                    sDKTransactionID3 = ChallengeResult.getDeviceData(3156 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) (25798 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), TextUtils.lastIndexOf("", '0', 0, 0) + 28, 1296942946, false, $$c(0, 0, (byte) -1), new Class[]{Object.class, Object.class});
                }
                ((Method) sDKTransactionID3).invoke(null, objArr4);
                i5 = i19;
                obj = null;
                i7 = 0;
            }
        }

        private static /* synthetic */ EnumC0003getDeviceData[] getDeviceData() {
            int i = (getSDKReferenceNumber + 55) % UserVerificationMethods.USER_VERIFY_PATTERN;
            ChallengeResult = i;
            EnumC0003getDeviceData[] enumC0003getDeviceDataArr = {HORIZONTAL, VERTICAL};
            getSDKReferenceNumber = (i + 37) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return enumC0003getDeviceDataArr;
        }

        public static void getSDKAppID() {
            AuthenticationRequestParameters = (char) 37174;
            getSDKTransactionID = (char) 4131;
            getDeviceData = (char) 22331;
            getSDKAppID = (char) 24650;
        }

        public static void init$0() {
            $$a = new byte[]{36, 103, 52, 113};
            $$b = 219;
        }

        public static EnumC0003getDeviceData valueOf(String str) {
            int i = getSDKReferenceNumber + 39;
            ChallengeResult = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 != 0) {
                return (EnumC0003getDeviceData) Enum.valueOf(EnumC0003getDeviceData.class, str);
            }
            Enum.valueOf(EnumC0003getDeviceData.class, str);
            throw null;
        }

        public static EnumC0003getDeviceData[] values() {
            getSDKReferenceNumber = (ChallengeResult + 45) % UserVerificationMethods.USER_VERIFY_PATTERN;
            EnumC0003getDeviceData[] enumC0003getDeviceDataArr = (EnumC0003getDeviceData[]) $VALUES.clone();
            getSDKReferenceNumber = (ChallengeResult + 13) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return enumC0003getDeviceDataArr;
        }
    }

    static {
        int i = BuildConfig;
        int i2 = ((i & (-64)) | ((~i) & 63)) + ((i & 63) << 1);
        ChallengeResultCancelled = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 != 0) {
            int i3 = 36 / 0;
        }
    }

    public getDeviceData(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.DividerView, i, 0);
        try {
            int deviceData = getAdditionalDetails.getDeviceData();
            int deviceData2 = getAdditionalDetails.getDeviceData();
            getDeviceData(getAdditionalDetails.getDeviceData(), deviceData, new Object[]{this, typedArrayObtainStyledAttributes}, getAdditionalDetails.getDeviceData(), deviceData2, -1896188337, 1896188338);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private static /* synthetic */ Object AuthenticationRequestParameters(Object[] objArr) {
        int dimension;
        getDeviceData getdevicedata = (getDeviceData) objArr[0];
        int i = AuthenticationRequestParameters;
        int i2 = i & 35;
        int i3 = (i ^ 35) | i2;
        int i4 = ((i2 | i3) << 1) - (i3 ^ i2);
        ChallengeResult = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i5 = i4 % 2;
        Resources resources = getdevicedata.getContext().getResources();
        if (i5 == 0) {
            dimension = (int) resources.getDimension(R.dimen.a3ds2_divider_thickness);
            int i6 = 36 / 0;
        } else {
            dimension = (int) resources.getDimension(R.dimen.a3ds2_divider_thickness);
        }
        int i7 = AuthenticationRequestParameters;
        ChallengeResult = ((i7 ^ 3) + ((i7 & 3) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return Integer.valueOf(dimension);
    }

    public static /* synthetic */ Object getDeviceData(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = (~((~i5) | i6)) | (~(i5 | i2));
        int i8 = ~i6;
        int i9 = (~(i8 | i2)) | i5;
        int i10 = (~(i2 | i6)) | (~(i8 | (~i2))) | i5;
        int i11 = ((-1946157056) * i3) + (1335885824 * i) + ((-1423441920) * i4) + ((-723770934) * i10) + ((-1447541868) * i9) + (723770934 * i7) + (24099949 * i5) + (((-699670985) * i6) - 818937856);
        int iC = f.c(i3, -1840598144, ((-737137436) * i) + i6 + i5 + i4);
        int i12 = i * (-1820396076);
        int i13 = i3 * 1320834432;
        int iE = f.e(iC, -447283200, i13 + i12 + (i4 * 1252407325) + (i10 * 994) + (i9 * 1988) + (i7 * (-994)) + (i5 * 1252405337) + (i6 * 1252406331) + 1981669868, 1511325696, ((-1593638912) * iC) + i11);
        if (iE != 1) {
            return iE != 2 ? iE != 3 ? iE != 4 ? getDeviceData(objArr) : getSDKReferenceNumber(objArr) : getSDKTransactionID(objArr) : AuthenticationRequestParameters(objArr);
        }
        getDeviceData getdevicedata = (getDeviceData) objArr[0];
        TypedArray typedArray = (TypedArray) objArr[1];
        ChallengeResult = (AuthenticationRequestParameters + 29) % UserVerificationMethods.USER_VERIFY_PATTERN;
        getdevicedata.setColor(typedArray.getColor(R.styleable.DividerView_dividerColor, ((Integer) getDeviceData(getAdditionalDetails.getDeviceData(), getAdditionalDetails.getDeviceData(), new Object[]{getdevicedata}, getAdditionalDetails.getDeviceData(), getAdditionalDetails.getDeviceData(), -341428137, 341428137)).intValue()));
        getdevicedata.setThickness((int) typedArray.getDimension(R.styleable.DividerView_dividerThickness, ((Integer) getDeviceData(getAdditionalDetails.getDeviceData(), getAdditionalDetails.getDeviceData(), new Object[]{getdevicedata}, getAdditionalDetails.getDeviceData(), getAdditionalDetails.getDeviceData(), -1414514077, 1414514079)).intValue()));
        getdevicedata.setOrientation(EnumC0003getDeviceData.values()[typedArray.getInteger(R.styleable.DividerView_dividerOrientation, getSDKAppID.ordinal())]);
        int i14 = ChallengeResult;
        AuthenticationRequestParameters = ((i14 ^ 27) + ((i14 & 27) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object getSDKReferenceNumber(java.lang.Object[] r8) {
        /*
            r0 = 0
            r1 = r8[r0]
            atd.av.getDeviceData r1 = (atd.av.getDeviceData) r1
            r2 = 1
            r3 = r8[r2]
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r4 = 2
            r8 = r8[r4]
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            int r5 = atd.av.getDeviceData.ChallengeResult
            int r5 = r5 + 107
            int r5 = r5 % 128
            atd.av.getDeviceData.AuthenticationRequestParameters = r5
            int r5 = r1.getSuggestedMinimumWidth()
            int r3 = android.view.View.getDefaultSize(r5, r3)
            int r5 = r1.getSuggestedMinimumHeight()
            int r8 = android.view.View.getDefaultSize(r5, r8)
            int r5 = r1.getSDKReferenceNumber
            if (r5 <= 0) goto L7d
            int r5 = atd.av.getDeviceData.AuthenticationRequestParameters
            r6 = r5 & 23
            r5 = r5 | 23
            int r5 = -r5
            int r5 = -r5
            r7 = r6 ^ r5
            r5 = r5 & r6
            int r5 = r5 << r2
            int r7 = r7 + r5
            int r5 = r7 % 128
            atd.av.getDeviceData.ChallengeResult = r5
            int r7 = r7 % r4
            if (r7 != 0) goto L59
            int[] r5 = atd.av.getDeviceData.AnonymousClass4.getDeviceData
            atd.av.getDeviceData$getDeviceData r6 = r1.getSDKTransactionID
            int r6 = r6.ordinal()
            r5 = r5[r6]
            r6 = 86
            int r6 = r6 / r0
            if (r5 == r2) goto L7b
            if (r5 == r4) goto L68
            goto L7d
        L59:
            int[] r0 = atd.av.getDeviceData.AnonymousClass4.getDeviceData
            atd.av.getDeviceData$getDeviceData r5 = r1.getSDKTransactionID
            int r5 = r5.ordinal()
            r0 = r0[r5]
            if (r0 == r2) goto L7b
            if (r0 == r4) goto L68
            goto L7d
        L68:
            int r3 = r1.getSDKReferenceNumber
            int r0 = atd.av.getDeviceData.ChallengeResult
            r5 = r0 ^ 82
            r0 = r0 & 82
            int r0 = r0 << r2
            int r5 = r5 + r0
            r0 = r5 ^ (-1)
            int r0 = (-2) - r0
            int r0 = r0 % 128
            atd.av.getDeviceData.AuthenticationRequestParameters = r0
            goto L7d
        L7b:
            int r8 = r1.getSDKReferenceNumber
        L7d:
            r1.setMeasuredDimension(r3, r8)
            int r8 = atd.av.getDeviceData.AuthenticationRequestParameters
            r0 = r8 ^ 67
            r1 = r8 & 67
            r0 = r0 | r1
            int r0 = r0 << r2
            r1 = r8 & (-68)
            int r8 = ~r8
            r8 = r8 & 67
            r8 = r8 | r1
            int r0 = r0 - r8
            int r8 = r0 % 128
            atd.av.getDeviceData.ChallengeResult = r8
            int r0 = r0 % r4
            r8 = 0
            if (r0 == 0) goto L98
            return r8
        L98:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.av.getDeviceData.getSDKReferenceNumber(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object getSDKTransactionID(Object[] objArr) {
        getDeviceData getdevicedata = (getDeviceData) objArr[0];
        int i = AuthenticationRequestParameters;
        int i2 = (i & 45) + (i | 45);
        ChallengeResult = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i3 = i2 % 2;
        EnumC0003getDeviceData enumC0003getDeviceData = getdevicedata.getSDKTransactionID;
        if (i3 != 0) {
            return enumC0003getDeviceData;
        }
        throw null;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Object[] objArr = {this, Integer.valueOf(i), Integer.valueOf(i2)};
        getDeviceData(getAdditionalDetails.getDeviceData(), getAdditionalDetails.getDeviceData(), objArr, getAdditionalDetails.getDeviceData(), getAdditionalDetails.getDeviceData(), 628396204, -628396200);
    }

    public final void setColor(int i) {
        int i2 = AuthenticationRequestParameters;
        int i3 = (i2 & 38) + (i2 | 38);
        ChallengeResult = ((i3 ^ (-1)) + (i3 << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        this.getDeviceData = i;
        setBackgroundColor(i);
        int i4 = AuthenticationRequestParameters + 51;
        ChallengeResult = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setOrientation(EnumC0003getDeviceData enumC0003getDeviceData) {
        int i = ChallengeResult;
        int i2 = (i ^ 15) + ((i & 15) << 1);
        AuthenticationRequestParameters = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            this.getSDKTransactionID = enumC0003getDeviceData;
        } else {
            this.getSDKTransactionID = enumC0003getDeviceData;
            throw null;
        }
    }

    public final void setThickness(int i) {
        int i2 = ChallengeResult;
        int iD = f.d(((i2 ^ 37) | (i2 & 37)) << 1, ~(-(((~i2) & 37) | (i2 & (-38)))), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
        AuthenticationRequestParameters = iD;
        this.getSDKReferenceNumber = i;
        int i3 = iD + 43;
        ChallengeResult = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public getDeviceData(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public getDeviceData(Context context) {
        this(context, null);
    }

    private void AuthenticationRequestParameters(TypedArray typedArray) {
        int deviceData = getAdditionalDetails.getDeviceData();
        int deviceData2 = getAdditionalDetails.getDeviceData();
        getDeviceData(getAdditionalDetails.getDeviceData(), deviceData, new Object[]{this, typedArray}, getAdditionalDetails.getDeviceData(), deviceData2, -1896188337, 1896188338);
    }

    private int AuthenticationRequestParameters() {
        int deviceData = getAdditionalDetails.getDeviceData();
        int deviceData2 = getAdditionalDetails.getDeviceData();
        return ((Integer) getDeviceData(getAdditionalDetails.getDeviceData(), deviceData, new Object[]{this}, getAdditionalDetails.getDeviceData(), deviceData2, -341428137, 341428137)).intValue();
    }

    private int getSDKReferenceNumber() {
        int deviceData = getAdditionalDetails.getDeviceData();
        int deviceData2 = getAdditionalDetails.getDeviceData();
        return ((Integer) getDeviceData(getAdditionalDetails.getDeviceData(), deviceData, new Object[]{this}, getAdditionalDetails.getDeviceData(), deviceData2, -1414514077, 1414514079)).intValue();
    }

    private static /* synthetic */ Object getDeviceData(Object[] objArr) {
        getDeviceData getdevicedata = (getDeviceData) objArr[0];
        TypedValue typedValue = new TypedValue();
        getdevicedata.getContext().getTheme().resolveAttribute(android.R.attr.textColorSecondary, typedValue, true);
        int i = typedValue.data;
        int i2 = ChallengeResult + 45;
        AuthenticationRequestParameters = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            return Integer.valueOf(i);
        }
        throw null;
    }

    public final EnumC0003getDeviceData getDeviceData() {
        int deviceData = getAdditionalDetails.getDeviceData();
        int deviceData2 = getAdditionalDetails.getDeviceData();
        return (EnumC0003getDeviceData) getDeviceData(getAdditionalDetails.getDeviceData(), deviceData, new Object[]{this}, getAdditionalDetails.getDeviceData(), deviceData2, -240153089, 240153092);
    }
}
