package com.surveymonkey.surveymonkeyandroidsdk;

import com.surveymonkey.surveymonkeyandroidsdk.utils.SMError;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public interface SMFeedbackFragmentListener {
    void onFetchRespondentFailure(SMError sMError);

    void onFetchRespondentSuccess(JSONObject jSONObject);
}
