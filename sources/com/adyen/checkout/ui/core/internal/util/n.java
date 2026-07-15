package com.adyen.checkout.ui.core.internal.util;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.w;
import kotlin.text.z;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final Pattern a = Pattern.compile("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}");
    public static final List b = w.h(3, 3, 3, 2);
    public static final List c = w.h('.', '.', '-');
    public static final Pattern d = Pattern.compile("\\d{2}\\.\\d{3}\\.\\d{3}/\\d{4}-\\d{2}");
    public static final List e = w.h(2, 3, 3, 4, 2);
    public static final List f = w.h('.', '.', '/', '-');

    public static String a(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        kotlin.m mVar = string.length() <= 11 ? new kotlin.m(b, c) : new kotlin.m(e, f);
        List list = (List) mVar.a;
        List list2 = (List) mVar.b;
        int size = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            if (string.length() < ((Number) list.get(i3)).intValue()) {
                if (string.length() > 0) {
                    arrayList.add(string);
                    break;
                }
            } else {
                arrayList.add(z.w0(((Number) list.get(i3)).intValue(), string));
                string = string.substring(((Number) list.get(i3)).intValue());
            }
            i3++;
        }
        for (Object obj : arrayList) {
            int i4 = i + 1;
            if (i < 0) {
                w.n();
                throw null;
            }
            sb2.append((String) obj);
            if (i != arrayList.size() - 1) {
                sb2.append(((Character) list2.get(i)).charValue());
            }
            i = i4;
        }
        return sb2.toString();
    }
}
