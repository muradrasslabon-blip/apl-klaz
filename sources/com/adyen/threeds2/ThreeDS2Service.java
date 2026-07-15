package com.adyen.threeds2;

import android.content.Context;
import atd.e.ChallengeResultError;
import com.adyen.threeds2.customization.UiCustomization;
import com.adyen.threeds2.parameters.ConfigParameters;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface ThreeDS2Service {
    public static final ThreeDS2Service INSTANCE = ChallengeResultError.getDeviceData;

    void cleanup(Context context);

    TransactionResult createTransaction(String str, String str2);

    String getSDKVersion();

    List<Warning> getWarnings();

    InitializeResult initialize(Context context, ConfigParameters configParameters, String str, UiCustomization uiCustomization);
}
