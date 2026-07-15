package ebk.ui.splash.welcome_message;

import java.util.List;
import kotlin.collections.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i {
    public static final List a;
    public static final List b;
    public static final d c;
    public static final d d;

    static {
        List listH = w.h("Hamburg", "Schleswig-Holstein", "Mecklenburg-Vorpommern", "Rostock", "Schwerin", "Kiel", "Flensburg");
        a = listH;
        List listH2 = w.h("Berlin", "Nordrhein-Westfalen", "Köln", "Düsseldorf", "Essen", "Bonn", "Leverkusen");
        b = listH2;
        c = new d(listH, "Moin{user_slot}");
        d = new d(listH2, "Tach{user_slot}");
    }
}
