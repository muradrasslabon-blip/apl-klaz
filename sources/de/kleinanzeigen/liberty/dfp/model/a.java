package de.kleinanzeigen.liberty.dfp.model;

import de.kleinanzeigen.liberty.model.b;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements b {
    public String a;

    @Override // de.kleinanzeigen.liberty.model.b
    public final String getData() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{\n");
        sb.append("info = ".concat(this.a));
        sb.append('\n');
        sb.append("adType = " + de.kleinanzeigen.liberty.model.a.DFP);
        sb.append('\n');
        sb.append("data = ".concat(this.a));
        sb.append("\n}\n");
        return sb.toString();
    }
}
