package androidx.dynamicanimation.animation;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.Choreographer;
import androidx.collection.a1;
import androidx.compose.foundation.text.input.internal.e0;
import androidx.compose.ui.text.input.b0;
import androidx.compose.ui.text.input.y;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final ThreadLocal i = new ThreadLocal();
    public final e0 e;
    public b h;
    public final a1 a = new a1(0);
    public final ArrayList b = new ArrayList();
    public final com.google.firebase.platforminfo.c c = new com.google.firebase.platforminfo.c(this, 10);
    public final y d = new y(this, 3);
    public boolean f = false;
    public float g = 1.0f;

    public c(e0 e0Var) {
        this.e = e0Var;
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [android.animation.ValueAnimator$DurationScaleChangeListener, androidx.dynamicanimation.animation.a] */
    public final void a(f fVar) {
        ArrayList arrayList = this.b;
        if (arrayList.size() == 0) {
            ((Choreographer) this.e.b).postFrameCallback(new b0(this.d, 1));
            if (Build.VERSION.SDK_INT >= 33) {
                this.g = ValueAnimator.getDurationScale();
                if (this.h == null) {
                    this.h = new b(this);
                }
                final b bVar = this.h;
                if (bVar.a == null) {
                    ?? r1 = new ValueAnimator.DurationScaleChangeListener() { // from class: androidx.dynamicanimation.animation.a
                        @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                        public final void onChanged(float f) {
                            bVar.b.g = f;
                        }
                    };
                    bVar.a = r1;
                    ValueAnimator.registerDurationScaleChangeListener(r1);
                }
            }
        }
        if (arrayList.contains(fVar)) {
            return;
        }
        arrayList.add(fVar);
    }
}
