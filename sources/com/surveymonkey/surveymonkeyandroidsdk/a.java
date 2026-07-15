package com.surveymonkey.surveymonkeyandroidsdk;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements ActivityResultCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ SMFeedbackFragment b;

    public /* synthetic */ a(SMFeedbackFragment sMFeedbackFragment, int i) {
        this.a = i;
        this.b = sMFeedbackFragment;
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public final void a(Object obj) {
        int i = this.a;
        SMFeedbackFragment sMFeedbackFragment = this.b;
        switch (i) {
            case 0:
                SMFeedbackFragment.k(sMFeedbackFragment, (ActivityResult) obj);
                break;
            default:
                SMFeedbackFragment.j(sMFeedbackFragment, (Boolean) obj);
                break;
        }
    }
}
