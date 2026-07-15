package com.google.firebase.sessions;

import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p0 {
    public final b1 a;
    public final c1 b;

    public p0(b1 b1Var, c1 c1Var) {
        b1Var.getClass();
        c1Var.getClass();
        this.a = b1Var;
        this.b = c1Var;
    }

    public final k0 a(k0 k0Var) {
        String str;
        this.b.getClass();
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        String string = uuidRandomUUID.toString();
        string.getClass();
        String lowerCase = kotlin.text.w.v(string, "-", "", false).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (k0Var == null || (str = k0Var.b) == null) ? lowerCase : str;
        int i = k0Var != null ? k0Var.c + 1 : 0;
        this.a.getClass();
        return new k0(b1.a().b, lowerCase, str2, i);
    }
}
