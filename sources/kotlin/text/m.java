package kotlin.text;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements Serializable {
    public final Pattern a;

    public m(String str, n nVar) {
        str.getClass();
        nVar.getClass();
        int iA = nVar.a();
        Pattern patternCompile = Pattern.compile(str, (iA & 2) != 0 ? iA | 64 : iA);
        patternCompile.getClass();
        this.a = patternCompile;
    }

    public static k b(m mVar, String str) {
        mVar.getClass();
        str.getClass();
        Matcher matcher = mVar.a.matcher(str);
        matcher.getClass();
        return io.ktor.websocket.a.a(matcher, 0, str);
    }

    public static kotlin.io.i c(m mVar, CharSequence charSequence) {
        mVar.getClass();
        charSequence.getClass();
        if (charSequence.length() >= 0) {
            return new kotlin.io.i(2, new ebk.ui.user_profile.public_profile_badge_info.a(15, mVar, charSequence), l.a);
        }
        com.google.gson.internal.b.i(charSequence.length(), androidx.appcompat.app.s.z(0, "Start index out of bounds: ", ", input length: "));
        return null;
    }

    public final boolean a(CharSequence charSequence) {
        charSequence.getClass();
        return this.a.matcher(charSequence).find();
    }

    public final k d(int i, String str) {
        str.getClass();
        Matcher matcherRegion = this.a.matcher(str).useAnchoringBounds(false).useTransparentBounds(true).region(i, str.length());
        if (matcherRegion.lookingAt()) {
            return new k(matcherRegion, str);
        }
        return null;
    }

    public final k e(String str) {
        str.getClass();
        Matcher matcher = this.a.matcher(str);
        matcher.getClass();
        if (matcher.matches()) {
            return new k(matcher, str);
        }
        return null;
    }

    public final boolean f(CharSequence charSequence) {
        charSequence.getClass();
        return this.a.matcher(charSequence).matches();
    }

    public final String g(CharSequence charSequence, String str) {
        charSequence.getClass();
        String strReplaceAll = this.a.matcher(charSequence).replaceAll(str);
        strReplaceAll.getClass();
        return strReplaceAll;
    }

    public final String h(String str, Function1 function1) {
        str.getClass();
        function1.getClass();
        Matcher matcher = this.a.matcher(str);
        matcher.getClass();
        int i = 0;
        k kVarA = io.ktor.websocket.a.a(matcher, 0, str);
        if (kVarA == null) {
            return str.toString();
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append((CharSequence) str, i, kVarA.b().a);
            sb.append((CharSequence) function1.invoke(kVarA));
            i = kVarA.b().b + 1;
            kVarA = kVarA.d();
            if (i >= length) {
                break;
            }
        } while (kVarA != null);
        if (i < length) {
            sb.append((CharSequence) str, i, length);
        }
        return sb.toString();
    }

    public final List i(CharSequence charSequence, int i) {
        charSequence.getClass();
        x.Y(i);
        Matcher matcher = this.a.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return kotlin.collections.v.c(charSequence.toString());
        }
        int i2 = 10;
        if (i > 0 && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = i - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i3 >= 0 && arrayList.size() == i3) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    public final String toString() {
        String string = this.a.toString();
        string.getClass();
        return string;
    }

    public m(String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this.a = patternCompile;
    }
}
