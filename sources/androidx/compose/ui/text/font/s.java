package androidx.compose.ui.text.font;

import com.adjust.sdk.Constants;
import com.lexisnexisrisk.threatmetrix.TMXProfilingConnectionsInterface;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements Comparable {
    public static final s b;
    public static final s c;
    public static final s d;
    public static final s e;
    public static final s f;
    public static final s g;
    public static final s h;
    public static final s i;
    public static final s j;
    public static final List k;
    public final int a;

    static {
        s sVar = new s(100);
        s sVar2 = new s(TMXProfilingConnectionsInterface.TMXHttpResponseCode.HttpResponseOK);
        s sVar3 = new s(300);
        s sVar4 = new s(Constants.MINIMAL_ERROR_STATUS_CODE);
        b = sVar4;
        s sVar5 = new s(500);
        c = sVar5;
        s sVar6 = new s(600);
        d = sVar6;
        s sVar7 = new s(700);
        s sVar8 = new s(800);
        s sVar9 = new s(900);
        e = sVar3;
        f = sVar4;
        g = sVar5;
        h = sVar6;
        i = sVar7;
        j = sVar8;
        k = kotlin.collections.w.h(sVar, sVar2, sVar3, sVar4, sVar5, sVar6, sVar7, sVar8, sVar9);
    }

    public s(int i2) {
        this.a = i2;
        boolean z = false;
        if (1 <= i2 && i2 < 1001) {
            z = true;
        }
        if (z) {
            return;
        }
        androidx.compose.ui.text.internal.a.a("Font weight can be in range [1, 1000]. Current value: " + i2);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(s sVar) {
        return kotlin.jvm.internal.n.e(this.a, sVar.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            return this.a == ((s) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return androidx.appcompat.app.s.u(new StringBuilder("FontWeight(weight="), this.a, ')');
    }
}
