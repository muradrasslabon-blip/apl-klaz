package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import com.google.android.exoplayer2.util.v;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final b c = new b(new a[0]);
    public static final a d;
    public final int a;
    public final a[] b;

    static {
        int iMax = Math.max(0, 0);
        int[] iArrCopyOf = Arrays.copyOf(new int[0], iMax);
        Arrays.fill(iArrCopyOf, 0, iMax, 0);
        int iMax2 = Math.max(0, 0);
        long[] jArrCopyOf = Arrays.copyOf(new long[0], iMax2);
        Arrays.fill(jArrCopyOf, 0, iMax2, -9223372036854775807L);
        d = new a(0, iArrCopyOf, (Uri[]) Arrays.copyOf(new Uri[0], 0), jArrCopyOf);
    }

    public b(a[] aVarArr) {
        this.a = aVarArr.length;
        this.b = aVarArr;
    }

    public final a a(int i) {
        return i < 0 ? d : this.b[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        int i = v.a;
        return this.a == bVar.a && Arrays.equals(this.b, bVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + b0.q(this.a, 29791, 1, 961);
    }

    public final String toString() {
        return s.r("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[", "])");
    }
}
