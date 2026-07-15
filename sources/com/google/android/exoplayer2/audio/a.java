package com.google.android.exoplayer2.audio;

import android.util.Log;
import androidx.compose.animation.core.c2;
import com.adjust.sdk.Constants;
import com.amazon.aps.shared.analytics.APSEvent;
import com.amazon.device.ads.DtbConstants;
import com.facebook.ads.AdError;
import com.google.android.exoplayer2.ParserException;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final int[] a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    public static final int[] c = {1, 2, 3, 6};
    public static final int[] d = {48000, 44100, 32000};
    public static final int[] e = {24000, 22050, 16000};
    public static final int[] f = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] g = {32, 40, 48, 56, 64, 80, 96, 112, UserVerificationMethods.USER_VERIFY_PATTERN, 160, 192, 224, UserVerificationMethods.USER_VERIFY_HANDPRINT, DtbConstants.DEFAULT_PLAYER_WIDTH, 384, 448, 512, 576, 640};
    public static final int[] h = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    public static final int[] i = {AdError.CACHE_ERROR_CODE, AdError.SERVER_ERROR_CODE, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, DtbConstants.DEFAULT_PLAYER_HEIGHT, Constants.MINIMAL_ERROR_STATUS_CODE, Constants.MINIMAL_ERROR_STATUS_CODE, APSEvent.EXCEPTION_LOG_SIZE};
    public static final int[] j = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    public static final int[] k = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    public static final int[] l = {64, 112, UserVerificationMethods.USER_VERIFY_PATTERN, 192, 224, UserVerificationMethods.USER_VERIFY_HANDPRINT, 384, 448, 512, 640, 768, 896, UserVerificationMethods.USER_VERIFY_ALL, 1152, 1280, 1536, 1920, APSEvent.EXCEPTION_LOG_SIZE, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    public static final String[] m = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
    public static final int[] n = {44100, 48000, 32000};
    public static final int[] o = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    public static final int[] p = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    public static final int[] q = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    public static final int[] r = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    public static final int[] s = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    public static ArrayList a(byte[] bArr) {
        long j2 = (((long) (((bArr[11] & 255) << 8) | (bArr[10] & 255))) * 1000000000) / 48000;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j2).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static int b(int i2, int i3) {
        int i4 = i3 / 2;
        if (i2 < 0 || i2 >= 3 || i3 < 0 || i4 >= 19) {
            return -1;
        }
        int i5 = d[i2];
        if (i5 == 44100) {
            return androidx.camera.camera2.adapter.b0.w(i3, 2, h[i4], 2);
        }
        int i6 = g[i4];
        return i5 == 32000 ? i6 * 6 : i6 * 4;
    }

    public static void c(int i2, com.google.android.exoplayer2.text.cea.f fVar) {
        fVar.v(7);
        byte[] bArr = fVar.a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i2 >> 16) & 255);
        bArr[5] = (byte) ((i2 >> 8) & 255);
        bArr[6] = (byte) (i2 & 255);
    }

    public static int d(int i2) {
        if (i2 == 2) {
            return 10;
        }
        if (i2 == 5) {
            return 11;
        }
        if (i2 == 29) {
            return 12;
        }
        if (i2 == 42) {
            return 16;
        }
        if (i2 != 22) {
            return i2 != 23 ? 0 : 15;
        }
        return 1073741824;
    }

    public static int e(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i7 = n[i6];
        if (i3 == 2) {
            i7 /= 2;
        } else if (i3 == 0) {
            i7 /= 4;
        }
        int i8 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            return ((((i3 == 3 ? o[i5 - 1] : p[i5 - 1]) * 12) / i7) + i8) * 4;
        }
        int i9 = i3 == 3 ? i4 == 2 ? q[i5 - 1] : r[i5 - 1] : s[i5 - 1];
        if (i3 == 3) {
            return androidx.compose.material.c.B(i9, 144, i7, i8);
        }
        return androidx.compose.material.c.B(i4 == 1 ? 72 : 144, i9, i7, i8);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.audio.b f(com.google.android.exoplayer2.extractor.w r9) {
        /*
            r0 = 16
            int r1 = r9.h(r0)
            int r0 = r9.h(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r9.h(r0)
            r2 = 7
            goto L19
        L18:
            r2 = r3
        L19:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L21
            int r0 = r0 + 2
        L21:
            r1 = 2
            int r2 = r9.h(r1)
            r4 = 3
            if (r2 != r4) goto L32
        L29:
            r9.h(r1)
            boolean r2 = r9.g()
            if (r2 != 0) goto L29
        L32:
            r2 = 10
            int r2 = r9.h(r2)
            boolean r5 = r9.g()
            if (r5 == 0) goto L47
            int r5 = r9.h(r4)
            if (r5 <= 0) goto L47
            r9.q(r1)
        L47:
            boolean r5 = r9.g()
            r6 = 44100(0xac44, float:6.1797E-41)
            r7 = 48000(0xbb80, float:6.7262E-41)
            if (r5 == 0) goto L55
            r5 = r7
            goto L56
        L55:
            r5 = r6
        L56:
            int r9 = r9.h(r3)
            int[] r8 = com.google.android.exoplayer2.audio.a.i
            if (r5 != r6) goto L65
            r6 = 13
            if (r9 != r6) goto L65
            r9 = r8[r9]
            goto L93
        L65:
            if (r5 != r7) goto L92
            r6 = 14
            if (r9 >= r6) goto L92
            r6 = r8[r9]
            int r2 = r2 % 5
            r7 = 8
            r8 = 1
            if (r2 == r8) goto L8b
            r8 = 11
            if (r2 == r1) goto L86
            if (r2 == r4) goto L8b
            if (r2 == r3) goto L7d
            goto L90
        L7d:
            if (r9 == r4) goto L83
            if (r9 == r7) goto L83
            if (r9 != r8) goto L90
        L83:
            int r9 = r6 + 1
            goto L93
        L86:
            if (r9 == r7) goto L83
            if (r9 != r8) goto L90
            goto L83
        L8b:
            if (r9 == r4) goto L83
            if (r9 != r7) goto L90
            goto L83
        L90:
            r9 = r6
            goto L93
        L92:
            r9 = 0
        L93:
            com.google.android.exoplayer2.audio.b r1 = new com.google.android.exoplayer2.audio.b
            r1.<init>(r5, r0, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.a.f(com.google.android.exoplayer2.extractor.w):com.google.android.exoplayer2.audio.b");
    }

    public static c2 g(com.google.android.exoplayer2.extractor.w wVar, boolean z) throws ParserException {
        int iH;
        int iH2;
        int iH3 = wVar.h(5);
        if (iH3 == 31) {
            iH3 = wVar.h(6) + 32;
        }
        int i2 = 4;
        int iH4 = wVar.h(4);
        int[] iArr = a;
        if (iH4 == 15) {
            iH = wVar.h(24);
        } else {
            if (iH4 >= 13) {
                throw ParserException.a(null, null);
            }
            iH = iArr[iH4];
        }
        int iH5 = wVar.h(4);
        StringBuilder sb = new StringBuilder(19);
        sb.append("mp4a.40.");
        sb.append(iH3);
        String string = sb.toString();
        if (iH3 == 5 || iH3 == 29) {
            int iH6 = wVar.h(4);
            if (iH6 == 15) {
                iH2 = wVar.h(24);
            } else {
                if (iH6 >= 13) {
                    throw ParserException.a(null, null);
                }
                iH2 = iArr[iH6];
            }
            iH = iH2;
            int iH7 = wVar.h(5);
            if (iH7 == 31) {
                iH7 = wVar.h(6) + 32;
            }
            iH3 = iH7;
            if (iH3 == 22) {
                iH5 = wVar.h(4);
            }
        }
        if (z) {
            if (iH3 != 1 && iH3 != 2 && iH3 != 3 && iH3 != 4 && iH3 != 6 && iH3 != 7 && iH3 != 17) {
                switch (iH3) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb2 = new StringBuilder(42);
                        sb2.append("Unsupported audio object type: ");
                        sb2.append(iH3);
                        throw ParserException.b(sb2.toString());
                }
            }
            if (wVar.g()) {
                Log.w("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (wVar.g()) {
                wVar.q(14);
            }
            boolean zG = wVar.g();
            if (iH5 == 0) {
                com.google.gson.internal.b.d();
                return null;
            }
            if (iH3 == 6 || iH3 == 20) {
                wVar.q(3);
            }
            if (zG) {
                if (iH3 == 22) {
                    wVar.q(16);
                }
                if (iH3 == 17 || iH3 == 19 || iH3 == 20 || iH3 == 23) {
                    wVar.q(3);
                }
                wVar.q(1);
            }
            switch (iH3) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iH8 = wVar.h(2);
                    if (iH8 == 2 || iH8 == 3) {
                        StringBuilder sb3 = new StringBuilder(33);
                        sb3.append("Unsupported epConfig: ");
                        sb3.append(iH8);
                        throw ParserException.b(sb3.toString());
                    }
                    break;
            }
        }
        int i3 = b[iH5];
        if (i3 != -1) {
            return new c2(iH, i3, i2, string);
        }
        throw ParserException.a(null, null);
    }

    public static int h(int i2) {
        int i3;
        int i4;
        if ((i2 & (-2097152)) == -2097152 && (i3 = (i2 >>> 19) & 3) != 1 && (i4 = (i2 >>> 17) & 3) != 0) {
            int i5 = (i2 >>> 12) & 15;
            int i6 = (i2 >>> 10) & 3;
            if (i5 != 0 && i5 != 15 && i6 != 3) {
                if (i4 == 1) {
                    return i3 == 3 ? 1152 : 576;
                }
                if (i4 == 2) {
                    return 1152;
                }
                if (i4 == 3) {
                    return 384;
                }
                okhttp3.internal.f.m();
                return 0;
            }
        }
        return -1;
    }
}
