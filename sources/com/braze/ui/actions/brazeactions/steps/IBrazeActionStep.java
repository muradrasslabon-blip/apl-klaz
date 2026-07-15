package com.braze.ui.actions.brazeactions.steps;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public interface IBrazeActionStep {
    boolean isValid(StepData stepData);

    void run(Context context, StepData stepData);
}
