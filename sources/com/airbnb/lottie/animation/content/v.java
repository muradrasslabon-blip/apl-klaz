package com.airbnb.lottie.animation.content;

import com.airbnb.lottie.model.content.y;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class v implements c, com.airbnb.lottie.animation.keyframe.a {
    public final boolean a;
    public final ArrayList b = new ArrayList();
    public final y c;
    public final com.airbnb.lottie.animation.keyframe.i d;
    public final com.airbnb.lottie.animation.keyframe.i e;
    public final com.airbnb.lottie.animation.keyframe.i f;

    public v(com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.o oVar) {
        this.a = oVar.d;
        this.c = (y) oVar.b;
        com.airbnb.lottie.animation.keyframe.i iVarR = oVar.c.R();
        this.d = iVarR;
        com.airbnb.lottie.animation.keyframe.i iVarR2 = ((com.airbnb.lottie.model.animatable.b) oVar.e).R();
        this.e = iVarR2;
        com.airbnb.lottie.animation.keyframe.i iVarR3 = ((com.airbnb.lottie.model.animatable.b) oVar.f).R();
        this.f = iVarR3;
        bVar.h(iVarR);
        bVar.h(iVarR2);
        bVar.h(iVarR3);
        iVarR.a(this);
        iVarR2.a(this);
        iVarR3.a(this);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public final void a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            ((com.airbnb.lottie.animation.keyframe.a) arrayList.get(i)).a();
            i++;
        }
    }

    public final void d(com.airbnb.lottie.animation.keyframe.a aVar) {
        this.b.add(aVar);
    }

    @Override // com.airbnb.lottie.animation.content.c
    public final void b(List list, List list2) {
    }
}
