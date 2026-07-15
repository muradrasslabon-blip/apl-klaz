package com.google.android.exoplayer2.trackselection;

import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.m;
import com.google.android.exoplayer2.util.v;
import com.google.android.exoplayer2.y;
import com.google.common.collect.a1;
import com.google.common.collect.w;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public static final int[] f = new int[0];
    public static final a1 g = new w(new androidx.browser.trusted.c(15));
    public static final a1 h = new w(new androidx.browser.trusted.c(16));
    public y a;
    public m b;
    public j c;
    public final com.adyen.checkout.sessions.core.internal.data.model.c d;
    public final AtomicReference e;

    public h(Context context) {
        com.adyen.checkout.sessions.core.internal.data.model.c cVar = new com.adyen.checkout.sessions.core.internal.data.model.c(7);
        Parcelable.Creator<DefaultTrackSelector$Parameters> creator = DefaultTrackSelector$Parameters.CREATOR;
        DefaultTrackSelector$Parameters defaultTrackSelector$Parameters = new DefaultTrackSelector$Parameters(new e(context));
        this.d = cVar;
        this.e = new AtomicReference(defaultTrackSelector$Parameters);
    }

    public static int a(Format format, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(format.c)) {
            return 4;
        }
        String strF = f(str);
        String strF2 = f(format.c);
        if (strF2 == null || strF == null) {
            return (z && strF2 == null) ? 1 : 0;
        }
        if (strF2.startsWith(strF) || strF.startsWith(strF2)) {
            return 3;
        }
        int i = v.a;
        return strF2.split("-", 2)[0].equals(strF.split("-", 2)[0]) ? 2 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList c(com.google.android.exoplayer2.source.TrackGroup r16, int r17, int r18, boolean r19) {
        /*
            r0 = r16
            r1 = r17
            r2 = r18
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r0.a
            com.google.android.exoplayer2.Format[] r0 = r0.b
            r3.<init>(r4)
            r5 = 0
            r6 = r5
        L11:
            if (r6 >= r4) goto L1d
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            r3.add(r7)
            int r6 = r6 + 1
            goto L11
        L1d:
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r6) goto La8
            if (r2 != r6) goto L26
            goto La8
        L26:
            r7 = r5
            r8 = r6
        L28:
            r9 = 1
            if (r7 >= r4) goto L7c
            r10 = r0[r7]
            int r11 = r10.q
            int r12 = r10.r
            if (r11 <= 0) goto L79
            if (r12 <= 0) goto L79
            if (r19 == 0) goto L45
            if (r11 <= r12) goto L3b
            r13 = r9
            goto L3c
        L3b:
            r13 = r5
        L3c:
            if (r1 <= r2) goto L3f
            goto L40
        L3f:
            r9 = r5
        L40:
            if (r13 == r9) goto L45
            r9 = r1
            r13 = r2
            goto L47
        L45:
            r13 = r1
            r9 = r2
        L47:
            int r14 = r11 * r9
            int r15 = r12 * r13
            if (r14 < r15) goto L57
            android.graphics.Point r9 = new android.graphics.Point
            int r11 = com.google.android.exoplayer2.util.v.e(r15, r11)
            r9.<init>(r13, r11)
            goto L61
        L57:
            android.graphics.Point r11 = new android.graphics.Point
            int r13 = com.google.android.exoplayer2.util.v.e(r14, r12)
            r11.<init>(r13, r9)
            r9 = r11
        L61:
            int r10 = r10.q
            int r11 = r10 * r12
            int r13 = r9.x
            float r13 = (float) r13
            r14 = 1065017672(0x3f7ae148, float:0.98)
            float r13 = r13 * r14
            int r13 = (int) r13
            if (r10 < r13) goto L79
            int r9 = r9.y
            float r9 = (float) r9
            float r9 = r9 * r14
            int r9 = (int) r9
            if (r12 < r9) goto L79
            if (r11 >= r8) goto L79
            r8 = r11
        L79:
            int r7 = r7 + 1
            goto L28
        L7c:
            if (r8 == r6) goto La8
            int r1 = r3.size()
            int r1 = r1 - r9
        L83:
            if (r1 < 0) goto La8
            java.lang.Object r2 = r3.get(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r2 = r0[r2]
            int r4 = r2.q
            r5 = -1
            if (r4 == r5) goto L9d
            int r2 = r2.r
            if (r2 != r5) goto L9b
            goto L9d
        L9b:
            int r4 = r4 * r2
            goto L9e
        L9d:
            r4 = r5
        L9e:
            if (r4 == r5) goto La2
            if (r4 <= r8) goto La5
        La2:
            r3.remove(r1)
        La5:
            int r1 = r1 + (-1)
            goto L83
        La8:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.trackselection.h.c(com.google.android.exoplayer2.source.TrackGroup, int, int, boolean):java.util.ArrayList");
    }

    public static boolean d(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return z && i2 == 3;
        }
        return true;
    }

    public static boolean e(Format format, String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        if ((format.e & 16384) == 0 && d(i, false) && (i & i2) != 0 && ((str == null || v.a(format.l, str)) && (((i11 = format.q) == -1 || (i7 <= i11 && i11 <= i3)) && ((i12 = format.r) == -1 || (i8 <= i12 && i12 <= i4))))) {
            float f2 = format.s;
            if ((f2 == -1.0f || (i9 <= f2 && f2 <= i5)) && (i13 = format.h) != -1 && i10 <= i13 && i13 <= i6) {
                return true;
            }
        }
        return false;
    }

    public static String f(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public final DefaultTrackSelector$Parameters b() {
        return (DefaultTrackSelector$Parameters) this.e.get();
    }

    public final void g(e eVar) {
        y yVar;
        DefaultTrackSelector$Parameters defaultTrackSelector$Parameters = new DefaultTrackSelector$Parameters(eVar);
        if (((DefaultTrackSelector$Parameters) this.e.getAndSet(defaultTrackSelector$Parameters)).equals(defaultTrackSelector$Parameters) || (yVar = this.a) == null) {
            return;
        }
        yVar.g.c(10);
    }
}
