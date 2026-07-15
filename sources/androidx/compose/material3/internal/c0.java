package androidx.compose.material3.internal;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {
    public final Locale a;
    public final LinkedHashMap b = new LinkedHashMap();

    public c0(Locale locale) {
        this.a = locale;
    }

    public abstract String a(long j, String str, Locale locale);

    public abstract b0 b(long j);

    public abstract i0 c(Locale locale);

    public abstract int d();

    public abstract f0 e(int i, int i2);

    public abstract f0 f(long j);

    public abstract f0 g(b0 b0Var);

    public abstract b0 h();

    public abstract List i();

    public abstract b0 j(String str, String str2, Locale locale);

    public abstract f0 k(f0 f0Var, int i);
}
