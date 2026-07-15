package com.google.android.material.motion;

import android.animation.TypeEvaluator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements TypeEvaluator {
    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        float[] fArr = (float[]) obj;
        float[] fArr2 = (float[]) obj2;
        return new float[]{com.google.android.material.animation.a.a(fArr[0], fArr2[0], f), com.google.android.material.animation.a.a(fArr[1], fArr2[1], f), com.google.android.material.animation.a.a(fArr[2], fArr2[2], f), com.google.android.material.animation.a.a(fArr[3], fArr2[3], f), com.google.android.material.animation.a.a(fArr[4], fArr2[4], f), com.google.android.material.animation.a.a(fArr[5], fArr2[5], f), com.google.android.material.animation.a.a(fArr[6], fArr2[6], f), com.google.android.material.animation.a.a(fArr[7], fArr2[7], f)};
    }
}
