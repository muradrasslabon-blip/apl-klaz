package androidx.compose.ui.platform;

import android.content.Context;
import android.view.GestureDetector;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s1 {
    public final /* synthetic */ int a;
    public int b;
    public boolean c;
    public final Object d;
    public final Object e;

    public s1(Context context, o oVar) {
        this.a = 0;
        this.d = oVar;
        this.b = 0;
        this.e = new GestureDetector(context, new r1(this));
    }

    public void a(int i) {
        int i2 = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        switch (i2) {
            case 2:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) obj2;
                WeakReference weakReference = bottomSheetBehavior.c1;
                if (weakReference != null && weakReference.get() != null) {
                    this.b = i;
                    if (!this.c) {
                        ((View) bottomSheetBehavior.c1.get()).postOnAnimation((androidx.appcompat.app.t) obj);
                        this.c = true;
                    }
                    break;
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj2;
                WeakReference weakReference2 = sideSheetBehavior.p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.b = i;
                    if (!this.c) {
                        ((View) sideSheetBehavior.p.get()).postOnAnimation((androidx.compose.ui.text.input.y) obj);
                        this.c = true;
                    }
                    break;
                }
                break;
        }
    }

    public List b(CharSequence charSequence) {
        charSequence.getClass();
        Iterator itS = ((com.google.firebase.platforminfo.c) this.e).s(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (true) {
            com.google.common.base.j jVar = (com.google.common.base.j) itS;
            if (!jVar.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) jVar.next());
        }
    }

    public s1(com.google.firebase.platforminfo.c cVar, boolean z, com.google.firebase.b bVar, int i) {
        this.a = 4;
        this.e = cVar;
        this.c = z;
        this.d = bVar;
        this.b = i;
    }

    public s1(SideSheetBehavior sideSheetBehavior) {
        this.a = 3;
        this.e = sideSheetBehavior;
        this.d = new androidx.compose.ui.text.input.y(this, 29);
    }

    public s1(BottomSheetBehavior bottomSheetBehavior) {
        this.a = 2;
        this.e = bottomSheetBehavior;
        this.d = new androidx.appcompat.app.t(this, 28);
    }

    public s1(int i, String str, boolean z, androidx.constraintlayout.compose.o oVar) {
        this.a = 1;
        this.b = i;
        this.d = str;
        this.c = z;
        this.e = oVar;
    }
}
