package androidx.work.impl.model;

import androidx.camera.camera2.pipe.g1;
import androidx.work.OverwritingInputMerger;
import androidx.work.b0;
import androidx.work.c0;
import androidx.work.v;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {
    public final String a;
    public c0 b;
    public final String c;
    public final String d;
    public androidx.work.h e;
    public final androidx.work.h f;
    public final long g;
    public final long h;
    public final long i;
    public androidx.work.e j;
    public final int k;
    public final androidx.work.a l;
    public final long m;
    public long n;
    public final long o;
    public final long p;
    public boolean q;
    public final b0 r;
    public final int s;
    public final int t;
    public final long u;
    public final int v;
    public final int w;
    public String x;
    public final Boolean y;

    static {
        v.d("WorkSpec");
    }

    public /* synthetic */ o(String str, c0 c0Var, String str2, String str3, androidx.work.h hVar, androidx.work.h hVar2, long j, long j2, long j3, androidx.work.e eVar, int i, androidx.work.a aVar, long j4, long j5, long j6, long j7, boolean z, b0 b0Var, int i2, long j8, int i3, int i4, String str4, Boolean bool, int i5) {
        this(str, (i5 & 2) != 0 ? c0.ENQUEUED : c0Var, str2, (i5 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3, (i5 & 16) != 0 ? androidx.work.h.b : hVar, (i5 & 32) != 0 ? androidx.work.h.b : hVar2, (i5 & 64) != 0 ? 0L : j, (i5 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? 0L : j2, (i5 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? 0L : j3, (i5 & 512) != 0 ? androidx.work.e.j : eVar, (i5 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? 0 : i, (i5 & APSEvent.EXCEPTION_LOG_SIZE) != 0 ? androidx.work.a.EXPONENTIAL : aVar, (i5 & 4096) != 0 ? 30000L : j4, (i5 & 8192) != 0 ? -1L : j5, (i5 & 16384) == 0 ? j6 : 0L, (32768 & i5) != 0 ? -1L : j7, (65536 & i5) != 0 ? false : z, (131072 & i5) != 0 ? b0.RUN_AS_NON_EXPEDITED_WORK_REQUEST : b0Var, (262144 & i5) != 0 ? 0 : i2, 0, (1048576 & i5) != 0 ? Long.MAX_VALUE : j8, (2097152 & i5) != 0 ? 0 : i3, (4194304 & i5) != 0 ? -256 : i4, (8388608 & i5) != 0 ? null : str4, (i5 & 16777216) != 0 ? Boolean.FALSE : bool);
    }

    public static o b(o oVar, String str, androidx.work.h hVar) {
        String str2 = oVar.a;
        c0 c0Var = oVar.b;
        String str3 = oVar.d;
        androidx.work.h hVar2 = oVar.f;
        long j = oVar.g;
        long j2 = oVar.h;
        long j3 = oVar.i;
        androidx.work.e eVar = oVar.j;
        int i = oVar.k;
        androidx.work.a aVar = oVar.l;
        long j4 = oVar.m;
        long j5 = oVar.n;
        long j6 = oVar.o;
        long j7 = oVar.p;
        boolean z = oVar.q;
        b0 b0Var = oVar.r;
        int i2 = oVar.s;
        int i3 = oVar.t;
        long j8 = oVar.u;
        int i4 = oVar.v;
        int i5 = oVar.w;
        String str4 = oVar.x;
        Boolean bool = oVar.y;
        oVar.getClass();
        str2.getClass();
        c0Var.getClass();
        str3.getClass();
        hVar2.getClass();
        eVar.getClass();
        aVar.getClass();
        b0Var.getClass();
        return new o(str2, c0Var, str, str3, hVar, hVar2, j, j2, j3, eVar, i, aVar, j4, j5, j6, j7, z, b0Var, i2, i3, j8, i4, i5, str4, bool);
    }

    public final long a() {
        c0 c0Var = this.b;
        c0 c0Var2 = c0.ENQUEUED;
        int i = this.k;
        boolean z = c0Var == c0Var2 && i > 0;
        long j = this.n;
        boolean zC = c();
        androidx.work.a aVar = this.l;
        aVar.getClass();
        long j2 = this.u;
        int i2 = this.s;
        if (j2 != Long.MAX_VALUE && zC) {
            if (i2 != 0) {
                long j3 = j + 900000;
                if (j2 < j3) {
                    return j3;
                }
            }
            return j2;
        }
        if (z) {
            androidx.work.a aVar2 = androidx.work.a.LINEAR;
            long j4 = this.m;
            long jScalb = aVar == aVar2 ? j4 * ((long) i) : (long) Math.scalb(j4, i - 1);
            if (jScalb > 18000000) {
                jScalb = 18000000;
            }
            return j + jScalb;
        }
        long j5 = this.g;
        if (!zC) {
            if (j == -1) {
                return Long.MAX_VALUE;
            }
            return j + j5;
        }
        long j6 = this.h;
        long j7 = i2 == 0 ? j + j5 : j + j6;
        long j8 = this.i;
        return (j8 == j6 || i2 != 0) ? j7 : (j6 - j8) + j7;
    }

    public final boolean c() {
        return this.h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.jvm.internal.n.d(this.a, oVar.a) && this.b == oVar.b && kotlin.jvm.internal.n.d(this.c, oVar.c) && kotlin.jvm.internal.n.d(this.d, oVar.d) && kotlin.jvm.internal.n.d(this.e, oVar.e) && kotlin.jvm.internal.n.d(this.f, oVar.f) && this.g == oVar.g && this.h == oVar.h && this.i == oVar.i && kotlin.jvm.internal.n.d(this.j, oVar.j) && this.k == oVar.k && this.l == oVar.l && this.m == oVar.m && this.n == oVar.n && this.o == oVar.o && this.p == oVar.p && this.q == oVar.q && this.r == oVar.r && this.s == oVar.s && this.t == oVar.t && this.u == oVar.u && this.v == oVar.v && this.w == oVar.w && kotlin.jvm.internal.n.d(this.x, oVar.x) && kotlin.jvm.internal.n.d(this.y, oVar.y);
    }

    public final int hashCode() {
        int iC = androidx.appcompat.app.s.c(this.w, androidx.appcompat.app.s.c(this.v, g1.a(androidx.appcompat.app.s.c(this.t, androidx.appcompat.app.s.c(this.s, (this.r.hashCode() + androidx.appcompat.app.s.e(g1.a(g1.a(g1.a(g1.a((this.l.hashCode() + androidx.appcompat.app.s.c(this.k, (this.j.hashCode() + g1.a(g1.a(g1.a((this.f.hashCode() + ((this.e.hashCode() + g1.c(g1.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d)) * 31)) * 31, 31, this.g), 31, this.h), 31, this.i)) * 31, 31)) * 31, 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q)) * 31, 31), 31), 31, this.u), 31), 31);
        String str = this.x;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.y;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return androidx.appcompat.app.s.v(new StringBuilder("{WorkSpec: "), this.a, '}');
    }

    public o(String str, c0 c0Var, String str2, String str3, androidx.work.h hVar, androidx.work.h hVar2, long j, long j2, long j3, androidx.work.e eVar, int i, androidx.work.a aVar, long j4, long j5, long j6, long j7, boolean z, b0 b0Var, int i2, int i3, long j8, int i4, int i5, String str4, Boolean bool) {
        str.getClass();
        c0Var.getClass();
        str2.getClass();
        str3.getClass();
        hVar.getClass();
        hVar2.getClass();
        eVar.getClass();
        aVar.getClass();
        b0Var.getClass();
        this.a = str;
        this.b = c0Var;
        this.c = str2;
        this.d = str3;
        this.e = hVar;
        this.f = hVar2;
        this.g = j;
        this.h = j2;
        this.i = j3;
        this.j = eVar;
        this.k = i;
        this.l = aVar;
        this.m = j4;
        this.n = j5;
        this.o = j6;
        this.p = j7;
        this.q = z;
        this.r = b0Var;
        this.s = i2;
        this.t = i3;
        this.u = j8;
        this.v = i4;
        this.w = i5;
        this.x = str4;
        this.y = bool;
    }
}
