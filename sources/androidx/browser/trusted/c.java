package androidx.browser.trusted;

import android.graphics.Rect;
import androidx.compose.foundation.lazy.layout.m0;
import androidx.compose.foundation.lazy.layout.o1;
import androidx.compose.runtime.q0;
import androidx.compose.ui.node.g0;
import com.braze.models.cards.Card;
import com.braze.ui.contentcards.BrazeContentCardUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.trackselection.h;
import com.google.android.exoplayer2.ui.j;
import com.google.android.exoplayer2.util.p;
import com.google.firebase.crashlytics.internal.model.f0;
import com.google.firebase.crashlytics.internal.model.q1;
import com.kameleoon.data.o;
import java.io.File;
import java.util.Comparator;
import kotlin.jvm.internal.n;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ c(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr != bArr2) {
                    if (bArr == null) {
                        return -1;
                    }
                    if (bArr2 == null) {
                        return 1;
                    }
                    for (int i = 0; i < Math.min(bArr.length, bArr2.length); i++) {
                        byte b = bArr[i];
                        byte b2 = bArr2[i];
                        if (b != b2) {
                            return b - b2;
                        }
                    }
                    if (bArr.length != bArr2.length) {
                        return bArr.length - bArr2.length;
                    }
                }
                return 0;
            case 1:
                return ((androidx.camera.core.impl.g) obj).a.compareTo(((androidx.camera.core.impl.g) obj2).a);
            case 2:
                return n.e(((o1) obj2).a, ((o1) obj).a);
            case 3:
                return n.e(((m0) obj).getIndex(), ((m0) obj2).getIndex());
            case 4:
                return n.e(((q0) obj).b, ((q0) obj2).b);
            case 5:
                g0 g0Var = (g0) obj;
                g0 g0Var2 = (g0) obj2;
                float f = g0Var.H.p.F;
                float f2 = g0Var2.H.p.F;
                return f == f2 ? n.e(g0Var.w(), g0Var2.w()) : Float.compare(f, f2);
            case 6:
                m mVar = (m) obj;
                m mVar2 = (m) obj2;
                return (((Number) mVar.b).intValue() - ((Number) mVar.a).intValue()) - (((Number) mVar2.b).intValue() - ((Number) mVar2.a).intValue());
            case 7:
                return Integer.parseInt(((String) obj).split(":")[0]) - Integer.parseInt(((String) obj2).split(":")[0]);
            case 8:
                byte[] bArr3 = (byte[]) obj;
                byte[] bArr4 = (byte[]) obj2;
                if (bArr3.length != bArr4.length) {
                    return bArr3.length - bArr4.length;
                }
                for (int i2 = 0; i2 < bArr3.length; i2++) {
                    byte b3 = bArr3[i2];
                    byte b4 = bArr4[i2];
                    if (b3 != b4) {
                        return b3 - b4;
                    }
                }
                return 0;
            case 9:
                return com.braze.triggers.utils.b.a((com.braze.triggers.actions.a) obj, (com.braze.triggers.actions.a) obj2);
            case 10:
                return BrazeContentCardUtils.defaultCardHandling$lambda$0((Card) obj, (Card) obj2);
            case 11:
                return Integer.compare(((com.google.android.exoplayer2.text.cea.d) obj2).b, ((com.google.android.exoplayer2.text.cea.d) obj).b);
            case 12:
                return Integer.compare(((com.google.android.exoplayer2.text.webvtt.e) obj).a.b, ((com.google.android.exoplayer2.text.webvtt.e) obj2).a.b);
            case 13:
                return Long.compare(((com.google.android.exoplayer2.text.webvtt.d) obj).b, ((com.google.android.exoplayer2.text.webvtt.d) obj2).b);
            case 14:
                return ((Format) obj2).h - ((Format) obj).h;
            case 15:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 16:
                int[] iArr = h.f;
                return 0;
            case 17:
                j jVar = (j) obj;
                j jVar2 = (j) obj2;
                int iCompare = Integer.compare(jVar2.b, jVar.b);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompareTo = jVar.c.compareTo(jVar2.c);
                return iCompareTo != 0 ? iCompareTo : jVar.d.compareTo(jVar2.d);
            case 18:
                j jVar3 = (j) obj;
                j jVar4 = (j) obj2;
                int iCompare2 = Integer.compare(jVar4.a, jVar3.a);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompareTo2 = jVar4.c.compareTo(jVar3.c);
                return iCompareTo2 != 0 ? iCompareTo2 : jVar4.d.compareTo(jVar3.d);
            case 19:
                return ((p) obj).a - ((p) obj2).a;
            case 20:
                return Float.compare(((p) obj).c, ((p) obj2).c);
            case 21:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            case 22:
                return ((f0) ((q1) obj)).a.compareTo(((f0) ((q1) obj2)).a);
            case 23:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 24:
                String name = ((File) obj).getName();
                int i3 = com.google.firebase.crashlytics.internal.persistence.a.f;
                return name.substring(0, i3).compareTo(((File) obj2).getName().substring(0, i3));
            case 25:
                return Integer.compare(((com.kameleoon.configuration.e) obj).a, ((com.kameleoon.configuration.e) obj2).a);
            case 26:
                return ((Double) obj2).compareTo((Double) obj);
            case 27:
                return Long.compare(((o) obj2).a, ((o) obj).a);
            default:
                Rect rect = (Rect) obj;
                Rect rect2 = (Rect) obj2;
                return -Float.compare(rect.height() * rect.width(), rect2.height() * rect2.width());
        }
    }
}
