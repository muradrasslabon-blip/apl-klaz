package com.surveymonkey.surveymonkeyandroidsdk.listener;

import kotlin.c0;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public interface DialogButtonClickListener {
    void onNegativeButtonClick();

    Object onPositiveButtonClick(int i, String str, JSONObject[] jSONObjectArr, Continuation<? super c0> continuation);
}
