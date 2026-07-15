package ebk.ui.post_ad.exceptions;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends Throwable {
    public final String a;

    public a(String str, Throwable th) {
        super(null, th);
        this.a = str;
    }

    public a(String str, String str2, Throwable th) {
        super(str2, th);
        this.a = str;
    }
}
