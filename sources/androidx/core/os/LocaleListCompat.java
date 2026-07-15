package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class LocaleListCompat {
    public static final LocaleListCompat b = a(new Locale[0]);
    public final d a;

    public LocaleListCompat(d dVar) {
        this.a = dVar;
    }

    public static LocaleListCompat a(Locale... localeArr) {
        return h(new LocaleList(localeArr));
    }

    public static LocaleListCompat b(String str) {
        if (str == null || str.isEmpty()) {
            return d();
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            localeArr[i] = Locale.forLanguageTag(strArrSplit[i]);
        }
        return a(localeArr);
    }

    public static LocaleListCompat d() {
        return b;
    }

    public static LocaleListCompat h(LocaleList localeList) {
        return new LocaleListCompat(new d(localeList));
    }

    public Locale c(int i) {
        return this.a.a.get(i);
    }

    public boolean e() {
        return this.a.a.isEmpty();
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocaleListCompat) {
            return this.a.equals(((LocaleListCompat) obj).a);
        }
        return false;
    }

    public int f() {
        return this.a.a.size();
    }

    public String g() {
        return this.a.a.toLanguageTags();
    }

    public int hashCode() {
        return this.a.a.hashCode();
    }

    public String toString() {
        return this.a.a.toString();
    }
}
