package com.surveymonkey.surveymonkeyandroidsdk.repository;

import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public interface SurveyRepository {
    Object getResponse(String str, Continuation<? super JSONObject> continuation);

    Object getResponseByToken(String str, Continuation<? super JSONObject> continuation);
}
