package com.braze.triggers.events;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends i {
    public final String e;
    public final String f;

    public d(String str, String str2) {
        this.e = i.a(str);
        this.f = str2;
    }

    @Override // com.braze.triggers.events.b
    public final String a() {
        return "iam_click";
    }

    public d(String str) {
        this.e = i.a(str);
    }
}
