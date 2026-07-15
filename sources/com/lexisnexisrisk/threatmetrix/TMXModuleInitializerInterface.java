package com.lexisnexisrisk.threatmetrix;

import android.util.Pair;

/* JADX INFO: loaded from: classes5.dex */
public interface TMXModuleInitializerInterface extends TMXModuleMetadataProviderInterface {
    String getNativeLibName();

    Pair<String, Object> initialize();
}
