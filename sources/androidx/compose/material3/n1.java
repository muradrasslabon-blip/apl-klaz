package androidx.compose.material3;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n1 {
    public final kotlin.ranges.f a;
    public final l8 b;
    public final androidx.compose.material3.internal.i0 c;
    public final v1 d;
    public final String e;
    public final String f;
    public final String g;

    public n1(kotlin.ranges.f fVar, l8 l8Var, androidx.compose.material3.internal.i0 i0Var, v1 v1Var, String str, String str2, String str3) {
        this.a = fVar;
        this.b = l8Var;
        this.c = i0Var;
        this.d = v1Var;
        this.e = str;
        this.f = str2;
        this.g = str3;
    }

    public final String a(androidx.compose.material3.internal.b0 b0Var, Locale locale) {
        if (b0Var == null) {
            String upperCase = this.c.a.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            Object[] objArrCopyOf = Arrays.copyOf(new Object[]{upperCase}, 1);
            return String.format(this.e, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        }
        long j = b0Var.d;
        int i = b0Var.a;
        kotlin.ranges.f fVar = this.a;
        if (!fVar.b(i)) {
            Object[] objArrCopyOf2 = Arrays.copyOf(new Object[]{f0.a(fVar.a, locale), f0.a(fVar.b, locale)}, 2);
            return String.format(this.f, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
        }
        l8 l8Var = this.b;
        l8Var.getClass();
        if (l8Var.a(j)) {
            return "";
        }
        Object[] objArrCopyOf3 = Arrays.copyOf(new Object[]{this.d.a(Long.valueOf(j), locale, false)}, 1);
        return String.format(this.g, Arrays.copyOf(objArrCopyOf3, objArrCopyOf3.length));
    }
}
