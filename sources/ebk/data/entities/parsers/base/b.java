package ebk.data.entities.parsers.base;

import kotlin.collections.builders.f;
import kotlin.collections.builders.g;
import kotlin.text.w;
import timber.log.c;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final f a;

    public b() {
        f fVar = new f();
        fVar.put("&lt;", "<");
        fVar.put("&gt;", ">");
        fVar.put("&quot;", "\"");
        fVar.put("&#x27;", "'");
        fVar.put("&#x2F;", "/");
        fVar.put("&#x5c;", "\\");
        this.a = fVar.b();
    }

    public static String b(String str) {
        if (str != null && str.length() != 0) {
            try {
                return String.valueOf(kotlin.math.a.e0(Double.parseDouble(str)));
            } catch (NumberFormatException e) {
                c.a.d(e);
            }
        }
        return "";
    }

    public final String a(String str) {
        if (str == null) {
            return "";
        }
        String strV = w.v(w.v(w.v(w.v(w.v(w.v(w.v(str, "&#8364;", "€", false), "&euro;", "€", false), "&sup2;", "²", false), "<br/>", "\n", false), "<br />", "\n", false), "&amp;", "&", false), "&sup3;", "³", false);
        f fVar = this.a;
        for (String str2 : (g) fVar.keySet()) {
            Object obj = fVar.get(str2);
            obj.getClass();
            strV = w.v(strV, str2, (String) obj, false);
        }
        return strV;
    }
}
