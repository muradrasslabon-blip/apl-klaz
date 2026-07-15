package ebk.ui.pro_trial.advantages;

import com.ebay.kleinanzeigen.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    public final int a;
    public final int b;
    public final Integer c;

    public c(int i, int i2, int i3) {
        Integer numValueOf = (i3 & 4) != 0 ? null : Integer.valueOf(R.string.ka_pro_trial_advantage_auto_cancellation_description_clickable);
        this.a = i;
        this.b = i2;
        this.c = numValueOf;
    }

    public Function0 a() {
        return null;
    }
}
