package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.camera.camera2.pipe.g1;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements d {
    public final float a;

    public a(float f) {
        this.a = f;
    }

    @Override // com.google.android.material.shape.d
    public final float a(RectF rectF) {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.a == ((a) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a)});
    }

    public final String toString() {
        return g1.l(this.a, "px", new StringBuilder());
    }
}
