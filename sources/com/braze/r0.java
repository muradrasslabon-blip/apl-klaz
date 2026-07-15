package com.braze;

import com.braze.Braze;
import com.braze.enums.DelayedInitializationAnalyticsBehavior;
import com.braze.enums.Gender;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Serializable b;

    public /* synthetic */ r0(int i, Serializable serializable) {
        this.a = i;
        this.b = serializable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Serializable serializable = this.b;
        switch (i) {
            case 0:
                return Braze.publishError$lambda$206((Throwable) serializable);
            case 1:
                return Braze.Companion.enableDelayedInitialization$lambda$35((DelayedInitializationAnalyticsBehavior) serializable);
            default:
                return BrazeUser.setGender$lambda$17((Gender) serializable);
        }
    }
}
