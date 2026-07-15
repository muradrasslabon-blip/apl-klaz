package com.adyen.checkout.card.internal.data.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static i a(String str) {
        str.getClass();
        i iVar = i.REQUIRED;
        if (str.equals(iVar.a())) {
            return iVar;
        }
        i iVar2 = i.OPTIONAL;
        if (str.equals(iVar2.a())) {
            return iVar2;
        }
        i iVar3 = i.HIDDEN;
        if (str.equals(iVar3.a())) {
            return iVar3;
        }
        com.google.gson.internal.b.n("No CvcPolicy matches the value of: ".concat(str));
        return null;
    }
}
