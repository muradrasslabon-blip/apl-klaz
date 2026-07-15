package androidx.camera.video;

import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {
    public static final HashMap b;
    public static final HashMap c;
    public final HashMap a = new HashMap();

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(d.h, Range.create(2160, 4319));
        map.put(d.g, Range.create(1080, 1439));
        map.put(d.f, Range.create(720, 1079));
        map.put(d.e, Range.create(241, 719));
        HashMap map2 = new HashMap();
        c = map2;
        map2.put(0, androidx.camera.core.impl.utils.b.a);
        map2.put(1, androidx.camera.core.impl.utils.b.c);
    }

    public o(List list, HashMap map) {
        HashMap map2;
        Integer num;
        d dVar;
        HashMap map3 = b;
        Iterator it = map3.keySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            map2 = c;
            if (!zHasNext) {
                break;
            }
            d dVar2 = (d) it.next();
            this.a.put(new c(dVar2, -1), new ArrayList());
            Iterator it2 = map2.keySet().iterator();
            while (it2.hasNext()) {
                this.a.put(new c(dVar2, ((Integer) it2.next()).intValue()), new ArrayList());
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            List list2 = (List) this.a.get(new c((d) entry.getKey(), -1));
            Objects.requireNonNull(list2);
            list2.add((Size) entry.getValue());
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            Size size = (Size) it3.next();
            Iterator it4 = map3.entrySet().iterator();
            while (true) {
                num = null;
                if (!it4.hasNext()) {
                    dVar = null;
                    break;
                }
                Map.Entry entry2 = (Map.Entry) it4.next();
                if (((Range) entry2.getValue()).contains(Integer.valueOf(size.getHeight()))) {
                    dVar = (d) entry2.getKey();
                    break;
                }
            }
            if (dVar != null) {
                Iterator it5 = map2.entrySet().iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Map.Entry entry3 = (Map.Entry) it5.next();
                    if (androidx.camera.core.impl.utils.b.a(size, (Rational) entry3.getValue(), androidx.camera.core.internal.utils.a.b)) {
                        num = (Integer) entry3.getKey();
                        break;
                    }
                }
                if (num != null) {
                    List list3 = (List) this.a.get(new c(dVar, num.intValue()));
                    Objects.requireNonNull(list3);
                    list3.add(size);
                }
            }
        }
        for (Map.Entry entry4 : this.a.entrySet()) {
            Size size2 = (Size) map.get(((c) entry4.getKey()).a);
            if (size2 != null) {
                Size size3 = androidx.camera.core.internal.utils.a.a;
                final int height = size2.getHeight() * size2.getWidth();
                Collections.sort((List) entry4.getValue(), new Comparator() { // from class: androidx.camera.video.n
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        int iA = androidx.camera.core.internal.utils.a.a((Size) obj);
                        int i = height;
                        return Math.abs(iA - i) - Math.abs(androidx.camera.core.internal.utils.a.a((Size) obj2) - i);
                    }
                });
            }
        }
    }
}
