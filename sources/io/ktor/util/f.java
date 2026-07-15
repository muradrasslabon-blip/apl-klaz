package io.ktor.util;

import java.io.File;
import okio.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f {
    public static final int a(String str) {
        int length = str.length();
        int lowerCase = 0;
        for (int i = 0; i < length; i++) {
            lowerCase = (lowerCase * 31) + Character.toLowerCase(str.charAt(i));
        }
        return lowerCase;
    }

    public static w b(String str) {
        str.getClass();
        okio.h hVar = okio.internal.c.a;
        okio.e eVar = new okio.e();
        eVar.j0(str);
        return okio.internal.c.d(eVar, false);
    }

    public static w c(File file) {
        String str = w.b;
        String string = file.toString();
        string.getClass();
        return b(string);
    }
}
