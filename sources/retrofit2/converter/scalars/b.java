package retrofit2.converter.scalars;

import java.io.IOException;
import okhttp3.internal.f;
import okhttp3.m0;
import retrofit2.j;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements j {
    public static final b b = new b(0);
    public static final b c = new b(1);
    public static final b d = new b(2);
    public static final b e = new b(3);
    public static final b f = new b(4);
    public static final b g = new b(5);
    public static final b h = new b(6);
    public static final b i = new b(7);
    public static final b j = new b(8);
    public final /* synthetic */ int a;

    public /* synthetic */ b(int i2) {
        this.a = i2;
    }

    @Override // retrofit2.j
    public final Object l(Object obj) throws IOException {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(((m0) obj).g());
            case 1:
                return Byte.valueOf(((m0) obj).g());
            case 2:
                String strG = ((m0) obj).g();
                if (strG.length() == 1) {
                    return Character.valueOf(strG.charAt(0));
                }
                f.d(strG.length(), "Expected body of length 1 for Character conversion but was ");
                return null;
            case 3:
                return Double.valueOf(((m0) obj).g());
            case 4:
                return Float.valueOf(((m0) obj).g());
            case 5:
                return Integer.valueOf(((m0) obj).g());
            case 6:
                return Long.valueOf(((m0) obj).g());
            case 7:
                return Short.valueOf(((m0) obj).g());
            default:
                return ((m0) obj).g();
        }
    }
}
