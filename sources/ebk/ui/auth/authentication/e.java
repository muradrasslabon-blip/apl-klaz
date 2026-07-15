package ebk.ui.auth.authentication;

import kotlin.text.m;
import kotlin.text.n;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e {
    public static final m a = new m("(([0-9]([\\w\\W_]?)){9,10})");
    public static final m b;
    public static final m c;
    public static final m d;
    public static final m e;

    static {
        n nVar = n.IGNORE_CASE;
        b = new m("(\\@|ar[o0]baz|ar[o0]baze|ar[o0]bas|ar[o0]base|gmail|yah[o0][o0]|[o0]utl[o0][o0]k|h[o0]tmail|\\.at|at\\.|at sign|(p[o0]int|d[o0]t(fr|c[o0]m|net|[o0]rg)))", nVar);
        c = new m("(gmail|yah[o0]|[o0]utl[o0]k|h[o0]tmail|live).{0,6}(c[o0]m|de|fr|net|[o0]rg)", nVar);
        d = new m(".{1,256}(\\@|arobaz|arobaze|ar0baze|ar0baz).{0,64}((\\.|point|p0int).{0,25})", nVar);
        e = new m(".?[kK].?[lLI1].?[aëeE].?[iIl1].?[nN].?[@äaAeE].?[nN].?[zZs].?[@aAëeE].?[iIl1].?[gG].?[eEë].?[nN].?|.?[kK].?A.?");
    }

    public static j a(String str) {
        return x.K(str) ? j.EMPTY : str.length() < 2 ? j.TOO_SHORT : str.length() > 30 ? j.TOO_LONG : a.a(str) ? j.PHONE_NUMBER_DETECTED : (d.a(str) | c.a(str)) | b.a(str) ? j.EMAIL_DETECTED : e.a(str) ? j.KA_DETECTED : j.VALID;
    }
}
