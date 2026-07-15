package androidx.compose.ui.tooling.animation;

import androidx.compose.animation.tooling.ComposeAnimation;
import androidx.compose.animation.tooling.ComposeAnimationType;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements ComposeAnimation {
    public static final boolean a;

    static {
        ComposeAnimationType[] composeAnimationTypeArrValues = ComposeAnimationType.values();
        int length = composeAnimationTypeArrValues.length;
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (kotlin.jvm.internal.n.d(composeAnimationTypeArrValues[i].name(), "UNSUPPORTED")) {
                z = true;
                break;
            }
            i++;
        }
        a = z;
    }

    public o() {
        ComposeAnimationType composeAnimationType = ComposeAnimationType.UNSUPPORTED;
    }
}
