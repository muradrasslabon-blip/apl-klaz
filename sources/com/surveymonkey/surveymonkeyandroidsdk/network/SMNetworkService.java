package com.surveymonkey.surveymonkeyandroidsdk.network;

import com.amazon.device.ads.DtbConstants;
import com.behaviosec.android.BuildConfig;
import kotlin.coroutines.Continuation;
import retrofit2.http.f;
import retrofit2.http.s;
import retrofit2.http.y;

/* JADX INFO: loaded from: classes4.dex */
public interface SMNetworkService {
    @f
    Object getResponse(@y String str, Continuation<? super String> continuation);

    @f("{token}")
    Object getResponseByToken(@s(encoded = BuildConfig.BUILT_AS_MODULE, value = DtbConstants.AMZN_BIDDER_TOKEN_KEY) String str, Continuation<? super String> continuation);
}
