package kotlinx.datetime.internal.format.parser;

import com.google.firebase.crashlytics.internal.common.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends e {
    public final String c;

    public b(String str) {
        super("the predefined string ".concat(str), Integer.valueOf(str.length()));
        this.c = str;
    }

    @Override // kotlinx.datetime.internal.format.parser.e
    public final g a(int i, int i2, Object obj, String str) {
        String string = str.subSequence(i, i2).toString();
        String str2 = this.c;
        if (kotlin.jvm.internal.n.d(string, str2)) {
            return null;
        }
        return new x(str2, 2);
    }
}
