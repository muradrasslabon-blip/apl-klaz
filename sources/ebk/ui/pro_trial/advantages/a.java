package ebk.ui.pro_trial.advantages;

import com.ebay.kleinanzeigen.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends c {
    public final Function0 d;

    public a(Function0 function0) {
        super(R.string.ka_pro_trial_advantage_auto_cancellation_title, R.string.ka_pro_trial_advantage_auto_cancellation_description, 8);
        this.d = function0;
    }

    @Override // ebk.ui.pro_trial.advantages.c
    public final Function0 a() {
        return this.d;
    }
}
