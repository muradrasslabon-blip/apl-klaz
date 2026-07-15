package com.confiant.android.sdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public enum z {
    AllowExcludeInclude("allow<-exclude<-include"),
    DisallowIncludeExclude("disallow<-include<-exclude");

    public static final y b = new y();
    public final String a;

    z(String str) {
        this.a = str;
    }
}
