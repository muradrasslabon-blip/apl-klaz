package androidx.constraintlayout.core.parser;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends c {
    public static h i(String str) {
        h hVar = new h(str.toCharArray());
        hVar.b = 0L;
        hVar.h(str.length() - 1);
        return hVar;
    }

    @Override // androidx.constraintlayout.core.parser.c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof h) && c().equals(((h) obj).c())) {
            return true;
        }
        return super.equals(obj);
    }
}
