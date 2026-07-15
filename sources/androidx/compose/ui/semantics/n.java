package androidx.compose.ui.semantics;

import androidx.compose.ui.graphics.t0;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.p implements Function2 {
    public static final n c;
    public static final n d;
    public static final n e;
    public static final n f;
    public static final n g;
    public static final n h;
    public static final n i;
    public static final n j;
    public static final n k;
    public static final n l;
    public static final n m;
    public static final n n;
    public static final n o;
    public static final n p;
    public static final n q;
    public static final n r;
    public static final n s;
    public static final n t;
    public static final n u;
    public static final n v;
    public static final n w;
    public final /* synthetic */ int b;

    static {
        int i2 = 2;
        c = new n(i2, 0);
        d = new n(i2, 1);
        e = new n(i2, 2);
        f = new n(i2, 3);
        g = new n(i2, 4);
        h = new n(i2, 5);
        i = new n(i2, 6);
        j = new n(i2, 7);
        k = new n(i2, 8);
        l = new n(i2, 9);
        m = new n(i2, 10);
        n = new n(i2, 11);
        o = new n(i2, 12);
        p = new n(i2, 13);
        q = new n(i2, 14);
        r = new n(i2, 15);
        s = new n(i2, 16);
        t = new n(i2, 17);
        u = new n(i2, 18);
        v = new n(i2, 19);
        w = new n(i2, 20);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(int i2, int i3) {
        super(i2);
        this.b = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        kotlin.e eVar;
        switch (this.b) {
            case 0:
                Collection collection = (List) obj;
                List list = (List) obj2;
                if (collection == null) {
                    collection = g0.a;
                }
                return kotlin.collections.e0.e0(list, collection);
            case 1:
                return (androidx.compose.ui.autofill.f) obj;
            case 2:
                List list2 = (List) obj;
                List list3 = (List) obj2;
                if (list2 == null) {
                    return list3;
                }
                ArrayList arrayList = new ArrayList(list2);
                arrayList.addAll(list3);
                return arrayList;
            case 3:
                return (androidx.compose.ui.autofill.q) obj;
            case 4:
                return (androidx.compose.ui.autofill.r) obj;
            case 5:
                return (kotlin.c0) obj;
            case 6:
                return (kotlin.c0) obj;
            case 7:
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            case 8:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case 9:
                return (kotlin.c0) obj;
            case 10:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 11:
                l lVar = (l) obj;
                int i2 = ((l) obj2).a;
                return lVar;
            case 12:
                return (t0) obj;
            case 13:
                return (String) obj;
            case 14:
                List list4 = (List) obj;
                List list5 = (List) obj2;
                if (list4 == null) {
                    return list5;
                }
                ArrayList arrayList2 = new ArrayList(list4);
                arrayList2.addAll(list5);
                return arrayList2;
            case 15:
                Float f2 = (Float) obj;
                ((Number) obj2).floatValue();
                return f2;
            case 16:
                return (String) obj;
            case 17:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 18:
                a aVar = (a) obj;
                a aVar2 = (a) obj2;
                if (aVar == null || (str = aVar.a) == null) {
                    str = aVar2.a;
                }
                if (aVar == null || (eVar = aVar.b) == null) {
                    eVar = aVar2.b;
                }
                return new a(str, eVar);
            case 19:
                return obj == null ? obj2 : obj;
            default:
                v vVar = (v) obj2;
                Object objValueOf = Float.valueOf(BitmapDescriptorFactory.HUE_RED);
                p pVar = ((v) obj).d;
                c0 c0Var = z.t;
                Object objG = pVar.a.g(c0Var);
                if (objG == null) {
                    objG = objValueOf;
                }
                float fFloatValue = ((Number) objG).floatValue();
                Object objG2 = vVar.d.a.g(c0Var);
                if (objG2 != null) {
                    objValueOf = objG2;
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf).floatValue()));
        }
    }
}
