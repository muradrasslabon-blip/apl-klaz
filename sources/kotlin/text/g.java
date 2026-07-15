package kotlin.text;

import androidx.camera.camera2.adapter.b0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g {
    public static final g d;
    public final boolean a;
    public final e b;
    public final f c;

    static {
        e eVar = e.a;
        f fVar = f.b;
        d = new g(false, eVar, fVar);
        new g(true, eVar, fVar);
    }

    public g(boolean z, e eVar, f fVar) {
        eVar.getClass();
        fVar.getClass();
        this.a = z;
        this.b = eVar;
        this.c = fVar;
    }

    public final String toString() {
        StringBuilder sbF = b0.f("HexFormat(\n    upperCase = ");
        sbF.append(this.a);
        sbF.append(",\n    bytes = BytesHexFormat(\n");
        this.b.a("        ", sbF);
        sbF.append('\n');
        sbF.append("    ),");
        sbF.append('\n');
        sbF.append("    number = NumberHexFormat(");
        sbF.append('\n');
        this.c.a("        ", sbF);
        sbF.append('\n');
        sbF.append("    )");
        sbF.append('\n');
        sbF.append(")");
        return sbF.toString();
    }
}
