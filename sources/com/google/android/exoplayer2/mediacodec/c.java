package com.google.android.exoplayer2.mediacodec;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.v;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public c(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.e = z;
        this.f = z2;
        this.g = com.google.android.exoplayer2.util.k.h(str2);
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(v.e(i, widthAlignment) * widthAlignment, v.e(i2, heightAlignment) * heightAlignment);
        int i3 = point.x;
        int i4 = point.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i3, i4) : videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.mediacodec.c g(java.lang.String r7, java.lang.String r8, java.lang.String r9, android.media.MediaCodecInfo.CodecCapabilities r10, boolean r11) {
        /*
            com.google.android.exoplayer2.mediacodec.c r0 = new com.google.android.exoplayer2.mediacodec.c
            r1 = 0
            r2 = 1
            if (r10 == 0) goto L3d
            int r3 = com.google.android.exoplayer2.util.v.a
            r4 = 19
            if (r3 < r4) goto L3d
            java.lang.String r4 = "adaptive-playback"
            boolean r4 = r10.isFeatureSupported(r4)
            if (r4 == 0) goto L3d
            r4 = 22
            if (r3 > r4) goto L3b
            java.lang.String r3 = com.google.android.exoplayer2.util.v.d
            java.lang.String r4 = "ODROID-XU3"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L2a
            java.lang.String r4 = "Nexus 10"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L3b
        L2a:
            java.lang.String r3 = "OMX.Exynos.AVC.Decoder"
            boolean r3 = r3.equals(r7)
            if (r3 != 0) goto L3d
            java.lang.String r3 = "OMX.Exynos.AVC.Decoder.secure"
            boolean r3 = r3.equals(r7)
            if (r3 == 0) goto L3b
            goto L3d
        L3b:
            r5 = r2
            goto L3e
        L3d:
            r5 = r1
        L3e:
            r3 = 21
            if (r10 == 0) goto L4c
            int r4 = com.google.android.exoplayer2.util.v.a
            if (r4 < r3) goto L4c
            java.lang.String r4 = "tunneled-playback"
            boolean r4 = r10.isFeatureSupported(r4)
        L4c:
            if (r11 != 0) goto L63
            if (r10 == 0) goto L5d
            int r11 = com.google.android.exoplayer2.util.v.a
            if (r11 < r3) goto L5d
            java.lang.String r11 = "secure-playback"
            boolean r11 = r10.isFeatureSupported(r11)
            if (r11 == 0) goto L5d
            goto L63
        L5d:
            r6 = r1
            r2 = r8
            r3 = r9
            r4 = r10
            r1 = r7
            goto L68
        L63:
            r6 = r2
            r1 = r7
            r3 = r9
            r4 = r10
            r2 = r8
        L68:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.c.g(java.lang.String, java.lang.String, java.lang.String, android.media.MediaCodecInfo$CodecCapabilities, boolean):com.google.android.exoplayer2.mediacodec.c");
    }

    public final com.google.android.exoplayer2.decoder.d b(Format format, Format format2) {
        Format format3;
        Format format4;
        int i = !v.a(format.l, format2.l) ? 8 : 0;
        if (this.g) {
            if (format.t != format2.t) {
                i |= UserVerificationMethods.USER_VERIFY_ALL;
            }
            if (!this.e && (format.q != format2.q || format.r != format2.r)) {
                i |= 512;
            }
            if (!v.a(format.x, format2.x)) {
                i |= APSEvent.EXCEPTION_LOG_SIZE;
            }
            if (v.d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.a) && !format.b(format2)) {
                i |= 2;
            }
            if (i == 0) {
                return new com.google.android.exoplayer2.decoder.d(this.a, format, format2, format.b(format2) ? 3 : 2, 0);
            }
            format3 = format;
            format4 = format2;
        } else {
            format3 = format;
            format4 = format2;
            if (format3.y != format4.y) {
                i |= 4096;
            }
            if (format3.z != format4.z) {
                i |= 8192;
            }
            if (format3.A != format4.A) {
                i |= 16384;
            }
            String str = this.b;
            if (i == 0 && "audio/mp4a-latm".equals(str)) {
                Pair pairC = i.c(format3);
                Pair pairC2 = i.c(format4);
                if (pairC != null && pairC2 != null) {
                    int iIntValue = ((Integer) pairC.first).intValue();
                    int iIntValue2 = ((Integer) pairC2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new com.google.android.exoplayer2.decoder.d(this.a, format3, format4, 3, 0);
                    }
                }
            }
            if (!format3.b(format4)) {
                i |= 32;
            }
            if ("audio/opus".equals(str)) {
                i |= 2;
            }
            if (i == 0) {
                return new com.google.android.exoplayer2.decoder.d(this.a, format3, format4, 1, 0);
            }
        }
        return new com.google.android.exoplayer2.decoder.d(this.a, format3, format4, 0, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(com.google.android.exoplayer2.Format r20) {
        /*
            Method dump skipped, instruction units count: 671
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.c.c(com.google.android.exoplayer2.Format):boolean");
    }

    public final boolean d(Format format) {
        if (this.g) {
            return this.e;
        }
        Pair pairC = i.c(format);
        return pairC != null && ((Integer) pairC.first).intValue() == 42;
    }

    public final boolean e(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            f("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            f("sizeAndRate.vCaps");
            return false;
        }
        if (a(videoCapabilities, i, i2, d)) {
            return true;
        }
        if (i < i2) {
            String str = this.a;
            if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(v.b)) && a(videoCapabilities, i2, i, d)) {
                StringBuilder sb = new StringBuilder(69);
                sb.append("sizeAndRate.rotated, ");
                sb.append(i);
                sb.append("x");
                sb.append(i2);
                sb.append("x");
                sb.append(d);
                String string = sb.toString();
                new StringBuilder(com.adyen.checkout.components.core.internal.data.model.i.a(com.adyen.checkout.components.core.internal.data.model.i.a(com.adyen.checkout.components.core.internal.data.model.i.a(string.length() + 25, str), this.b), v.e));
                return true;
            }
        }
        StringBuilder sb2 = new StringBuilder(69);
        sb2.append("sizeAndRate.support, ");
        sb2.append(i);
        sb2.append("x");
        sb2.append(i2);
        sb2.append("x");
        sb2.append(d);
        f(sb2.toString());
        return false;
    }

    public final void f(String str) {
        new StringBuilder(com.adyen.checkout.components.core.internal.data.model.i.a(com.adyen.checkout.components.core.internal.data.model.i.a(com.adyen.checkout.components.core.internal.data.model.i.a(str.length() + 20, this.a), this.b), v.e));
    }

    public final String toString() {
        return this.a;
    }
}
