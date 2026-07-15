package androidx.core.view.insets;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import ebk.ui.vip.usecases.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final ArrayList a = new ArrayList();
    public final f b;
    public androidx.core.graphics.d c;
    public androidx.core.graphics.d d;
    public int e;
    public boolean f;

    public c(f fVar, ArrayList arrayList) {
        androidx.core.graphics.d dVar = androidx.core.graphics.d.e;
        this.c = dVar;
        this.d = dVar;
        a(arrayList, false);
        a(arrayList, true);
        ArrayList arrayList2 = fVar.b;
        if (!arrayList2.contains(this)) {
            arrayList2.add(this);
            androidx.core.graphics.d dVar2 = fVar.c;
            androidx.core.graphics.d dVar3 = fVar.d;
            this.c = dVar2;
            this.d = dVar3;
            c();
            b(fVar.e);
        }
        this.b = fVar;
    }

    public final void a(List list, boolean z) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            a aVar = (a) list.get(i);
            aVar.getClass();
            if (true == z) {
                c cVar = aVar.e;
                if (cVar != null) {
                    throw new IllegalStateException(aVar + " (" + (i + 1) + "/" + size + ") is already controlled by " + cVar + " but is still added to " + this);
                }
                aVar.e = this;
                this.a.add(aVar);
            }
        }
    }

    public final void b(int i) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            if (!aVar.g) {
                ColorDrawable colorDrawable = aVar.f;
                if (aVar.h != i) {
                    aVar.h = i;
                    colorDrawable.setColor(i);
                    b bVar = aVar.b;
                    bVar.e = colorDrawable;
                    j jVar = bVar.i;
                    if (jVar != null) {
                        ((View) jVar.c).setBackground(colorDrawable);
                    }
                }
            }
        }
    }

    public final void c() {
        int i;
        androidx.core.graphics.d dVarC;
        ArrayList arrayList = this.a;
        androidx.core.graphics.d dVar = androidx.core.graphics.d.e;
        androidx.core.graphics.d dVarA = dVar;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = (a) arrayList.get(size);
            androidx.core.graphics.d dVar2 = this.c;
            androidx.core.graphics.d dVar3 = this.d;
            aVar.c = dVar2;
            b bVar = aVar.b;
            aVar.d = dVar3;
            if (!bVar.c.equals(dVarA)) {
                bVar.c = dVarA;
                j jVar = bVar.i;
                if (jVar != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) jVar.b;
                    layoutParams.leftMargin = dVarA.a;
                    layoutParams.topMargin = dVarA.b;
                    layoutParams.rightMargin = dVarA.c;
                    layoutParams.bottomMargin = dVarA.d;
                    ((View) jVar.c).setLayoutParams(layoutParams);
                }
            }
            int i2 = aVar.a;
            if (i2 == 1) {
                i = aVar.c.a;
                int i3 = aVar.d.a;
                if (bVar.a != i3) {
                    bVar.a = i3;
                    j jVar2 = bVar.i;
                    if (jVar2 != null) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) jVar2.b;
                        layoutParams2.width = i3;
                        ((View) jVar2.c).setLayoutParams(layoutParams2);
                    }
                }
                dVarC = androidx.core.graphics.d.c(i, 0, 0, 0);
            } else if (i2 == 2) {
                i = aVar.c.b;
                int i4 = aVar.d.b;
                if (bVar.b != i4) {
                    bVar.b = i4;
                    j jVar3 = bVar.i;
                    if (jVar3 != null) {
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) jVar3.b;
                        layoutParams3.height = i4;
                        ((View) jVar3.c).setLayoutParams(layoutParams3);
                    }
                }
                dVarC = androidx.core.graphics.d.c(0, i, 0, 0);
            } else if (i2 == 4) {
                i = aVar.c.c;
                int i5 = aVar.d.c;
                if (bVar.a != i5) {
                    bVar.a = i5;
                    j jVar4 = bVar.i;
                    if (jVar4 != null) {
                        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) jVar4.b;
                        layoutParams4.width = i5;
                        ((View) jVar4.c).setLayoutParams(layoutParams4);
                    }
                }
                dVarC = androidx.core.graphics.d.c(0, 0, i, 0);
            } else if (i2 != 8) {
                dVarC = dVar;
                i = 0;
            } else {
                i = aVar.c.d;
                int i6 = aVar.d.d;
                if (bVar.b != i6) {
                    bVar.b = i6;
                    j jVar5 = bVar.i;
                    if (jVar5 != null) {
                        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) jVar5.b;
                        layoutParams5.height = i6;
                        ((View) jVar5.c).setLayoutParams(layoutParams5);
                    }
                }
                dVarC = androidx.core.graphics.d.c(0, 0, 0, i);
            }
            boolean z = i > 0;
            if (bVar.d != z) {
                bVar.d = z;
                j jVar6 = bVar.i;
                if (jVar6 != null) {
                    ((View) jVar6.c).setVisibility(z ? 0 : 8);
                }
            }
            float f = BitmapDescriptorFactory.HUE_RED;
            aVar.a(i > 0 ? 1.0f : 0.0f);
            if (i > 0) {
                f = 1.0f;
            }
            aVar.b(f);
            dVarA = androidx.core.graphics.d.a(dVarA, dVarC);
        }
    }
}
