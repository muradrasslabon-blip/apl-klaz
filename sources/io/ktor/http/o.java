package io.ktor.http;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends androidx.compose.foundation.lazy.layout.n0 implements c0 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(int i) {
        super(9);
        this.c = i;
    }

    @Override // androidx.compose.foundation.lazy.layout.n0
    public void J0(String str) {
        switch (this.c) {
            case 0:
                str.getClass();
                List list = s.a;
                int i = 0;
                int i2 = 0;
                while (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    int i3 = i2 + 1;
                    if (kotlin.jvm.internal.n.e(cCharAt, 32) <= 0 || kotlin.text.x.z("\"(),/:;<=>?@[\\]{}", cCharAt)) {
                        StringBuilder sbG = androidx.camera.camera2.adapter.b0.g("Header name '", str, "' contains illegal character '");
                        sbG.append(str.charAt(i2));
                        sbG.append("' (code ");
                        throw new IllegalHeaderNameException(androidx.appcompat.app.s.u(sbG, str.charAt(i2) & 255, ')'));
                    }
                    i++;
                    i2 = i3;
                }
                return;
            default:
                super.J0(str);
                return;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.n0
    public void K0(String str) {
        switch (this.c) {
            case 0:
                str.getClass();
                List list = s.a;
                int i = 0;
                int i2 = 0;
                while (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    int i3 = i2 + 1;
                    if (kotlin.jvm.internal.n.e(cCharAt, 32) < 0 && cCharAt != '\t') {
                        StringBuilder sbG = androidx.camera.camera2.adapter.b0.g("Header value '", str, "' contains illegal character '");
                        sbG.append(str.charAt(i2));
                        sbG.append("' (code ");
                        throw new IllegalHeaderValueException(androidx.appcompat.app.s.u(sbG, str.charAt(i2) & 255, ')'));
                    }
                    i++;
                    i2 = i3;
                }
                return;
            default:
                super.K0(str);
                return;
        }
    }

    public p L0() {
        Map map = (Map) this.b;
        map.getClass();
        return new p(map, true);
    }
}
