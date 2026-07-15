package com.confiant.android.sdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class p {
    public static final p b = new p(new o[0]);
    public final o[] a;

    public p(o[] oVarArr) {
        oVarArr.getClass();
        this.a = oVarArr;
    }

    public final boolean a(String str) {
        if (str == null) {
            return false;
        }
        for (o oVar : this.a) {
            oVar.getClass();
            if (oVar.a.matcher(str).find()) {
                return true;
            }
        }
        return false;
    }
}
