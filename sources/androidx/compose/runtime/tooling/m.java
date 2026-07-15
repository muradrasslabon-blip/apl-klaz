package androidx.compose.runtime.tooling;

import androidx.camera.camera2.adapter.b0;
import kotlin.text.v;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {
    public final String a;
    public int b;

    public /* synthetic */ m(int i, String str) {
        this.b = i;
        this.a = str;
    }

    public boolean a() {
        return this.b >= this.a.length();
    }

    public void b() throws k {
        if (c(')')) {
            return;
        }
        f("expected )");
        throw null;
    }

    public boolean c(char c) {
        int i = this.b;
        String str = this.a;
        return i < str.length() && str.charAt(this.b) == c;
    }

    public int d(String str) throws k {
        Integer numJ = v.j(10, e(str));
        if (numJ != null) {
            return numJ.intValue();
        }
        f("expected int");
        throw null;
    }

    public String e(String str) {
        String str2;
        int i = this.b;
        while (true) {
            int i2 = this.b;
            str2 = this.a;
            if (i2 >= str2.length() || x.z(str, str2.charAt(this.b))) {
                break;
            }
            this.b++;
        }
        int i3 = this.b;
        return i3 > i ? str2.substring(i, i3) : "";
    }

    public void f(String str) throws k {
        int i = this.b;
        String str2 = this.a;
        int iMin = Math.min(i, str2.length());
        StringBuilder sbG = b0.g("Error while parsing source information: ", str, " at ");
        sbG.append(str2.substring(0, iMin));
        sbG.append('|');
        sbG.append(str2.substring(iMin));
        throw new k(sbG.toString());
    }

    public m(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public m(String str) {
        this.a = str;
    }
}
