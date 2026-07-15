package com.airbnb.lottie.model.animatable;

import androidx.compose.foundation.lazy.layout.n0;
import com.airbnb.lottie.animation.keyframe.j;
import com.airbnb.lottie.animation.keyframe.n;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends n0 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(List list, int i) {
        super(list, 2);
        this.c = i;
    }

    @Override // com.airbnb.lottie.model.animatable.f
    public final com.airbnb.lottie.animation.keyframe.e R() {
        switch (this.c) {
            case 0:
                return new com.airbnb.lottie.animation.keyframe.f((List) this.b, 0);
            case 1:
                return new j((List) this.b, 0);
            case 2:
                return new com.airbnb.lottie.animation.keyframe.f((List) this.b, 1);
            case 3:
                return new j((List) this.b, 1);
            case 4:
                return new j((List) this.b, 2);
            case 5:
                return new n((List) this.b);
            default:
                return new com.airbnb.lottie.animation.keyframe.f((List) this.b, 2);
        }
    }
}
