package com.adyen.threeds2.internal.deviceinfo.parameter;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.camera.camera2.adapter.b0;
import androidx.compose.material.c;
import androidx.room.coroutines.f;
import atd.as.getSDKEphemeralPublicKey;
import atd.bb.ChallengeResultKt;
import atd.bb.getMessageVersion;
import atd.c.getTransactionStatus;
import atd.e.ChallengeResult;
import atd.w.getTransactionID;
import atd.z.getSDKAppID;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import io.ktor.http.g0;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import kotlin.enums.a;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface DeviceParameterResult {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Failure implements DeviceParameterResult {
        private static int AuthenticationRequestParameters = 0;
        private static int getDeviceData = 1;
        private final Reason reason;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        public static final class Reason {
            private static final byte[] $$a = null;
            private static final int $$b = 0;
            private static int $10;
            private static int $11;
            private static final /* synthetic */ a $ENTRIES;
            private static final /* synthetic */ Reason[] $VALUES;
            private static int AuthenticationRequestParameters;
            private static int ChallengeResultCancelled;
            public static final Reason MISSING_PERMISSION;
            public static final Reason NULL_OR_BLANK;
            public static final Reason RESTRICTED;
            public static final Reason UNSUPPORTED_OR_DEPRECATED;
            private static int getDeviceData;
            private static int getSDKAppID;
            private static char[] getSDKReferenceNumber;
            private static char getSDKTransactionID;
            private final String code;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static java.lang.String $$c(byte r6, int r7, byte r8) {
                /*
                    int r6 = r6 + 65
                    byte[] r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.$$a
                    int r7 = r7 * 3
                    int r7 = 4 - r7
                    int r8 = r8 * 3
                    int r8 = r8 + 1
                    byte[] r1 = new byte[r8]
                    r2 = 0
                    if (r0 != 0) goto L16
                    r3 = r0
                    r4 = r2
                    r0 = r7
                    r7 = r8
                    goto L2c
                L16:
                    r3 = r2
                L17:
                    byte r4 = (byte) r6
                    r1[r3] = r4
                    int r3 = r3 + 1
                    if (r3 != r8) goto L24
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r1, r2)
                    return r6
                L24:
                    r4 = r0[r7]
                    r5 = r7
                    r7 = r6
                    r6 = r4
                    r4 = r3
                    r3 = r0
                    r0 = r5
                L2c:
                    int r6 = -r6
                    int r6 = r6 + r7
                    int r7 = r0 + 1
                    r0 = r3
                    r3 = r4
                    goto L17
                */
                throw new UnsupportedOperationException("Method not decompiled: com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Failure.Reason.$$c(byte, int, byte):java.lang.String");
            }

            private static final /* synthetic */ Reason[] $values() {
                int i = (AuthenticationRequestParameters + 27) % UserVerificationMethods.USER_VERIFY_PATTERN;
                getSDKAppID = i;
                Reason[] reasonArr = {RESTRICTED, UNSUPPORTED_OR_DEPRECATED, MISSING_PERMISSION, NULL_OR_BLANK};
                int i2 = i + 65;
                AuthenticationRequestParameters = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i2 % 2 == 0) {
                    int i3 = 11 / 0;
                }
                return reasonArr;
            }

            static {
                init$0();
                $10 = 0;
                $11 = 1;
                getDeviceData = 0;
                ChallengeResultCancelled = 1;
                getSDKAppID = 0;
                AuthenticationRequestParameters = 1;
                getSDKReferenceNumber();
                Object[] objArr = new Object[1];
                a("\u000f\u0012\u0014\u0012\u0010\t\u0014\u0011\u0010\u0002", 10 - TextUtils.getOffsetBefore("", 0), (byte) (View.resolveSize(0, 0) + 60), objArr);
                String strIntern = ((String) objArr[0]).intern();
                Object[] objArr2 = new Object[1];
                a("\u000f\u0012\u0004\u0000", 5 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (byte) (48 - Color.red(0)), objArr2);
                RESTRICTED = new Reason(strIntern, 0, ((String) objArr2[0]).intern());
                Object[] objArr3 = new Object[1];
                a("\u0011\u000b\u0015\u0012㘓㘓\u000e\u0010\u0010\u0012\u0003\u000b\u000e\u0010\u000b\u0003\u000f\u0002\u000f\u0012\u0017\u0016\u0010\u0012㘧", 25 - View.MeasureSpec.getSize(0), (byte) (ExpandableListView.getPackedPositionType(0L) + 73), objArr3);
                String strIntern2 = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                a("\u000f\u0012\u0000\r", 4 - Drawable.resolveOpacity(0, 0), (byte) (123 - View.resolveSize(0, 0)), objArr4);
                UNSUPPORTED_OR_DEPRECATED = new Reason(strIntern2, 1, ((String) objArr4[0]).intern());
                Object[] objArr5 = new Object[1];
                a("\u0015\t㙄㙄\u0007\u000b\n\u000e\u0002\u000f\u0018\u0004\b\u0015\u0015\b\f\r", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 19, (byte) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 123), objArr5);
                String strIntern3 = ((String) objArr5[0]).intern();
                Object[] objArr6 = new Object[1];
                a("\u000f\u0012\u0004\u0003", TextUtils.indexOf((CharSequence) "", '0', 0) + 5, (byte) (68 - (AudioTrack.getMaxVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMaxVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1))), objArr6);
                MISSING_PERMISSION = new Reason(strIntern3, 2, ((String) objArr6[0]).intern());
                Object[] objArr7 = new Object[1];
                a("\u000b\u0011㘔㘔\u000e\f\u0012\u000e\u0000\n\u0016\u000b㘏", ImageFormat.getBitsPerPixel(0) + 14, (byte) (KeyEvent.normalizeMetaState(0) + 62), objArr7);
                String strIntern4 = ((String) objArr7[0]).intern();
                Object[] objArr8 = new Object[1];
                a("\u000f\u0012\u0004\b", Color.blue(0) + 4, (byte) (ExpandableListView.getPackedPositionType(0L) + 13), objArr8);
                NULL_OR_BLANK = new Reason(strIntern4, 3, ((String) objArr8[0]).intern());
                Reason[] reasonArr$values = $values();
                $VALUES = reasonArr$values;
                $ENTRIES = g0.d(reasonArr$values);
                getDeviceData = (ChallengeResultCancelled + 47) % UserVerificationMethods.USER_VERIFY_PATTERN;
            }

            private Reason(String str, int i, String str2) {
                this.code = str2;
            }

            private static void a(String str, int i, byte b, Object[] objArr) throws Throwable {
                char[] charArray;
                double d;
                int i2;
                int i3;
                char c;
                char c2;
                int i4;
                if (str != null) {
                    int i5 = $11 + 59;
                    $10 = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
                    if (i5 % 2 != 0) {
                        str.toCharArray();
                        throw null;
                    }
                    charArray = str.toCharArray();
                } else {
                    charArray = str;
                }
                char[] cArr = charArray;
                ChallengeResultKt challengeResultKt = new ChallengeResultKt();
                char[] cArr2 = getSDKReferenceNumber;
                Class cls = Integer.TYPE;
                if (cArr2 != null) {
                    int length = cArr2.length;
                    char[] cArr3 = new char[length];
                    d = 0.0d;
                    for (int i6 = 0; i6 < length; i6++) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(cArr2[i6])};
                            Object sDKTransactionID = ChallengeResult.getSDKTransactionID(-317146529);
                            if (sDKTransactionID == null) {
                                sDKTransactionID = ChallengeResult.getDeviceData(2157 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), 36 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 829471823, false, $$c((byte) 0, 0, (byte) 0), new Class[]{cls});
                            }
                            cArr3[i6] = ((Character) ((Method) sDKTransactionID).invoke(null, objArr2)).charValue();
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause == null) {
                                throw th;
                            }
                            throw cause;
                        }
                    }
                    cArr2 = cArr3;
                } else {
                    d = 0.0d;
                }
                Object[] objArr3 = {Integer.valueOf(getSDKTransactionID)};
                Object sDKTransactionID2 = ChallengeResult.getSDKTransactionID(-317146529);
                int i7 = 1;
                if (sDKTransactionID2 == null) {
                    sDKTransactionID2 = ChallengeResult.getDeviceData(2158 - TextUtils.indexOf("", ""), (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 36, 829471823, false, $$c((byte) 0, 0, (byte) 0), new Class[]{cls});
                }
                char cCharValue = ((Character) ((Method) sDKTransactionID2).invoke(null, objArr3)).charValue();
                char[] cArr4 = new char[i];
                if (i % 2 != 0) {
                    $11 = ($10 + 81) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    i2 = i - 1;
                    cArr4[i2] = (char) (cArr[i2] - b);
                } else {
                    i2 = i;
                }
                if (i2 > 1) {
                    challengeResultKt.getSDKReferenceNumber = 0;
                    while (true) {
                        int i8 = challengeResultKt.getSDKReferenceNumber;
                        if (i8 >= i2) {
                            break;
                        }
                        char c3 = cArr[i8];
                        challengeResultKt.getDeviceData = c3;
                        char c4 = cArr[i8 + 1];
                        challengeResultKt.getSDKAppID = c4;
                        if (c3 == c4) {
                            int i9 = $11 + 53;
                            i3 = i7;
                            $10 = i9 % UserVerificationMethods.USER_VERIFY_PATTERN;
                            if (i9 % 2 != 0) {
                                cArr4[i8] = (char) (c3 + b);
                                cArr4[i8 << 1] = (char) (c4 - b);
                            } else {
                                cArr4[i8] = (char) (c3 - b);
                                cArr4[i8 + 1] = (char) (c4 - b);
                            }
                        } else {
                            i3 = i7;
                            Object[] objArr4 = new Object[13];
                            objArr4[12] = challengeResultKt;
                            objArr4[11] = Integer.valueOf(cCharValue);
                            objArr4[10] = challengeResultKt;
                            objArr4[9] = challengeResultKt;
                            objArr4[8] = Integer.valueOf(cCharValue);
                            objArr4[7] = challengeResultKt;
                            objArr4[6] = challengeResultKt;
                            objArr4[5] = Integer.valueOf(cCharValue);
                            objArr4[4] = challengeResultKt;
                            objArr4[3] = challengeResultKt;
                            objArr4[2] = Integer.valueOf(cCharValue);
                            objArr4[i3] = challengeResultKt;
                            objArr4[0] = challengeResultKt;
                            Object sDKTransactionID3 = ChallengeResult.getSDKTransactionID(835518319);
                            if (sDKTransactionID3 == null) {
                                c = '\n';
                                int iResolveSize = View.resolveSize(0, 0) + 1258;
                                c2 = '\t';
                                char size = (char) (34414 - View.MeasureSpec.getSize(0));
                                int trimmedLength = TextUtils.getTrimmedLength("") + 41;
                                String str$$c = $$c((byte) 2, 0, (byte) 0);
                                Class cls2 = Integer.TYPE;
                                sDKTransactionID3 = ChallengeResult.getDeviceData(iResolveSize, size, trimmedLength, -307955329, false, str$$c, new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                            } else {
                                c = '\n';
                                c2 = '\t';
                            }
                            int iIntValue = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                            int i10 = challengeResultKt.ChallengeResultCancelled;
                            if (iIntValue == i10) {
                                Object[] objArr5 = new Object[11];
                                objArr5[c] = challengeResultKt;
                                objArr5[c2] = Integer.valueOf(cCharValue);
                                objArr5[8] = challengeResultKt;
                                objArr5[7] = Integer.valueOf(cCharValue);
                                objArr5[6] = Integer.valueOf(cCharValue);
                                objArr5[5] = challengeResultKt;
                                objArr5[4] = challengeResultKt;
                                objArr5[3] = Integer.valueOf(cCharValue);
                                objArr5[2] = Integer.valueOf(cCharValue);
                                objArr5[i3] = challengeResultKt;
                                objArr5[0] = challengeResultKt;
                                Object sDKTransactionID4 = ChallengeResult.getSDKTransactionID(-758961112);
                                if (sDKTransactionID4 == null) {
                                    int i11 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == d ? 0 : -1)) + 2223;
                                    char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0') + 53071);
                                    int iAxisFromString = MotionEvent.axisFromString("") + 22;
                                    String str$$c2 = $$c((byte) 57, 0, (byte) 0);
                                    Class cls3 = Integer.TYPE;
                                    sDKTransactionID4 = ChallengeResult.getDeviceData(i11, cLastIndexOf, iAxisFromString, 246098488, false, str$$c2, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                                }
                                int iIntValue2 = ((Integer) ((Method) sDKTransactionID4).invoke(null, objArr5)).intValue();
                                int i12 = (challengeResultKt.getSDKTransactionID * cCharValue) + challengeResultKt.ChallengeResultCancelled;
                                int i13 = challengeResultKt.getSDKReferenceNumber;
                                cArr4[i13] = cArr2[iIntValue2];
                                cArr4[i13 + 1] = cArr2[i12];
                            } else {
                                int i14 = challengeResultKt.AuthenticationRequestParameters;
                                int i15 = challengeResultKt.getSDKTransactionID;
                                int i16 = challengeResultKt.getMessageVersion;
                                if (i14 == i15) {
                                    i4 = i3;
                                    int iD = c.D(i16, cCharValue, i4, cCharValue);
                                    challengeResultKt.getMessageVersion = iD;
                                    int iD2 = c.D(i10, cCharValue, i4, cCharValue);
                                    challengeResultKt.ChallengeResultCancelled = iD2;
                                    int i17 = (i15 * cCharValue) + iD2;
                                    int i18 = challengeResultKt.getSDKReferenceNumber;
                                    cArr4[i18] = cArr2[(i14 * cCharValue) + iD];
                                    cArr4[i18 + i4] = cArr2[i17];
                                } else {
                                    i4 = i3;
                                    int i19 = (i14 * cCharValue) + i10;
                                    int i20 = challengeResultKt.getSDKReferenceNumber;
                                    cArr4[i20] = cArr2[i19];
                                    cArr4[i20 + i4] = cArr2[(i15 * cCharValue) + i16];
                                }
                                challengeResultKt.getSDKReferenceNumber += 2;
                                $10 = ($11 + 125) % UserVerificationMethods.USER_VERIFY_PATTERN;
                                i7 = i4;
                            }
                        }
                        i4 = i3;
                        challengeResultKt.getSDKReferenceNumber += 2;
                        $10 = ($11 + 125) % UserVerificationMethods.USER_VERIFY_PATTERN;
                        i7 = i4;
                    }
                }
                int i21 = 0;
                while (i21 < i) {
                    int i22 = $10 + 27;
                    $11 = i22 % UserVerificationMethods.USER_VERIFY_PATTERN;
                    if (i22 % 2 == 0) {
                        cArr4[i21] = (char) (cArr4[i21] ^ 3250);
                        i21 += 64;
                    } else {
                        cArr4[i21] = (char) (cArr4[i21] ^ 13722);
                        i21++;
                    }
                }
                objArr[0] = new String(cArr4);
            }

            public static a getEntries() {
                int i = AuthenticationRequestParameters;
                a aVar = $ENTRIES;
                int i2 = i + 45;
                getSDKAppID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i2 % 2 == 0) {
                    return aVar;
                }
                throw null;
            }

            public static void getSDKReferenceNumber() {
                getSDKReferenceNumber = new char[]{30870, 30850, 30965, 30966, 30967, 30858, 30863, 30871, 30861, 30962, 30964, 30857, 30856, 30873, 30849, 30866, 30867, 30851, 30864, 30868, 30852, 30855, 30853, 30869, 30859};
                getSDKTransactionID = (char) 19801;
            }

            public static void init$0() {
                $$a = new byte[]{39, 64, -52, -10};
                $$b = 196;
            }

            public static Reason valueOf(String str) {
                AuthenticationRequestParameters = (getSDKAppID + 99) % UserVerificationMethods.USER_VERIFY_PATTERN;
                Reason reason = (Reason) Enum.valueOf(Reason.class, str);
                int i = AuthenticationRequestParameters + 119;
                getSDKAppID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i % 2 != 0) {
                    int i2 = 98 / 0;
                }
                return reason;
            }

            public static Reason[] values() {
                int i = getSDKAppID + 85;
                AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i % 2 != 0) {
                    return (Reason[]) $VALUES.clone();
                }
                throw null;
            }

            public final String getCode() {
                int i = getSDKAppID;
                String str = this.code;
                int i2 = i + 95;
                AuthenticationRequestParameters = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i2 % 2 != 0) {
                    return str;
                }
                throw null;
            }
        }

        public Failure(Reason reason) {
            reason.getClass();
            this.reason = reason;
        }

        public final Reason getReason() {
            int i = getDeviceData;
            Reason reason = this.reason;
            int i2 = ((i & 20) + (i | 20)) - 1;
            AuthenticationRequestParameters = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i2 % 2 != 0) {
                int i3 = 30 / 0;
            }
            return reason;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public interface Success extends DeviceParameterResult {

        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        public static final class BooleanValue implements Success {
            private static int AuthenticationRequestParameters = 0;
            private static int getDeviceData = 1;
            private final boolean value;

            private /* synthetic */ BooleanValue(boolean z) {
                this.value = z;
            }

            /* JADX INFO: renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ BooleanValue m15boximpl(boolean z) {
                BooleanValue booleanValue = new BooleanValue(z);
                int i = AuthenticationRequestParameters;
                int i2 = i & 85;
                int i3 = (i2 - (~(-(-((i ^ 85) | i2))))) - 1;
                getDeviceData = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i3 % 2 != 0) {
                    return booleanValue;
                }
                throw null;
            }

            /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
            public static boolean m16constructorimpl(boolean z) {
                int i = AuthenticationRequestParameters;
                int i2 = i & 117;
                int i3 = -(-((i ^ 117) | i2));
                int i4 = (i2 ^ i3) + ((i3 & i2) << 1);
                int i5 = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
                getDeviceData = i5;
                if (i4 % 2 == 0) {
                    throw null;
                }
                int i6 = i5 & 41;
                int i7 = ((i5 ^ 41) | i6) << 1;
                int i8 = -((i5 | 41) & (~i6));
                AuthenticationRequestParameters = ((i7 & i8) + (i8 | i7)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return z;
            }

            /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
            public static boolean m17equalsimpl(boolean z, Object obj) {
                int i = AuthenticationRequestParameters;
                getDeviceData = ((i & 59) + (i | 59)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (!(obj instanceof BooleanValue)) {
                    int i2 = (i ^ 2) + ((i & 2) << 1);
                    getDeviceData = ((i2 ^ (-1)) + (i2 << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    return false;
                }
                if (z == ((BooleanValue) obj).m21unboximpl()) {
                    int i3 = getDeviceData;
                    int i4 = i3 & 59;
                    int i5 = (i3 | 59) & (~i4);
                    int i6 = -(-(i4 << 1));
                    AuthenticationRequestParameters = (((i5 | i6) << 1) - (i5 ^ i6)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    return true;
                }
                int i7 = AuthenticationRequestParameters;
                int i8 = i7 + 39;
                getDeviceData = i8 % UserVerificationMethods.USER_VERIFY_PATTERN;
                boolean z2 = i8 % 2 == 0;
                int i9 = i7 ^ 85;
                int i10 = (((i7 & 85) | i9) << 1) - i9;
                getDeviceData = i10 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i10 % 2 == 0) {
                    int i11 = 92 / 0;
                }
                return z2;
            }

            /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
            
                r4 = r0 ^ 11;
                r5 = (((r0 & 11) | r4) << 1) - r4;
                com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.BooleanValue.getDeviceData = r5 % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
             */
            /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
            
                if ((r5 % 2) != 0) goto L13;
             */
            /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
            
                r4 = 50 / 0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
            
                return false;
             */
            /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
            
                if (r4 == r5) goto L8;
             */
            /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
            
                if (r4 == r5) goto L8;
             */
            /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
            
                r4 = androidx.room.coroutines.f.d(r0 & 73, ~(r0 | 73), 1, com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN);
                com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.BooleanValue.getDeviceData = r4;
                r5 = r4 & 45;
                com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.BooleanValue.AuthenticationRequestParameters = (r5 + ((r4 ^ 45) | r5)) % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
             */
            /* JADX WARN: Code restructure failed: missing block: B:9:0x0030, code lost:
            
                return true;
             */
            /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public static final boolean m18equalsimpl0(boolean r4, boolean r5) {
                /*
                    int r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.BooleanValue.getDeviceData
                    r1 = r0 & 63
                    r0 = r0 ^ 63
                    r0 = r0 | r1
                    int r1 = r1 + r0
                    int r0 = r1 % 128
                    com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.BooleanValue.AuthenticationRequestParameters = r0
                    int r1 = r1 % 2
                    r2 = 1
                    r3 = 0
                    if (r1 == 0) goto L18
                    r1 = 92
                    int r1 = r1 / r3
                    if (r4 != r5) goto L31
                    goto L1a
                L18:
                    if (r4 != r5) goto L31
                L1a:
                    r4 = r0 & 73
                    r5 = r0 | 73
                    int r5 = ~r5
                    r0 = 128(0x80, float:1.8E-43)
                    int r4 = androidx.room.coroutines.f.d(r4, r5, r2, r0)
                    com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.BooleanValue.getDeviceData = r4
                    r5 = r4 & 45
                    r4 = r4 ^ 45
                    r4 = r4 | r5
                    int r5 = r5 + r4
                    int r5 = r5 % r0
                    com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.BooleanValue.AuthenticationRequestParameters = r5
                    return r2
                L31:
                    r4 = r0 ^ 11
                    r5 = r0 & 11
                    r5 = r5 | r4
                    int r5 = r5 << r2
                    int r5 = r5 - r4
                    int r4 = r5 % 128
                    com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.BooleanValue.getDeviceData = r4
                    int r5 = r5 % 2
                    if (r5 != 0) goto L43
                    r4 = 50
                    int r4 = r4 / r3
                L43:
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.BooleanValue.m18equalsimpl0(boolean, boolean):boolean");
            }

            /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
            public static int m19hashCodeimpl(boolean z) {
                int i = AuthenticationRequestParameters;
                getDeviceData = ((i ^ 21) + ((i & 21) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                int iHashCode = Boolean.hashCode(z);
                int i2 = AuthenticationRequestParameters + 91;
                getDeviceData = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i2 % 2 != 0) {
                    return iHashCode;
                }
                throw null;
            }

            /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
            public static String m20toStringimpl(boolean z) {
                int i = getDeviceData;
                int i2 = i & 47;
                int i3 = ((i | 47) & (~i2)) + (i2 << 1);
                AuthenticationRequestParameters = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i3 % 2 == 0) {
                    return String.valueOf(z);
                }
                String.valueOf(z);
                throw null;
            }

            public final boolean equals(Object obj) {
                int i = getDeviceData;
                int i2 = i ^ 65;
                int i3 = (i & 65) << 1;
                int i4 = (i2 ^ i3) + ((i3 & i2) << 1);
                AuthenticationRequestParameters = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i5 = i4 % 2;
                boolean zM17equalsimpl = m17equalsimpl(this.value, obj);
                if (i5 != 0) {
                    int i6 = 10 / 0;
                }
                return zM17equalsimpl;
            }

            public final boolean getValue() {
                int i = AuthenticationRequestParameters;
                int i2 = ((i & (-78)) | ((~i) & 77)) + ((i & 77) << 1);
                getDeviceData = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i3 = i2 % 2;
                boolean z = this.value;
                if (i3 != 0) {
                    return z;
                }
                throw null;
            }

            public final int hashCode() {
                int i = getDeviceData;
                int i2 = i & 59;
                AuthenticationRequestParameters = f.d((i | 59) & (~i2), ~(i2 << 1), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
                int iM19hashCodeimpl = m19hashCodeimpl(this.value);
                getDeviceData = (AuthenticationRequestParameters + 31) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return iM19hashCodeimpl;
            }

            public final String toString() {
                int i = getDeviceData;
                int i2 = i & 5;
                int i3 = -(-(i | 5));
                int i4 = (i2 ^ i3) + ((i3 & i2) << 1);
                AuthenticationRequestParameters = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i5 = i4 % 2;
                boolean z = this.value;
                if (i5 != 0) {
                    m20toStringimpl(z);
                    throw null;
                }
                String strM20toStringimpl = m20toStringimpl(z);
                int i6 = AuthenticationRequestParameters;
                int i7 = (i6 & (-104)) | ((~i6) & FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT);
                int i8 = (i6 & FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) << 1;
                int i9 = (i7 & i8) + (i8 | i7);
                getDeviceData = i9 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i9 % 2 != 0) {
                    return strM20toStringimpl;
                }
                throw null;
            }

            /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ boolean m21unboximpl() {
                int i = getDeviceData;
                boolean z = this.value;
                AuthenticationRequestParameters = f.d((i | 70) << 1, i ^ 70, 1, UserVerificationMethods.USER_VERIFY_PATTERN);
                return z;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        public static final class DoubleValue implements Success {
            private static int getSDKAppID = 1;
            private static int getSDKReferenceNumber;
            private final double value;

            private /* synthetic */ DoubleValue(double d) {
                this.value = d;
            }

            /* JADX INFO: renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ DoubleValue m22boximpl(double d) {
                DoubleValue doubleValue = new DoubleValue(d);
                int i = getSDKReferenceNumber;
                int i2 = i & 123;
                int i3 = -(-((i ^ 123) | i2));
                int i4 = (i2 ^ i3) + ((i3 & i2) << 1);
                getSDKAppID = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i4 % 2 != 0) {
                    return doubleValue;
                }
                throw null;
            }

            /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
            public static double m23constructorimpl(double d) {
                int i = getSDKReferenceNumber;
                int i2 = (((i | 120) << 1) - (i ^ 120)) - 1;
                getSDKAppID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i2 % 2 != 0) {
                    return d;
                }
                throw null;
            }

            /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
            public static boolean m24equalsimpl(double d, Object obj) {
                int i = getSDKAppID;
                int i2 = i & 85;
                getSDKReferenceNumber = (((~i2) & (i | 85)) + (i2 << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (!(obj instanceof DoubleValue)) {
                    int i3 = i & 105;
                    int i4 = ((i ^ 105) | i3) << 1;
                    int i5 = -((~i3) & (i | 105));
                    int i6 = (i4 & i5) + (i4 | i5);
                    getSDKReferenceNumber = i6 % UserVerificationMethods.USER_VERIFY_PATTERN;
                    boolean z = i6 % 2 != 0;
                    int i7 = i & FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT;
                    getSDKReferenceNumber = f.d(i7, ~((i ^ FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) | i7), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
                    return z;
                }
                if (Double.compare(d, ((DoubleValue) obj).m28unboximpl()) != 0) {
                    int i8 = getSDKReferenceNumber;
                    int i9 = i8 | 73;
                    getSDKAppID = ((i9 << 1) - ((~(i8 & 73)) & i9)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    return false;
                }
                int i10 = getSDKAppID;
                int i11 = (i10 & (-14)) | ((~i10) & 13);
                int i12 = -(-((i10 & 13) << 1));
                getSDKReferenceNumber = ((i11 ^ i12) + ((i12 & i11) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return true;
            }

            /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m25equalsimpl0(double d, double d2) {
                int i = getSDKAppID;
                getSDKReferenceNumber = ((i & 77) + (i | 77)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (Double.compare(d, d2) == 0) {
                    getSDKAppID = (getSDKReferenceNumber + 81) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    return true;
                }
                int i2 = getSDKReferenceNumber;
                getSDKAppID = b0.A(i2 & 66, i2 | 66, -1, UserVerificationMethods.USER_VERIFY_PATTERN);
                return false;
            }

            /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
            public static int m26hashCodeimpl(double d) {
                int i = getSDKAppID;
                getSDKReferenceNumber = f.d((i & (-12)) | ((~i) & 11), ~((i & 11) << 1), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
                int iHashCode = Double.hashCode(d);
                int i2 = getSDKReferenceNumber;
                int i3 = i2 & 119;
                int i4 = ((i2 ^ 119) | i3) << 1;
                int i5 = -((i2 | 119) & (~i3));
                getSDKAppID = ((i4 & i5) + (i5 | i4)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return iHashCode;
            }

            /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
            public static String m27toStringimpl(double d) {
                int i = getSDKAppID;
                int i2 = i + 70;
                getSDKReferenceNumber = ((i2 ^ (-1)) + (i2 << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                boolean z = false;
                if (d % 1.0d == 0.0d) {
                    int i3 = i + 69;
                    getSDKReferenceNumber = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
                    if (i3 % 2 == 0) {
                        z = true;
                    }
                } else {
                    getSDKReferenceNumber = (i + 13) % UserVerificationMethods.USER_VERIFY_PATTERN;
                }
                if (z) {
                    int i4 = getSDKReferenceNumber;
                    getSDKAppID = ((i4 ^ 29) + ((i4 & 29) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    String strValueOf = String.valueOf((int) d);
                    int i5 = getSDKAppID;
                    int i6 = i5 & 99;
                    getSDKReferenceNumber = (i6 + ((i5 ^ 99) | i6)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    return strValueOf;
                }
                String plainString = new BigDecimal(String.valueOf(d)).toPlainString();
                plainString.getClass();
                int i7 = getSDKReferenceNumber;
                int i8 = ((i7 & 6) + (i7 | 6)) - 1;
                getSDKAppID = i8 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i8 % 2 != 0) {
                    return plainString;
                }
                throw null;
            }

            public final boolean equals(Object obj) {
                int i = getSDKAppID;
                getSDKReferenceNumber = (((i | 51) << 1) - (((~i) & 51) | (i & (-52)))) % UserVerificationMethods.USER_VERIFY_PATTERN;
                boolean zM24equalsimpl = m24equalsimpl(this.value, obj);
                int i2 = getSDKReferenceNumber;
                int i3 = (i2 & 52) + (i2 | 52);
                getSDKAppID = ((i3 ^ (-1)) + (i3 << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return zM24equalsimpl;
            }

            public final double getValue() {
                int i = getSDKAppID + 39;
                int i2 = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                getSDKReferenceNumber = i2;
                int i3 = i % 2;
                double d = this.value;
                if (i3 != 0) {
                    throw null;
                }
                int i4 = i2 + 31;
                getSDKAppID = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i4 % 2 == 0) {
                    int i5 = 28 / 0;
                }
                return d;
            }

            public final int hashCode() {
                int i = getSDKReferenceNumber;
                int i2 = (i & FacebookMediationAdapter.ERROR_NULL_CONTEXT) + (i | FacebookMediationAdapter.ERROR_NULL_CONTEXT);
                getSDKAppID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i3 = i2 % 2;
                double d = this.value;
                if (i3 != 0) {
                    return m26hashCodeimpl(d);
                }
                m26hashCodeimpl(d);
                throw null;
            }

            public final String toString() {
                getSDKReferenceNumber = (getSDKAppID + 37) % UserVerificationMethods.USER_VERIFY_PATTERN;
                String strM27toStringimpl = m27toStringimpl(this.value);
                getSDKReferenceNumber = ((-2) - ((getSDKAppID + 112) ^ (-1))) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return strM27toStringimpl;
            }

            /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ double m28unboximpl() {
                int i = getSDKAppID;
                int i2 = (((i & (-110)) | ((~i) & FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD)) + ((i & FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                getSDKReferenceNumber = i2;
                double d = this.value;
                getSDKAppID = ((i2 ^ 37) + ((i2 & 37) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return d;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        public static final class FloatValue implements Success {
            private static int getSDKAppID = 0;
            private static int getSDKTransactionID = 1;
            private final float value;

            private /* synthetic */ FloatValue(float f) {
                this.value = f;
            }

            /* JADX INFO: renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ FloatValue m29boximpl(float f) {
                FloatValue floatValue = new FloatValue(f);
                int i = (-2) - ((getSDKTransactionID + 80) ^ (-1));
                getSDKAppID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i % 2 != 0) {
                    int i2 = 7 / 0;
                }
                return floatValue;
            }

            /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
            public static float m30constructorimpl(float f) {
                int i = getSDKAppID;
                int i2 = ((i & 75) - (~(i | 75))) - 1;
                getSDKTransactionID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i2 % 2 == 0) {
                    int i3 = 49 / 0;
                }
                return f;
            }

            /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
            public static boolean m31equalsimpl(float f, Object obj) {
                int i = (getSDKTransactionID + 75) % UserVerificationMethods.USER_VERIFY_PATTERN;
                getSDKAppID = i;
                if (!(obj instanceof FloatValue)) {
                    int i2 = i + 59;
                    getSDKTransactionID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                    if (i2 % 2 != 0) {
                        return false;
                    }
                    throw null;
                }
                if (Float.compare(f, ((FloatValue) obj).m35unboximpl()) == 0) {
                    int i3 = getSDKAppID;
                    getSDKTransactionID = f.d((i3 | 98) << 1, i3 ^ 98, 1, UserVerificationMethods.USER_VERIFY_PATTERN);
                    return true;
                }
                int i4 = getSDKAppID;
                int i5 = (i4 | 119) << 1;
                int i6 = -(i4 ^ 119);
                int i7 = (i5 ^ i6) + ((i6 & i5) << 1);
                getSDKTransactionID = i7 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i7 % 2 == 0) {
                    int i8 = 4 / 0;
                }
                return false;
            }

            /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m32equalsimpl0(float f, float f2) {
                int i = getSDKTransactionID;
                getSDKAppID = (((i | FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) << 1) - (i ^ FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (Float.compare(f, f2) == 0) {
                    int i2 = getSDKAppID;
                    int iD = f.d((i2 | 6) << 1, i2 ^ 6, 1, UserVerificationMethods.USER_VERIFY_PATTERN);
                    getSDKTransactionID = iD;
                    int i3 = iD ^ 39;
                    int i4 = -(-((iD & 39) << 1));
                    getSDKAppID = ((i3 & i4) + (i4 | i3)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    return true;
                }
                int i5 = getSDKAppID;
                int i6 = i5 ^ 23;
                int i7 = ((i5 & 23) | i6) << 1;
                int i8 = -i6;
                int i9 = ((i7 | i8) << 1) - (i7 ^ i8);
                getSDKTransactionID = i9 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i9 % 2 != 0) {
                    return false;
                }
                throw null;
            }

            /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
            public static int m33hashCodeimpl(float f) {
                int i = getSDKTransactionID;
                int i2 = (i | 57) << 1;
                int i3 = -(i ^ 57);
                getSDKAppID = ((i2 ^ i3) + ((i3 & i2) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                int iHashCode = Float.hashCode(f);
                getSDKTransactionID = (getSDKAppID + 87) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return iHashCode;
            }

            /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
            public static String m34toStringimpl(float f) {
                int i = getSDKTransactionID;
                int i2 = ((i ^ 32) + ((i & 32) << 1)) - 1;
                int i3 = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                getSDKAppID = i3;
                if (i2 % 2 == 0 ? ((double) f) % 1.0d != 0.0d : ((double) f) % 0.0d != 0.0d) {
                    int i4 = i3 & 85;
                    getSDKTransactionID = (i4 + ((i3 ^ 85) | i4)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    String plainString = new BigDecimal(String.valueOf(f)).toPlainString();
                    plainString.getClass();
                    int i5 = getSDKTransactionID;
                    int i6 = (i5 & 18) + (i5 | 18);
                    getSDKAppID = ((i6 ^ (-1)) + (i6 << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    return plainString;
                }
                int i7 = i & FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD;
                int i8 = (i | FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) & (~i7);
                int i9 = -(-(i7 << 1));
                int i10 = (i8 ^ i9) + ((i8 & i9) << 1);
                getSDKAppID = i10 % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i11 = (int) f;
                if (i10 % 2 != 0) {
                    String.valueOf(i11);
                    throw null;
                }
                String strValueOf = String.valueOf(i11);
                int i12 = getSDKAppID;
                int i13 = i12 & FacebookMediationAdapter.ERROR_NULL_CONTEXT;
                int i14 = (i12 ^ FacebookMediationAdapter.ERROR_NULL_CONTEXT) | i13;
                getSDKTransactionID = (((i13 | i14) << 1) - (i14 ^ i13)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return strValueOf;
            }

            public final boolean equals(Object obj) {
                int i = getSDKAppID;
                int i2 = i & 69;
                getSDKTransactionID = (i2 + ((i ^ 69) | i2)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                boolean zM31equalsimpl = m31equalsimpl(this.value, obj);
                int i3 = getSDKAppID;
                int i4 = (i3 ^ FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS) + ((i3 & FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS) << 1);
                getSDKTransactionID = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i4 % 2 == 0) {
                    int i5 = 46 / 0;
                }
                return zM31equalsimpl;
            }

            public final float getValue() {
                int i = getSDKAppID;
                int i2 = i & 99;
                int i3 = -(-((i ^ 99) | i2));
                int i4 = (i2 & i3) + (i3 | i2);
                int i5 = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
                getSDKTransactionID = i5;
                int i6 = i4 % 2;
                float f = this.value;
                if (i6 == 0) {
                    int i7 = 30 / 0;
                }
                int i8 = i5 & 59;
                int i9 = i5 | 59;
                getSDKAppID = ((i8 ^ i9) + ((i9 & i8) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return f;
            }

            public final int hashCode() {
                int i = getSDKAppID;
                int i2 = i | 57;
                int i3 = i2 << 1;
                int i4 = -((~(i & 57)) & i2);
                int i5 = (i3 ^ i4) + ((i4 & i3) << 1);
                getSDKTransactionID = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i6 = i5 % 2;
                float f = this.value;
                if (i6 != 0) {
                    return m33hashCodeimpl(f);
                }
                m33hashCodeimpl(f);
                throw null;
            }

            public final String toString() {
                int i = getSDKAppID;
                int i2 = (i & (-102)) | ((~i) & FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS);
                int i3 = (i & FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS) << 1;
                getSDKTransactionID = (((i2 | i3) << 1) - (i3 ^ i2)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                String strM34toStringimpl = m34toStringimpl(this.value);
                int i4 = getSDKTransactionID;
                int i5 = i4 & FacebookMediationAdapter.ERROR_NULL_CONTEXT;
                int i6 = -(-(i4 | FacebookMediationAdapter.ERROR_NULL_CONTEXT));
                getSDKAppID = (((i5 | i6) << 1) - (i6 ^ i5)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return strM34toStringimpl;
            }

            /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ float m35unboximpl() {
                int i = getSDKAppID;
                int i2 = ((i & (-116)) | ((~i) & 115)) + ((i & 115) << 1);
                int i3 = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                getSDKTransactionID = i3;
                int i4 = i2 % 2;
                float f = this.value;
                if (i4 == 0) {
                    throw null;
                }
                int i5 = i3 & 85;
                int i6 = i5 + ((i3 ^ 85) | i5);
                getSDKAppID = i6 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i6 % 2 == 0) {
                    return f;
                }
                throw null;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        public static final class IntValue implements Success {
            private static int AuthenticationRequestParameters = 1;
            public static int getDeviceData;
            private static int getSDKReferenceNumber;
            public static int getSDKTransactionID;
            private final int value;

            private /* synthetic */ IntValue(int i) {
                this.value = i;
            }

            /* JADX INFO: renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ IntValue m36boximpl(int i) {
                IntValue intValue = new IntValue(i);
                AuthenticationRequestParameters = (getSDKReferenceNumber + 61) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return intValue;
            }

            /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
            public static int m37constructorimpl(int i) {
                int i2 = AuthenticationRequestParameters;
                int i3 = i2 & 49;
                int i4 = (i2 ^ 49) | i3;
                int i5 = (i3 ^ i4) + ((i4 & i3) << 1);
                int i6 = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
                getSDKReferenceNumber = i6;
                if (i5 % 2 != 0) {
                    throw null;
                }
                int i7 = i6 & 5;
                int i8 = (i6 | 5) & (~i7);
                int i9 = -(-(i7 << 1));
                int i10 = (i8 ^ i9) + ((i8 & i9) << 1);
                AuthenticationRequestParameters = i10 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i10 % 2 == 0) {
                    int i11 = 2 / 0;
                }
                return i;
            }

            /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
            
                return false;
             */
            /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
            
                if (r6 == ((com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue) r7).m42unboximpl()) goto L18;
             */
            /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
            
                r6 = (com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.getSDKReferenceNumber + 15) % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
                com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.AuthenticationRequestParameters = r6;
                r7 = (((r6 & (-4)) | ((~r6) & 3)) - (~((r6 & 3) << 1))) - 1;
                com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.getSDKReferenceNumber = r7 % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
             */
            /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
            
                if ((r7 % 2) != 0) goto L16;
             */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x0052, code lost:
            
                return false;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
            
                throw null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
            
                r6 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.AuthenticationRequestParameters + 90;
                com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.getSDKReferenceNumber = ((r6 ^ (-1)) + (r6 << 1)) % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
             */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
            
                return true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:5:0x001c, code lost:
            
                if ((r7 instanceof com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue) == false) goto L9;
             */
            /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
            
                if ((r7 instanceof com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue) == false) goto L9;
             */
            /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
            
                com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.AuthenticationRequestParameters = androidx.compose.material.c.D(r0 ^ 72, (r0 & 72) << 1, 1, com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN);
             */
            /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public static boolean m38equalsimpl(int r6, java.lang.Object r7) {
                /*
                    int r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.getSDKReferenceNumber
                    r1 = r0 & 59
                    r2 = r0 ^ 59
                    r2 = r2 | r1
                    r3 = r1 ^ r2
                    r1 = r1 & r2
                    r2 = 1
                    int r1 = r1 << r2
                    int r3 = r3 + r1
                    int r1 = r3 % 128
                    com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.AuthenticationRequestParameters = r1
                    int r3 = r3 % 2
                    r1 = 0
                    r4 = 128(0x80, float:1.8E-43)
                    if (r3 != 0) goto L1f
                    boolean r3 = r7 instanceof com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue
                    r5 = 6
                    int r5 = r5 / r1
                    if (r3 != 0) goto L2f
                    goto L23
                L1f:
                    boolean r3 = r7 instanceof com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue
                    if (r3 != 0) goto L2f
                L23:
                    r6 = r0 ^ 72
                    r7 = r0 & 72
                    int r7 = r7 << r2
                    int r6 = androidx.compose.material.c.D(r6, r7, r2, r4)
                    com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.AuthenticationRequestParameters = r6
                    return r1
                L2f:
                    com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult$Success$IntValue r7 = (com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue) r7
                    int r7 = r7.m42unboximpl()
                    if (r6 == r7) goto L55
                    int r6 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.getSDKReferenceNumber
                    int r6 = r6 + 15
                    int r6 = r6 % r4
                    com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.AuthenticationRequestParameters = r6
                    r7 = r6 & (-4)
                    int r0 = ~r6
                    r0 = r0 & 3
                    r7 = r7 | r0
                    r6 = r6 & 3
                    int r6 = r6 << r2
                    int r6 = ~r6
                    int r7 = r7 - r6
                    int r7 = r7 - r2
                    int r6 = r7 % 128
                    com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.getSDKReferenceNumber = r6
                    int r7 = r7 % 2
                    if (r7 != 0) goto L53
                    return r1
                L53:
                    r6 = 0
                    throw r6
                L55:
                    int r6 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.AuthenticationRequestParameters
                    int r6 = r6 + 90
                    r7 = r6 ^ (-1)
                    int r6 = r6 << r2
                    int r7 = r7 + r6
                    int r7 = r7 % r4
                    com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.getSDKReferenceNumber = r7
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.IntValue.m38equalsimpl(int, java.lang.Object):boolean");
            }

            /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m39equalsimpl0(int i, int i2) {
                int i3 = AuthenticationRequestParameters;
                int i4 = i3 & 95;
                int i5 = -(-((i3 ^ 95) | i4));
                int i6 = (((i4 | i5) << 1) - (i4 ^ i5)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                getSDKReferenceNumber = i6;
                if (i != i2) {
                    int i7 = ((i3 ^ 79) | (i3 & 79)) << 1;
                    int i8 = -((i3 & (-80)) | ((~i3) & 79));
                    getSDKReferenceNumber = ((i7 ^ i8) + ((i7 & i8) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    return false;
                }
                int i9 = i6 & 11;
                int i10 = ((i6 ^ 11) | i9) << 1;
                int i11 = -((~i9) & (i6 | 11));
                int i12 = ((i10 ^ i11) + ((i10 & i11) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                AuthenticationRequestParameters = i12;
                int i13 = i12 & 99;
                int i14 = (~i13) & (i12 | 99);
                int i15 = i13 << 1;
                getSDKReferenceNumber = (((i14 | i15) << 1) - (i15 ^ i14)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return true;
            }

            public static int getSDKReferenceNumber() {
                int i = getDeviceData;
                int i2 = i % 8502924;
                getDeviceData = i + 1;
                if (i2 != 0) {
                    return getSDKTransactionID;
                }
                int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
                getSDKTransactionID = iFreeMemory;
                return iFreeMemory;
            }

            /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
            public static int m40hashCodeimpl(int i) {
                int i2 = AuthenticationRequestParameters;
                int i3 = (i2 ^ 87) + ((i2 & 87) << 1);
                getSDKReferenceNumber = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i3 % 2 == 0) {
                    return Integer.hashCode(i);
                }
                Integer.hashCode(i);
                throw null;
            }

            /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
            public static String m41toStringimpl(int i) {
                int i2 = AuthenticationRequestParameters;
                int i3 = i2 & 67;
                int i4 = (i2 ^ 67) | i3;
                int i5 = ((i3 | i4) << 1) - (i4 ^ i3);
                getSDKReferenceNumber = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i5 % 2 == 0) {
                    return String.valueOf(i);
                }
                String.valueOf(i);
                throw null;
            }

            public final boolean equals(Object obj) {
                int i = getSDKReferenceNumber;
                int i2 = i & 113;
                int i3 = i2 + ((i ^ 113) | i2);
                AuthenticationRequestParameters = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i4 = i3 % 2;
                int i5 = this.value;
                if (i4 == 0) {
                    m38equalsimpl(i5, obj);
                    throw null;
                }
                boolean zM38equalsimpl = m38equalsimpl(i5, obj);
                int i6 = getSDKReferenceNumber;
                int i7 = i6 & FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD;
                AuthenticationRequestParameters = f.d((i6 | FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) & (~i7), ~(-(-(i7 << 1))), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
                return zM38equalsimpl;
            }

            public final int getValue() {
                int i = getSDKReferenceNumber;
                int i2 = ((i & 73) - (~(-(-(i | 73))))) - 1;
                AuthenticationRequestParameters = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i3 = i2 % 2;
                int i4 = this.value;
                if (i3 != 0) {
                    return i4;
                }
                throw null;
            }

            public final int hashCode() {
                int i = AuthenticationRequestParameters;
                int i2 = i & 1;
                int i3 = -(-((i ^ 1) | i2));
                int i4 = ((i2 | i3) << 1) - (i3 ^ i2);
                getSDKReferenceNumber = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i5 = i4 % 2;
                int i6 = this.value;
                if (i5 != 0) {
                    m40hashCodeimpl(i6);
                    throw null;
                }
                int iM40hashCodeimpl = m40hashCodeimpl(i6);
                int i7 = getSDKReferenceNumber;
                int i8 = i7 & 115;
                int i9 = i8 + ((i7 ^ 115) | i8);
                AuthenticationRequestParameters = i9 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i9 % 2 != 0) {
                    return iM40hashCodeimpl;
                }
                throw null;
            }

            public final String toString() {
                int i = AuthenticationRequestParameters;
                int i2 = i & 7;
                int i3 = -(-(i | 7));
                getSDKReferenceNumber = (((i2 | i3) << 1) - (i3 ^ i2)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                String strM41toStringimpl = m41toStringimpl(this.value);
                int i4 = AuthenticationRequestParameters;
                int i5 = i4 ^ 35;
                int i6 = -(-((i4 & 35) << 1));
                getSDKReferenceNumber = ((i5 ^ i6) + ((i6 & i5) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return strM41toStringimpl;
            }

            /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ int m42unboximpl() {
                getSDKAppID.getSDKTransactionID.getSDKAppID();
                System.identityHashCode(this);
                int i = this.value;
                int i2 = AuthenticationRequestParameters;
                int i3 = i2 & 59;
                getSDKReferenceNumber = (((i2 | 59) & (~i3)) + (i3 << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return i;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        public static final class LongValue implements Success {
            private static int AuthenticationRequestParameters = 1;
            private static int getDeviceData;
            private final long value;

            private /* synthetic */ LongValue(long j) {
                this.value = j;
            }

            /* JADX INFO: renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ LongValue m43boximpl(long j) {
                LongValue longValue = new LongValue(j);
                int i = getDeviceData;
                int i2 = ((i ^ 29) | (i & 29)) << 1;
                int i3 = -(((~i) & 29) | (i & (-30)));
                AuthenticationRequestParameters = (((i2 | i3) << 1) - (i3 ^ i2)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return longValue;
            }

            /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
            public static long m44constructorimpl(long j) {
                int i = getDeviceData;
                int i2 = (i ^ 65) + ((i & 65) << 1);
                AuthenticationRequestParameters = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i2 % 2 == 0) {
                    int i3 = 9 / 0;
                }
                return j;
            }

            /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
            public static boolean m45equalsimpl(long j, Object obj) {
                int i = getDeviceData;
                int i2 = i & 45;
                int i3 = i2 + ((i ^ 45) | i2);
                AuthenticationRequestParameters = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i3 % 2 == 0) {
                    throw null;
                }
                if (obj instanceof LongValue) {
                    if (j == ((LongValue) obj).m49unboximpl()) {
                        int i4 = getDeviceData;
                        int i5 = i4 & 63;
                        int i6 = ((i4 ^ 63) | i5) << 1;
                        int i7 = -((i4 | 63) & (~i5));
                        AuthenticationRequestParameters = ((i6 & i7) + (i7 | i6)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                        return true;
                    }
                    int i8 = getDeviceData;
                    int i9 = ((i8 & 121) + (i8 | 121)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    AuthenticationRequestParameters = i9;
                    int i10 = i9 ^ FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
                    int i11 = i9 & FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
                    int i12 = (i10 | i11) << 1;
                    int i13 = -((i9 | FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS) & (~i11));
                    getDeviceData = ((i12 & i13) + (i12 | i13)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    return false;
                }
                int sDKAppID = getTransactionID.getDeviceData.getSDKAppID();
                int i14 = ~sDKAppID;
                int i15 = ~sDKAppID;
                int i16 = i14 & (i15 | sDKAppID);
                int i17 = ((i16 & 571479425) | (i16 ^ 571479425)) * 1324;
                int i18 = 1912249952 | i17;
                int i19 = ((i18 << 1) - (~(-((~(i17 & 1912249952)) & i18)))) - 1;
                int i20 = (i15 & 1664146843) | ((-1664146844) & sDKAppID);
                int i21 = 1664146843 & sDKAppID;
                int i22 = ~((i21 & i20) | (i20 ^ i21));
                int i23 = (-1303169659) & sDKAppID;
                int i24 = (sDKAppID | (-1303169659)) & (~i23);
                int i25 = ~((i24 & i23) | (i24 ^ i23));
                int i26 = i22 ^ i25;
                int i27 = i25 & i22;
                int i28 = -(-(((i27 & i26) | (i26 ^ i27)) * (-1324)));
                int i29 = i19 & i28;
                int i30 = ((i19 ^ i28) | i29) << 1;
                int i31 = -((i28 | i19) & (~i29));
                int i32 = ((i30 | i31) << 1) - (i31 ^ i30);
                int i33 = (i32 & 2019179925) + (2019179925 | i32);
                int i34 = (i33 ^ (-1)) + (i33 << 1);
                int sDKAppID2 = getTransactionID.getDeviceData.getSDKAppID();
                int i35 = ~sDKAppID2;
                int i36 = ((-1242729252) & i35) | (sDKAppID2 & 1242729251);
                int i37 = (-1242729252) & sDKAppID2;
                int i38 = ~((i37 & i36) | (i36 ^ i37));
                int i39 = ((~i38) & 1208125441) | ((-1208125442) & i38);
                int i40 = i38 & 1208125441;
                int i41 = (i40 & i39) | (i39 ^ i40);
                int i42 = ~sDKAppID2;
                int i43 = i42 & 1823398993;
                int i44 = (~i43) & (i42 | 1823398993);
                int i45 = (i43 & i44) | (i44 ^ i43);
                int i46 = i45 & 1242729251;
                int i47 = (i45 | 1242729251) & (~i46);
                int i48 = ~((i47 & i46) | (i47 ^ i46));
                int i49 = -(-(((i41 & i48) | ((~i48) & i41) | ((~i41) & i48)) * 886));
                int i50 = (-1527718658) & i49;
                int i51 = (sDKAppID2 | i35) & i42;
                int i52 = i51 & 1242729251;
                int i53 = (i51 | 1242729251) & (~i52);
                int i54 = ~((i53 & i52) | (i53 ^ i52));
                int i55 = ((i50 + ((i49 ^ (-1527718658)) | i50)) - (~(-(~(((i54 & 1823398993) | (1823398993 ^ i54)) * (-1772)))))) - 2;
                int i56 = i42 & 1823398993;
                int i57 = (~i56) & (i42 | 1823398993);
                int i58 = -(-((~((i56 & i57) | (i57 ^ i56))) * 886));
                int i59 = i55 & i58;
                int i60 = ((i55 ^ i58) | i59) << 1;
                int i61 = -((i58 | i55) & (~i59));
                if (i34 > (i60 ^ i61) + ((i61 & i60) << 1)) {
                    return false;
                }
                throw null;
            }

            /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m46equalsimpl0(long j, long j2) {
                int i = AuthenticationRequestParameters;
                int i2 = i & 93;
                int i3 = ((i ^ 93) | i2) << 1;
                int i4 = -((~i2) & (i | 93));
                int i5 = (((i3 | i4) << 1) - (i3 ^ i4)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                getDeviceData = i5;
                if (j != j2) {
                    int i6 = ((i5 ^ 91) | (i5 & 91)) << 1;
                    int i7 = -((i5 & (-92)) | ((~i5) & 91));
                    AuthenticationRequestParameters = ((i6 ^ i7) + ((i6 & i7) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    return false;
                }
                int i8 = i & FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT;
                int i9 = (i ^ FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT) | i8;
                int i10 = ((i8 | i9) << 1) - (i8 ^ i9);
                getDeviceData = i10 % UserVerificationMethods.USER_VERIFY_PATTERN;
                boolean z = i10 % 2 == 0;
                int i11 = i & 85;
                int i12 = (i ^ 85) | i11;
                getDeviceData = ((i11 ^ i12) + ((i11 & i12) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return z;
            }

            /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
            public static int m47hashCodeimpl(long j) {
                int i = getDeviceData;
                int i2 = i & 117;
                int i3 = i2 + ((i ^ 117) | i2);
                AuthenticationRequestParameters = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i3 % 2 == 0) {
                    Long.hashCode(j);
                    throw null;
                }
                int iHashCode = Long.hashCode(j);
                int i4 = getDeviceData;
                int i5 = i4 & FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
                int i6 = (i4 ^ FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS) | i5;
                AuthenticationRequestParameters = ((i5 ^ i6) + ((i6 & i5) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return iHashCode;
            }

            /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
            public static String m48toStringimpl(long j) {
                int i = AuthenticationRequestParameters;
                getDeviceData = f.d(((i ^ 23) | (i & 23)) << 1, ~(-(((~i) & 23) | (i & (-24)))), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
                String strValueOf = String.valueOf(j);
                int i2 = getDeviceData;
                int i3 = i2 & 71;
                int i4 = (((i2 | 71) & (~i3)) - (~(-(-(i3 << 1))))) - 1;
                AuthenticationRequestParameters = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i4 % 2 == 0) {
                    int i5 = 76 / 0;
                }
                return strValueOf;
            }

            public final boolean equals(Object obj) {
                int i = AuthenticationRequestParameters;
                int i2 = i & 13;
                int i3 = (i ^ 13) | i2;
                getDeviceData = ((i2 ^ i3) + ((i3 & i2) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                boolean zM45equalsimpl = m45equalsimpl(this.value, obj);
                int i4 = AuthenticationRequestParameters;
                getDeviceData = c.D(i4 & 16, i4 | 16, 1, UserVerificationMethods.USER_VERIFY_PATTERN);
                return zM45equalsimpl;
            }

            public final long getValue() {
                int i = getDeviceData + 3;
                AuthenticationRequestParameters = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i2 = i % 2;
                long j = this.value;
                if (i2 != 0) {
                    return j;
                }
                throw null;
            }

            public final int hashCode() {
                int i = AuthenticationRequestParameters;
                int i2 = i & 77;
                int i3 = (((i ^ 77) | i2) << 1) - ((i | 77) & (~i2));
                getDeviceData = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i4 = i3 % 2;
                long j = this.value;
                if (i4 == 0) {
                    return m47hashCodeimpl(j);
                }
                m47hashCodeimpl(j);
                throw null;
            }

            public final String toString() {
                getDeviceData = (AuthenticationRequestParameters + 5) % UserVerificationMethods.USER_VERIFY_PATTERN;
                String strM48toStringimpl = m48toStringimpl(this.value);
                int i = AuthenticationRequestParameters;
                int i2 = (i & 123) + (i | 123);
                getDeviceData = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i2 % 2 == 0) {
                    return strM48toStringimpl;
                }
                throw null;
            }

            /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ long m49unboximpl() {
                int i = AuthenticationRequestParameters;
                int i2 = i & 97;
                int iD = f.d(i2, ~(-(-((i ^ 97) | i2))), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
                getDeviceData = iD;
                long j = this.value;
                AuthenticationRequestParameters = ((iD & 29) + (iD | 29)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return j;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        public static final class StringValue implements Success {
            private static int AuthenticationRequestParameters = 1;
            private static int getDeviceData;
            private final String value;

            private /* synthetic */ StringValue(String str) {
                this.value = str;
            }

            /* JADX INFO: renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ StringValue m50boximpl(String str) {
                StringValue stringValue = new StringValue(str);
                getDeviceData = (AuthenticationRequestParameters + 65) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return stringValue;
            }

            /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
            public static String m51constructorimpl(String str) {
                int sDKTransactionID = getTransactionStatus.AnonymousClass1.getSDKTransactionID();
                int i = ~sDKTransactionID;
                int i2 = (-546532328) | i;
                int i3 = (((i2 | (~i2)) & (~i2)) | (~(((-869797095) ^ sDKTransactionID) | ((-869797095) & sDKTransactionID)))) * 217;
                int i4 = 677092409 & i3;
                int i5 = (i3 | 677092409) & (~i4);
                int i6 = i4 << 1;
                int i7 = (i5 ^ i6) + ((i5 & i6) << 1);
                int i8 = (-546532328) ^ sDKTransactionID;
                int i9 = (-546532328) & sDKTransactionID;
                int i10 = ~((i9 & i8) | (i8 ^ i9));
                int i11 = ((~i10) & 546310374) | ((-546310375) & i10);
                int i12 = i10 & 546310374;
                int i13 = -(~(-(-(((i12 & i11) | (i11 ^ i12)) * 217))));
                int i14 = (((i7 | i13) << 1) - (i13 ^ i7)) - 1;
                int i15 = (sDKTransactionID | i) & (~sDKTransactionID);
                int i16 = (i15 & (-869797095)) | ((~i15) & (-869797095)) | (869797094 & i15);
                int i17 = (i16 | (~i16)) & (~i16);
                int i18 = 546532327 & i17;
                int i19 = (i17 | 546532327) & (~i18);
                int i20 = ((i19 & i18) | (i19 ^ i18)) * 217;
                int i21 = (i14 ^ i20) + ((i20 & i14) << 1);
                int sDKTransactionID2 = getTransactionStatus.AnonymousClass1.getSDKTransactionID();
                int i22 = ~sDKTransactionID2;
                int i23 = ~sDKTransactionID2;
                int i24 = (sDKTransactionID2 | i23) & i22;
                int i25 = (i24 & (-450171642)) | ((-450171642) ^ i24);
                int i26 = (i25 | (~i25)) & (~i25);
                int i27 = ((i26 & 2010944001) | (2010944001 ^ i26)) * (-983);
                int i28 = (-558071612) & i27;
                int i29 = (i27 | (-558071612)) & (~i28);
                int i30 = -(-(i28 << 1));
                int i31 = (i29 ^ i30) + ((i29 & i30) << 1);
                int i32 = 2010944001 & i23;
                int i33 = (2010944001 | i23) & (~i32);
                int i34 = -(~(((~((i32 & i33) | (i33 ^ i32))) | (-2145227514)) * 983));
                int i35 = ((i31 ^ i34) + ((i34 & i31) << 1)) - 1;
                str.getClass();
                if (i21 <= i35) {
                    throw null;
                }
                int i36 = AuthenticationRequestParameters;
                getDeviceData = ((i36 ^ 53) + ((i36 & 53) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return str;
            }

            /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
            public static boolean m52equalsimpl(String str, Object obj) {
                int i = AuthenticationRequestParameters;
                getDeviceData = ((i ^ 93) + ((i & 93) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (!(obj instanceof StringValue)) {
                    getTransactionStatus.AnonymousClass1.getSDKTransactionID();
                    getTransactionStatus.AnonymousClass1.getSDKTransactionID();
                    int i2 = AuthenticationRequestParameters;
                    int i3 = i2 | 7;
                    int i4 = i3 << 1;
                    int i5 = -((~(i2 & 7)) & i3);
                    int i6 = (i4 & i5) + (i5 | i4);
                    getDeviceData = i6 % UserVerificationMethods.USER_VERIFY_PATTERN;
                    if (i6 % 2 == 0) {
                        return false;
                    }
                    throw null;
                }
                if (n.d(str, ((StringValue) obj).m56unboximpl())) {
                    int i7 = getDeviceData;
                    int i8 = i7 & 93;
                    int i9 = -(-((i7 ^ 93) | i8));
                    int i10 = ((i8 | i9) << 1) - (i9 ^ i8);
                    AuthenticationRequestParameters = i10 % UserVerificationMethods.USER_VERIFY_PATTERN;
                    if (i10 % 2 == 0) {
                        int i11 = 8 / 0;
                    }
                    return true;
                }
                int i12 = getDeviceData;
                int i13 = ((i12 ^ 119) | (i12 & 119)) << 1;
                int i14 = -(((~i12) & 119) | (i12 & (-120)));
                int i15 = ((i13 ^ i14) + ((i14 & i13) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                AuthenticationRequestParameters = i15;
                int i16 = (i15 & 55) + (i15 | 55);
                getDeviceData = i16 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i16 % 2 != 0) {
                    int i17 = 80 / 0;
                }
                return false;
            }

            /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m53equalsimpl0(String str, String str2) {
                int i = AuthenticationRequestParameters;
                int i2 = (i & 27) + (i | 27);
                getDeviceData = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i2 % 2 == 0) {
                    return n.d(str, str2);
                }
                n.d(str, str2);
                throw null;
            }

            /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
            public static int m54hashCodeimpl(String str) {
                int i = AuthenticationRequestParameters;
                getDeviceData = ((-2) - ((((i | 16) << 1) - (i ^ 16)) ^ (-1))) % UserVerificationMethods.USER_VERIFY_PATTERN;
                int iHashCode = str.hashCode();
                int i2 = AuthenticationRequestParameters + 43;
                getDeviceData = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i2 % 2 == 0) {
                    return iHashCode;
                }
                throw null;
            }

            /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
            public static String m55toStringimpl(String str) {
                int i = AuthenticationRequestParameters;
                int i2 = i & 13;
                int i3 = (((i | 13) & (~i2)) + (i2 << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                getDeviceData = i3;
                int i4 = i3 | 9;
                int i5 = (i4 << 1) - ((~(i3 & 9)) & i4);
                AuthenticationRequestParameters = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i5 % 2 != 0) {
                    return str;
                }
                throw null;
            }

            public final boolean equals(Object obj) {
                int i = AuthenticationRequestParameters;
                int i2 = i & 121;
                int i3 = (i ^ 121) | i2;
                int i4 = (i2 & i3) + (i3 | i2);
                getDeviceData = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i5 = i4 % 2;
                String str = this.value;
                if (i5 != 0) {
                    m52equalsimpl(str, obj);
                    throw null;
                }
                boolean zM52equalsimpl = m52equalsimpl(str, obj);
                int i6 = AuthenticationRequestParameters;
                int i7 = i6 & 21;
                int i8 = -(-(i6 | 21));
                getDeviceData = (((i7 | i8) << 1) - (i8 ^ i7)) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return zM52equalsimpl;
            }

            public final String getValue() {
                int i = AuthenticationRequestParameters;
                int i2 = i ^ 93;
                int i3 = ((((i & 93) | i2) << 1) - (~(-i2))) - 1;
                int i4 = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
                getDeviceData = i4;
                int i5 = i3 % 2;
                String str = this.value;
                if (i5 != 0) {
                    throw null;
                }
                int i6 = i4 & 35;
                AuthenticationRequestParameters = ((((i4 ^ 35) | i6) << 1) - ((i4 | 35) & (~i6))) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return str;
            }

            public final int hashCode() {
                int i = getDeviceData;
                int i2 = (((i | 72) << 1) - (i ^ 72)) - 1;
                AuthenticationRequestParameters = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i3 = i2 % 2;
                String str = this.value;
                if (i3 != 0) {
                    return m54hashCodeimpl(str);
                }
                m54hashCodeimpl(str);
                throw null;
            }

            public final String toString() {
                int i = AuthenticationRequestParameters;
                int i2 = i & 59;
                getDeviceData = f.d(i2, ~((i ^ 59) | i2), 1, UserVerificationMethods.USER_VERIFY_PATTERN);
                String strM55toStringimpl = m55toStringimpl(this.value);
                int i3 = getDeviceData;
                int i4 = i3 ^ 95;
                int i5 = (i3 & 95) << 1;
                int i6 = ((i4 | i5) << 1) - (i5 ^ i4);
                AuthenticationRequestParameters = i6 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i6 % 2 != 0) {
                    return strM55toStringimpl;
                }
                throw null;
            }

            /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ String m56unboximpl() {
                int i = getDeviceData;
                int i2 = ((-2) - (((i ^ 32) + ((i & 32) << 1)) ^ (-1))) % UserVerificationMethods.USER_VERIFY_PATTERN;
                AuthenticationRequestParameters = i2;
                String str = this.value;
                int i3 = (((i2 | 18) << 1) - (i2 ^ 18)) - 1;
                getDeviceData = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i3 % 2 == 0) {
                    return str;
                }
                throw null;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
        public static final class StringsListValue implements Success {
            private static final byte[] $$a = null;
            private static final int $$b = 0;
            private static final byte[] $$c = null;
            private static final int $$d = 0;
            private static int $10;
            private static int $11;
            private static int[] getDeviceData;
            private static int getSDKReferenceNumber;
            private static int getSDKTransactionID;
            private final List<String> value;

            private static String $$e(byte b, byte b2, short s) {
                int i = (b2 * 4) + 4;
                int i2 = b * 4;
                byte[] bArr = $$c;
                int i3 = 114 - s;
                byte[] bArr2 = new byte[i2 + 1];
                int i4 = -1;
                if (bArr == null) {
                    i3 = (-i3) + i2;
                    i++;
                    bArr = bArr;
                    i4 = -1;
                }
                while (true) {
                    int i5 = i4 + 1;
                    bArr2[i5] = (byte) i3;
                    if (i5 == i2) {
                        return new String(bArr2, 0);
                    }
                    i3 = (-bArr[i]) + i3;
                    i++;
                    bArr = bArr;
                    i4 = i5;
                }
            }

            static {
                init$1();
                $10 = 0;
                $11 = 1;
                init$0();
                getSDKTransactionID = 0;
                getSDKReferenceNumber = 1;
                getDeviceData = new int[]{1311308657, 697476520, -1005155404, 785204340, 795009126, 512639066, 1501066303, -1018836759, -1957831814, 977978563, 1948805076, -1880473857, 90603194, -825735682, 1579590682, -1332819960, -1356108201, 839355633};
            }

            private /* synthetic */ StringsListValue(List list) {
                this.value = list;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002b). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static void a(short r5, short r6, byte r7, java.lang.Object[] r8) {
                /*
                    byte[] r0 = com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringsListValue.$$a
                    int r7 = r7 * 15
                    int r1 = 26 - r7
                    int r5 = r5 * 6
                    int r5 = 103 - r5
                    int r6 = r6 * 25
                    int r6 = r6 + 4
                    byte[] r1 = new byte[r1]
                    int r7 = 25 - r7
                    r2 = 0
                    if (r0 != 0) goto L19
                    r4 = r5
                    r5 = r7
                    r3 = r2
                    goto L2b
                L19:
                    r3 = r2
                L1a:
                    byte r4 = (byte) r5
                    r1[r3] = r4
                    if (r3 != r7) goto L27
                    java.lang.String r5 = new java.lang.String
                    r5.<init>(r1, r2)
                    r8[r2] = r5
                    return
                L27:
                    r4 = r0[r6]
                    int r3 = r3 + 1
                L2b:
                    int r6 = r6 + 1
                    int r5 = r5 + r4
                    int r5 = r5 + (-5)
                    goto L1a
                */
                throw new UnsupportedOperationException("Method not decompiled: com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult.Success.StringsListValue.a(short, short, byte, java.lang.Object[]):void");
            }

            private static void b(int[] iArr, int i, Object[] objArr) throws Throwable {
                int i2;
                int i3;
                long j;
                int i4;
                int i5;
                int length;
                int[] iArr2;
                short s;
                getMessageVersion getmessageversion = new getMessageVersion();
                char[] cArr = new char[4];
                short s2 = 2;
                char[] cArr2 = new char[iArr.length * 2];
                int[] iArr3 = getDeviceData;
                Class cls = Integer.TYPE;
                int i6 = 16;
                if (iArr3 != null) {
                    i3 = 53070;
                    int i7 = $11 + FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD;
                    i2 = -1667528016;
                    $10 = i7 % UserVerificationMethods.USER_VERIFY_PATTERN;
                    if (i7 % 2 != 0) {
                        length = iArr3.length;
                        iArr2 = new int[length];
                    } else {
                        length = iArr3.length;
                        iArr2 = new int[length];
                    }
                    int i8 = 0;
                    j = 0;
                    while (i8 < length) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(iArr3[i8])};
                            Object sDKTransactionID = ChallengeResult.getSDKTransactionID(-1667528016);
                            if (sDKTransactionID == null) {
                                s = s2;
                                sDKTransactionID = ChallengeResult.getDeviceData((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 2222, (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 53070), KeyEvent.normalizeMetaState(0) + 21, 1089703072, false, $$e((byte) 0, (byte) 0, (short) 0), new Class[]{cls});
                            } else {
                                s = s2;
                            }
                            iArr2[i8] = ((Integer) ((Method) sDKTransactionID).invoke(null, objArr2)).intValue();
                            i8++;
                            s2 = s;
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause == null) {
                                throw th;
                            }
                            throw cause;
                        }
                    }
                    iArr3 = iArr2;
                } else {
                    i2 = -1667528016;
                    i3 = 53070;
                    j = 0;
                }
                short s3 = s2;
                int length2 = iArr3.length;
                int[] iArr4 = new int[length2];
                int[] iArr5 = getDeviceData;
                if (iArr5 != null) {
                    int length3 = iArr5.length;
                    int[] iArr6 = new int[length3];
                    $11 = ($10 + 39) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    int i9 = 0;
                    while (i9 < length3) {
                        Object[] objArr3 = {Integer.valueOf(iArr5[i9])};
                        Object sDKTransactionID2 = ChallengeResult.getSDKTransactionID(i2);
                        if (sDKTransactionID2 == null) {
                            i5 = i6;
                            sDKTransactionID2 = ChallengeResult.getDeviceData(2223 - ExpandableListView.getPackedPositionType(j), (char) ((TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFraction(0, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + i3), 21 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 1089703072, false, $$e((byte) 0, (byte) 0, (short) 0), new Class[]{cls});
                        } else {
                            i5 = i6;
                        }
                        iArr6[i9] = ((Integer) ((Method) sDKTransactionID2).invoke(null, objArr3)).intValue();
                        i9++;
                        i6 = i5;
                    }
                    iArr5 = iArr6;
                }
                int i10 = i6;
                System.arraycopy(iArr5, 0, iArr4, 0, length2);
                getmessageversion.getSDKAppID = 0;
                while (true) {
                    int i11 = getmessageversion.getSDKAppID;
                    if (i11 >= iArr.length) {
                        objArr[0] = new String(cArr2, 0, i);
                        return;
                    }
                    $11 = ($10 + 55) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    int i12 = iArr[i11];
                    char c = (char) (i12 >> 16);
                    cArr[0] = c;
                    char c2 = (char) i12;
                    cArr[1] = c2;
                    char c3 = (char) (iArr[i11 + 1] >> 16);
                    cArr[s3] = c3;
                    char c4 = (char) iArr[i11 + 1];
                    cArr[3] = c4;
                    getmessageversion.getDeviceData = (c << 16) + c2;
                    getmessageversion.AuthenticationRequestParameters = (c3 << 16) + c4;
                    getMessageVersion.getSDKTransactionID(iArr4);
                    $11 = ($10 + 63) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    int i13 = 0;
                    while (true) {
                        i4 = getmessageversion.getDeviceData;
                        if (i13 >= i10) {
                            break;
                        }
                        int i14 = i4 ^ iArr4[i13];
                        getmessageversion.getDeviceData = i14;
                        int sDKReferenceNumber = getMessageVersion.getSDKReferenceNumber(i14);
                        Object[] objArr4 = new Object[4];
                        objArr4[3] = getmessageversion;
                        objArr4[s3] = getmessageversion;
                        objArr4[1] = Integer.valueOf(sDKReferenceNumber);
                        objArr4[0] = getmessageversion;
                        Object sDKTransactionID3 = ChallengeResult.getSDKTransactionID(1513246698);
                        if (sDKTransactionID3 == null) {
                            sDKTransactionID3 = ChallengeResult.getDeviceData(TextUtils.lastIndexOf("", '0', 0) + 2387, (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1), 20 - (Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1)), -2040903174, false, $$e((byte) 0, (byte) 0, s3), new Class[]{Object.class, cls, Object.class, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) sDKTransactionID3).invoke(null, objArr4)).intValue();
                        getmessageversion.getDeviceData = getmessageversion.AuthenticationRequestParameters;
                        getmessageversion.AuthenticationRequestParameters = iIntValue;
                        i13++;
                        s3 = 2;
                        i10 = 16;
                    }
                    int i15 = getmessageversion.AuthenticationRequestParameters;
                    getmessageversion.getDeviceData = i15;
                    getmessageversion.AuthenticationRequestParameters = i4;
                    int i16 = i4 ^ iArr4[16];
                    getmessageversion.AuthenticationRequestParameters = i16;
                    int i17 = i15 ^ iArr4[17];
                    getmessageversion.getDeviceData = i17;
                    cArr[0] = (char) (i17 >>> 16);
                    cArr[1] = (char) i17;
                    cArr[2] = (char) (i16 >>> 16);
                    cArr[3] = (char) i16;
                    getMessageVersion.getSDKTransactionID(iArr4);
                    int i18 = getmessageversion.getSDKAppID;
                    cArr2[i18 * 2] = cArr[0];
                    cArr2[(i18 * 2) + 1] = cArr[1];
                    cArr2[(i18 * 2) + 2] = cArr[2];
                    cArr2[(i18 * 2) + 3] = cArr[3];
                    Object[] objArr5 = {getmessageversion, getmessageversion};
                    Object sDKTransactionID4 = ChallengeResult.getSDKTransactionID(35442447);
                    if (sDKTransactionID4 == null) {
                        i10 = 16;
                        sDKTransactionID4 = ChallengeResult.getDeviceData(1861 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (ViewConfiguration.getScrollBarSize() >> 8), View.resolveSize(0, 0) + 40, -562771681, false, $$e((byte) 0, (byte) 0, (short) 1), new Class[]{Object.class, Object.class});
                    } else {
                        i10 = 16;
                    }
                    ((Method) sDKTransactionID4).invoke(null, objArr5);
                    $10 = ($11 + 31) % UserVerificationMethods.USER_VERIFY_PATTERN;
                    s3 = 2;
                }
            }

            /* JADX INFO: renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ StringsListValue m57boximpl(List list) {
                StringsListValue stringsListValue = new StringsListValue(list);
                getSDKTransactionID = (getSDKReferenceNumber + 95) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return stringsListValue;
            }

            /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
            public static List<? extends String> m58constructorimpl(List<String> list) {
                int i = getSDKReferenceNumber + FacebookMediationAdapter.ERROR_NULL_CONTEXT;
                getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i2 = i % 2;
                list.getClass();
                if (i2 == 0) {
                    return list;
                }
                throw null;
            }

            /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
            public static boolean m59equalsimpl(List<? extends String> list, Object obj) {
                if (!(obj instanceof StringsListValue)) {
                    int i = getSDKTransactionID + 97;
                    getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                    return i % 2 == 0;
                }
                if (!n.d(list, ((StringsListValue) obj).m63unboximpl())) {
                    int i2 = getSDKReferenceNumber + 3;
                    getSDKTransactionID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                    return i2 % 2 != 0;
                }
                int i3 = getSDKTransactionID + 125;
                getSDKReferenceNumber = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i3 % 2 == 0) {
                    int i4 = 66 / 0;
                }
                return true;
            }

            /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m60equalsimpl0(List<? extends String> list, List<? extends String> list2) {
                getSDKReferenceNumber = (getSDKTransactionID + 11) % UserVerificationMethods.USER_VERIFY_PATTERN;
                boolean zD = n.d(list, list2);
                getSDKReferenceNumber = (getSDKTransactionID + 115) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return zD;
            }

            public static void getSDKTransactionID(long j, long j2) throws Throwable {
                int i = $$b;
                byte[] bArr = $$a;
                byte b = bArr[28];
                Object[] objArr = new Object[1];
                a((byte) (i & 3), b, b, objArr);
                f.w(null, (String) objArr[0], "AuthenticationRequestParameters");
                getSDKReferenceNumber = (getSDKTransactionID + 31) % UserVerificationMethods.USER_VERIFY_PATTERN;
                byte b2 = (byte) (i & 3);
                try {
                    byte b3 = bArr[28];
                    Object[] objArr2 = new Object[1];
                    a(b2, b3, b3, objArr2);
                    Class<?> cls = Class.forName((String) objArr2[0]);
                    byte b4 = bArr[28];
                    byte b5 = (byte) (b4 + 1);
                    Object[] objArr3 = new Object[1];
                    a(b4, b5, b5, objArr3);
                    Method method = cls.getMethod((String) objArr3[0], null);
                    method.setAccessible(true);
                    Object objInvoke = method.invoke(null, null);
                    Object[] objArr4 = {getSDKEphemeralPublicKey.class.getField("getDeviceData").get(null)};
                    Object[] objArr5 = new Object[1];
                    b(new int[]{-396619471, -700083331}, 3 - (ViewConfiguration.getScrollDefaultDelay() >> 16), objArr5);
                    Method method2 = Set.class.getMethod(((String) objArr5[0]).intern(), Object.class);
                    method2.setAccessible(true);
                    int i2 = getSDKReferenceNumber + 21;
                    getSDKTransactionID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                    if (i2 % 2 != 0) {
                        throw null;
                    }
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }

            /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
            public static int m61hashCodeimpl(List<? extends String> list) {
                int i = getSDKTransactionID + 61;
                getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i % 2 == 0) {
                    list.hashCode();
                    throw null;
                }
                int iHashCode = list.hashCode();
                int i2 = getSDKTransactionID + 73;
                getSDKReferenceNumber = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i2 % 2 != 0) {
                    return iHashCode;
                }
                throw null;
            }

            public static void init$0() {
                $$a = new byte[]{16, 15, -73, -127, 24, -11, -49, 56, 22, -63, 62, 3, 20, -28, -10, 12, 14, 35, -12, 18, 10, -13, 7, 22, -6, 11, 4, -32, 0, 3, 20, -28, -10, 12, -5, 52, 5, -34, 0};
                $$b = 53;
            }

            public static void init$1() {
                $$c = new byte[]{63, -107, 81, -105};
                $$d = 71;
            }

            /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
            public static String m62toStringimpl(List<? extends String> list) {
                int i = getSDKTransactionID + 23;
                getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i2 = i % 2;
                String string = list.toString();
                if (i2 == 0) {
                    int i3 = 64 / 0;
                }
                return string;
            }

            public final boolean equals(Object obj) {
                int i = getSDKReferenceNumber + 43;
                getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i2 = i % 2;
                List<String> list = this.value;
                if (i2 != 0) {
                    m59equalsimpl(list, obj);
                    throw null;
                }
                boolean zM59equalsimpl = m59equalsimpl(list, obj);
                getSDKTransactionID = (getSDKReferenceNumber + FacebookMediationAdapter.ERROR_NULL_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return zM59equalsimpl;
            }

            public final List<String> getValue() {
                int i = getSDKReferenceNumber + 79;
                int i2 = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                getSDKTransactionID = i2;
                int i3 = i % 2;
                List<String> list = this.value;
                if (i3 != 0) {
                    throw null;
                }
                getSDKReferenceNumber = (i2 + 19) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return list;
            }

            public final int hashCode() {
                getSDKReferenceNumber = (getSDKTransactionID + 83) % UserVerificationMethods.USER_VERIFY_PATTERN;
                int iM61hashCodeimpl = m61hashCodeimpl(this.value);
                int i = getSDKReferenceNumber + 69;
                getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                if (i % 2 != 0) {
                    int i2 = 90 / 0;
                }
                return iM61hashCodeimpl;
            }

            public final String toString() {
                int i = getSDKTransactionID + 5;
                getSDKReferenceNumber = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                int i2 = i % 2;
                String strM62toStringimpl = m62toStringimpl(this.value);
                if (i2 == 0) {
                    int i3 = 13 / 0;
                }
                return strM62toStringimpl;
            }

            /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ List m63unboximpl() {
                int i = getSDKTransactionID + 63;
                int i2 = i % UserVerificationMethods.USER_VERIFY_PATTERN;
                getSDKReferenceNumber = i2;
                int i3 = i % 2;
                List<String> list = this.value;
                if (i3 == 0) {
                    int i4 = 12 / 0;
                }
                getSDKTransactionID = (i2 + 49) % UserVerificationMethods.USER_VERIFY_PATTERN;
                return list;
            }
        }
    }
}
