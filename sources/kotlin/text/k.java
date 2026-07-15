package kotlin.text;

import java.util.List;
import java.util.regex.Matcher;
import kotlin.collections.t0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements j {
    public final Matcher a;
    public final CharSequence b;
    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.l c;
    public t0 d;

    public k(Matcher matcher, CharSequence charSequence) {
        charSequence.getClass();
        this.a = matcher;
        this.b = charSequence;
        this.c = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.l(this, 1);
    }

    public final List a() {
        if (this.d == null) {
            this.d = new t0(this);
        }
        t0 t0Var = this.d;
        t0Var.getClass();
        return t0Var;
    }

    public final kotlin.ranges.f b() {
        Matcher matcher = this.a;
        return io.ktor.util.r.r(matcher.start(), matcher.end());
    }

    public final String c() {
        String strGroup = this.a.group();
        strGroup.getClass();
        return strGroup;
    }

    public final k d() {
        Matcher matcher = this.a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        matcher2.getClass();
        return io.ktor.websocket.a.a(matcher2, iEnd, charSequence);
    }
}
