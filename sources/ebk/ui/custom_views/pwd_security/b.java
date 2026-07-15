package ebk.ui.custom_views.pwd_security;

import kotlin.text.m;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public static final m a = new m(".*[A-ZÄÖÜ]+.*");
    public static final m b = new m(".*[a-zäöüß]+.*");
    public static final m c = new m(".*[^A-Za-z0-9äöüÄÖÜß].*");
    public static final m d = new m(".*\\d.*");

    public static c a(String str) {
        str.getClass();
        return new c(str.length() > 7, a.f(str), b.f(str), c.f(str), d.f(str), a.NOT_COMPROMISED);
    }
}
