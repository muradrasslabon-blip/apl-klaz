package com.kameleoon.data.visitor;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f {
    public final /* synthetic */ int a;
    public final /* synthetic */ Map.Entry b;

    public /* synthetic */ f(Map.Entry entry, int i) {
        this.a = i;
        this.b = entry;
    }

    public final Long a() {
        int i = this.a;
        Map.Entry entry = this.b;
        switch (i) {
        }
        return Long.valueOf(((e) entry.getValue()).a);
    }
}
