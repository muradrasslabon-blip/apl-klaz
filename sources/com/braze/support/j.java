package com.braze.support;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Function0 {
    public final /* synthetic */ String a;

    public j(String str) {
        this.a = str;
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return androidx.appcompat.app.s.r("Failed to create valid enum from string: ", this.a);
    }
}
