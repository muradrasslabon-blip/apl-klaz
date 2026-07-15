package androidx.window.layout;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements g {
    public static final b d;
    public static final b e;
    public static final b f;
    public static final b g;
    public static final b h;
    public static final b i;
    public final /* synthetic */ int b;
    public final Object c;

    static {
        int i2 = 0;
        d = new b("VERTICAL", i2);
        e = new b("HORIZONTAL", i2);
        int i3 = 1;
        f = new b("FLAT", i3);
        g = new b("HALF_OPENED", i3);
        int i4 = 2;
        h = new b("FOLD", i4);
        i = new b("HINGE", i4);
    }

    public b(l lVar, androidx.window.layout.adapter.a aVar, retrofit2.adapter.rxjava3.c cVar) {
        this.b = 3;
        this.c = aVar;
    }

    public String toString() {
        int i2 = this.b;
        Object obj = this.c;
        switch (i2) {
            case 0:
                return (String) obj;
            case 1:
                return (String) obj;
            case 2:
                return (String) obj;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ b(String str, int i2) {
        this.b = i2;
        this.c = str;
    }
}
