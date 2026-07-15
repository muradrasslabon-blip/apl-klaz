package IeltIF;

import androidx.camera.camera2.adapter.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static char[] d;
    public final Object a;
    public final Number b;
    public final Long c;

    public b(Object obj, Number number, Long l) {
        this.a = obj;
        this.b = number;
        this.c = l;
    }

    public static /* synthetic */ String a(String str) {
        if (d == null) {
            d = new char[32767];
            int iA = 3;
            for (int i = 0; i < 32767; i++) {
                iA = b0.A(iA, iA ^ i, 54, 63);
                d[i] = (char) iA;
            }
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < str.length(); i2++) {
            cArr[i2] = (char) (cArr[i2] + ((char) (charArray[i2] ^ d[i2])));
        }
        return new String(cArr);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return bVar.a.equals(this.a) && bVar.b.equals(this.b) && bVar.c.equals(this.c);
    }

    public final int hashCode() {
        return this.c.hashCode() ^ (this.a.hashCode() ^ this.b.hashCode());
    }
}
