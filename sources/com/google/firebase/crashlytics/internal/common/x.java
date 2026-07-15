package com.google.firebase.crashlytics.internal.common;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class x implements io.reactivex.rxjava3.functions.c, kotlinx.datetime.internal.format.parser.g {
    public String a;

    public x(String str, int i) {
        switch (i) {
            case 2:
                str.getClass();
                this.a = str;
                break;
            default:
                this.a = str;
                break;
        }
    }

    @Override // kotlinx.datetime.internal.format.parser.g
    public String e() {
        return androidx.appcompat.app.s.v(new StringBuilder("expected '"), this.a, '\'');
    }

    @Override // io.reactivex.rxjava3.functions.c
    public boolean test(Object obj) {
        ebk.ui.msgbox.user_rating.b bVar = (ebk.ui.msgbox.user_rating.b) obj;
        bVar.getClass();
        return bVar.a.equals(this.a);
    }
}
