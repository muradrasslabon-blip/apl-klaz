package kotlin.text;

import androidx.camera.camera2.pipe.g1;
import androidx.compose.foundation.text.n1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.g0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class x extends w {
    public static boolean A(CharSequence charSequence, CharSequence charSequence2) {
        charSequence.getClass();
        charSequence2.getClass();
        return ((charSequence instanceof String) && (charSequence2 instanceof String)) ? w.r((String) charSequence, (String) charSequence2, false) : R(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), false);
    }

    public static boolean B(String str, char c) {
        str.getClass();
        return str.length() > 0 && io.ktor.utils.io.core.a.c(str.charAt(str.length() - 1), c, false);
    }

    public static int C(CharSequence charSequence) {
        charSequence.getClass();
        return charSequence.length() - 1;
    }

    public static final boolean D(int i, String str) {
        str.getClass();
        return i >= 0 && i <= str.length() + (-2) && Character.isHighSurrogate(str.charAt(i)) && Character.isLowSurrogate(str.charAt(i + 1));
    }

    public static int E(int i, CharSequence charSequence, String str, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? F(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int F(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        kotlin.ranges.d dVar;
        if (z2) {
            int iC = C(charSequence);
            if (i > iC) {
                i = iC;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            dVar = new kotlin.ranges.d(i, i2, -1);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            dVar = new kotlin.ranges.f(i, i2, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i3 = dVar.c;
        int i4 = dVar.b;
        int i5 = dVar.a;
        if (!z3 || !(charSequence2 instanceof String)) {
            boolean z4 = z;
            if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z5 = z4;
                    z4 = z5;
                    if (!R(charSequence4, 0, charSequence3, i5, charSequence2.length(), z5)) {
                        if (i5 == i4) {
                            break;
                        }
                        i5 += i3;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    } else {
                        return i5;
                    }
                }
            }
        } else if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
            int i6 = i5;
            while (true) {
                String str = (String) charSequence2;
                boolean z6 = z;
                if (!w.t(0, i6, str.length(), str, (String) charSequence, z6)) {
                    if (i6 == i4) {
                        break;
                    }
                    i6 += i3;
                    z = z6;
                } else {
                    return i6;
                }
            }
        }
        return -1;
    }

    public static int G(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? I(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int H(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return E(i, charSequence, str, z);
    }

    public static final int I(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(kotlin.collections.t.I(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (io.ktor.utils.io.core.a.c(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == length) {
                return -1;
            }
            i++;
        }
    }

    public static /* synthetic */ int J(CharSequence charSequence, char[] cArr, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return I(charSequence, cArr, i, false);
    }

    public static boolean K(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!io.ktor.utils.io.core.a.g(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static int L(int i, CharSequence charSequence, String str) {
        int iC = (i & 2) != 0 ? C(charSequence) : 0;
        charSequence.getClass();
        str.getClass();
        return !(charSequence instanceof String) ? F(charSequence, str, iC, 0, false, true) : ((String) charSequence).lastIndexOf(str, iC);
    }

    public static int M(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = C(charSequence);
        }
        charSequence.getClass();
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c, i);
        }
        char[] cArr = {c};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(kotlin.collections.t.I(cArr), i);
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            i = length;
        }
        while (-1 < i) {
            if (io.ktor.utils.io.core.a.c(cArr[0], charSequence.charAt(i), false)) {
                return i;
            }
            i--;
        }
        return -1;
    }

    public static List N(String str) {
        str.getClass();
        h hVar = new h(str);
        if (!hVar.hasNext()) {
            return g0.a;
        }
        Object next = hVar.next();
        if (!hVar.hasNext()) {
            return kotlin.collections.v.c(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (hVar.hasNext()) {
            arrayList.add(hVar.next());
        }
        return arrayList;
    }

    public static String O(int i, String str) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            com.google.gson.internal.b.n(androidx.appcompat.app.s.m(i, "Desired length ", " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            sb.append((CharSequence) str);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append(' ');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static String P(int i, String str) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            com.google.gson.internal.b.n(androidx.appcompat.app.s.m(i, "Desired length ", " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static c Q(CharSequence charSequence, char[] cArr, boolean z) {
        Y(0);
        return new c(charSequence, 0, new n1(cArr, z, 12));
    }

    public static final boolean R(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!io.ktor.utils.io.core.a.c(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String S(String str, String str2) {
        str.getClass();
        return c0(str, str2, false) ? str.substring(str2.length()) : str;
    }

    public static CharSequence T(int i, int i2, String str) {
        str.getClass();
        if (i2 < i) {
            com.google.gson.internal.b.v(g1.p("End index (", i2, ") is less than start index (", i, ")."));
            return null;
        }
        if (i2 == i) {
            return str.subSequence(0, str.length());
        }
        StringBuilder sb = new StringBuilder(str.length() - (i2 - i));
        sb.append((CharSequence) str, 0, i);
        sb.append((CharSequence) str, i2, str.length());
        return sb;
    }

    public static String U(String str, String str2) {
        str.getClass();
        str2.getClass();
        return A(str, str2) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static String V(String str) {
        str.getClass();
        return (str.length() >= 2 && c0(str, "\"", false) && A(str, "\"")) ? str.substring(1, str.length() - 1) : str;
    }

    public static StringBuilder W(CharSequence charSequence, int i, int i2, CharSequence charSequence2) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < i) {
            com.google.gson.internal.b.v(g1.p("End index (", i2, ") is less than start index (", i, ")."));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence, 0, i);
        sb.append(charSequence2);
        sb.append(charSequence, i2, charSequence.length());
        return sb;
    }

    public static StringBuilder X(CharSequence charSequence, kotlin.ranges.f fVar, String str) {
        charSequence.getClass();
        fVar.getClass();
        str.getClass();
        return W(charSequence, fVar.a, fVar.b + 1, str);
    }

    public static final void Y(int i) {
        if (i >= 0) {
            return;
        }
        okhttp3.internal.f.o(androidx.appcompat.app.s.l(i, "Limit must be non-negative, but was "));
    }

    public static final List Z(int i, CharSequence charSequence, String str, boolean z) {
        Y(i);
        int length = 0;
        int iE = E(0, charSequence, str, z);
        if (iE == -1 || i == 1) {
            return kotlin.collections.v.c(charSequence.toString());
        }
        boolean z2 = i > 0;
        int i2 = 10;
        if (z2 && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        do {
            arrayList.add(charSequence.subSequence(length, iE).toString());
            length = str.length() + iE;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            iE = E(length, charSequence, str, z);
        } while (iE != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List a0(CharSequence charSequence, String[] strArr, int i) {
        int i2 = 2;
        int i3 = (i & 4) != 0 ? 0 : 2;
        charSequence.getClass();
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return Z(i3, charSequence, str, false);
            }
        }
        Y(i3);
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        kotlin.collections.r rVar = new kotlin.collections.r(new c(charSequence, i3, new ebk.ui.search2.suggestions.compose.f(listAsList, 22)), i2);
        ArrayList arrayList = new ArrayList(kotlin.collections.x.o(rVar, 10));
        Iterator it = rVar.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            arrayList.add(f0(charSequence, (kotlin.ranges.f) bVar.next()));
        }
    }

    public static List b0(String str, char[] cArr, int i) {
        int i2 = 2;
        boolean z = (i & 2) == 0;
        str.getClass();
        if (cArr.length == 1) {
            return Z(0, str, String.valueOf(cArr[0]), z);
        }
        kotlin.collections.r rVar = new kotlin.collections.r(Q(str, cArr, z), i2);
        ArrayList arrayList = new ArrayList(kotlin.collections.x.o(rVar, 10));
        Iterator it = rVar.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            arrayList.add(f0(str, (kotlin.ranges.f) bVar.next()));
        }
    }

    public static boolean c0(CharSequence charSequence, String str, boolean z) {
        charSequence.getClass();
        return (z || !(charSequence instanceof String)) ? R(charSequence, 0, str, 0, str.length(), z) : w.x((String) charSequence, str, false);
    }

    public static boolean d0(String str, int i, String str2, boolean z) {
        str2.getClass();
        return !z ? w.w(str, i, str2, false) : R(str, i, str2, 0, str2.length(), z);
    }

    public static boolean e0(String str, char c) {
        str.getClass();
        return str.length() > 0 && io.ktor.utils.io.core.a.c(str.charAt(0), c, false);
    }

    public static final String f0(CharSequence charSequence, kotlin.ranges.f fVar) {
        charSequence.getClass();
        fVar.getClass();
        return charSequence.subSequence(fVar.a, fVar.b + 1).toString();
    }

    public static String g0(String str, kotlin.ranges.f fVar) {
        str.getClass();
        fVar.getClass();
        return str.substring(fVar.a, fVar.b + 1);
    }

    public static String h0(String str, String str2, String str3) {
        androidx.room.coroutines.f.x(str, str2, str3);
        int iH = H(str, str2, 0, false, 6);
        return iH == -1 ? str3 : str.substring(str2.length() + iH, str.length());
    }

    public static String i0(char c, String str, String str2) {
        str.getClass();
        str2.getClass();
        int iM = M(str, c, 0, 6);
        return iM == -1 ? str2 : str.substring(iM + 1, str.length());
    }

    public static String j0(String str, String str2) {
        str.getClass();
        str.getClass();
        int iL = L(6, str, str2);
        return iL == -1 ? str : str.substring(str2.length() + iL, str.length());
    }

    public static String k0(String str, char c) {
        str.getClass();
        str.getClass();
        int iG = G(str, c, 0, 6);
        return iG == -1 ? str : str.substring(0, iG);
    }

    public static String l0(String str, String str2) {
        str.getClass();
        str2.getClass();
        str.getClass();
        int iH = H(str, str2, 0, false, 6);
        return iH == -1 ? str : str.substring(0, iH);
    }

    public static String m0(char c, String str, String str2) {
        str.getClass();
        int iM = M(str, c, 0, 6);
        return iM == -1 ? str2 : str.substring(0, iM);
    }

    public static Boolean n0(String str) {
        str.getClass();
        if (str.equals("true")) {
            return Boolean.TRUE;
        }
        if (str.equals("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static CharSequence o0(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zG = io.ktor.utils.io.core.a.g(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zG) {
                    break;
                }
                length--;
            } else if (zG) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static CharSequence p0(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i = length - 1;
            if (!io.ktor.utils.io.core.a.g(charSequence.charAt(length))) {
                return charSequence.subSequence(0, length + 1);
            }
            if (i < 0) {
                return "";
            }
            length = i;
        }
    }

    public static String q0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                charSequenceSubSequence = "";
                break;
            }
            if (!kotlin.collections.t.r(cArr, str.charAt(i))) {
                charSequenceSubSequence = str.subSequence(i, str.length());
                break;
            }
            i++;
        }
        return charSequenceSubSequence.toString();
    }

    public static boolean y(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            if (H(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (F(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean z(CharSequence charSequence, char c) {
        charSequence.getClass();
        return G(charSequence, c, 0, 2) >= 0;
    }
}
