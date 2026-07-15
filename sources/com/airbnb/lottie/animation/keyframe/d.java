package com.airbnb.lottie.animation.keyframe;

import com.google.android.material.shape.j0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements b {
    public float a;
    public final Object b;

    public d(List list) {
        this.a = -1.0f;
        this.b = (com.airbnb.lottie.value.a) list.get(0);
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public boolean b(float f) {
        if (this.a == f) {
            return true;
        }
        this.a = f;
        return false;
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public com.airbnb.lottie.value.a c() {
        return (com.airbnb.lottie.value.a) this.b;
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public boolean e(float f) {
        return !((com.airbnb.lottie.value.a) this.b).c();
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public float h() {
        return ((com.airbnb.lottie.value.a) this.b).b();
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public boolean isEmpty() {
        return false;
    }

    @Override // com.airbnb.lottie.animation.keyframe.b
    public float k() {
        return ((com.airbnb.lottie.value.a) this.b).a();
    }

    public d(j0 j0Var, float f) {
        this.b = j0Var;
        this.a = f;
    }
}
