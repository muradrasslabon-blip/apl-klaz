package com.google.android.exoplayer2.text.webvtt;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final com.google.android.exoplayer2.text.cea.f a = new com.google.android.exoplayer2.text.cea.f();
    public final StringBuilder b = new StringBuilder();

    public static String a(com.google.android.exoplayer2.text.cea.f fVar, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int i = fVar.b;
        int i2 = fVar.c;
        while (i < i2 && !z) {
            char c2 = (char) fVar.a[i];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                i++;
                sb.append(c2);
            }
        }
        fVar.z(i - fVar.b);
        return sb.toString();
    }

    public static String b(com.google.android.exoplayer2.text.cea.f fVar, StringBuilder sb) {
        c(fVar);
        if (fVar.a() == 0) {
            return null;
        }
        String strA = a(fVar, sb);
        if (!"".equals(strA)) {
            return strA;
        }
        char cO = (char) fVar.o();
        StringBuilder sb2 = new StringBuilder(1);
        sb2.append(cO);
        return sb2.toString();
    }

    public static void c(com.google.android.exoplayer2.text.cea.f fVar) {
        while (true) {
            for (boolean z = true; fVar.a() > 0 && z; z = false) {
                int i = fVar.b;
                byte[] bArr = fVar.a;
                byte b = bArr[i];
                char c2 = (char) b;
                if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
                    fVar.z(1);
                } else {
                    int i2 = fVar.c;
                    int i3 = i + 2;
                    if (i3 <= i2) {
                        int i4 = i + 1;
                        if (b == 47 && bArr[i4] == 42) {
                            while (true) {
                                int i5 = i3 + 1;
                                if (i5 >= i2) {
                                    break;
                                }
                                if (((char) bArr[i3]) == '*' && ((char) bArr[i5]) == '/') {
                                    i3 += 2;
                                    i2 = i3;
                                } else {
                                    i3 = i5;
                                }
                            }
                            fVar.z(i2 - fVar.b);
                        }
                    }
                }
            }
            return;
        }
    }
}
