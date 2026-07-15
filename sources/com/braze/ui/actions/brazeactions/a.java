package com.braze.ui.actions.brazeactions;

import com.braze.ui.actions.brazeactions.BrazeActionParser;
import com.braze.ui.actions.brazeactions.steps.StepData;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BrazeActionParser.ActionType b;
    public final /* synthetic */ StepData c;

    public /* synthetic */ a(BrazeActionParser.ActionType actionType, StepData stepData, int i) {
        this.a = i;
        this.b = actionType;
        this.c = stepData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        StepData stepData = this.c;
        BrazeActionParser.ActionType actionType = this.b;
        switch (i) {
            case 0:
                return BrazeActionParser.getActionType$lambda$9(actionType, stepData);
            default:
                return BrazeActionParser.parse$lambda$5(actionType, stepData);
        }
    }
}
