package com.braze.ui.actions.brazeactions.steps;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ StepData c;

    public /* synthetic */ a(int i, StepData stepData, int i2) {
        this.a = i2;
        this.b = i;
        this.c = stepData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        StepData stepData = this.c;
        int i2 = this.b;
        switch (i) {
            case 0:
                return StepData.isArgString$lambda$5(i2, stepData);
            case 1:
                return StepData.isArgOptionalJsonObject$lambda$6(i2, stepData);
            default:
                return StepData.isArgCountInBounds$lambda$3(i2, stepData);
        }
    }
}
