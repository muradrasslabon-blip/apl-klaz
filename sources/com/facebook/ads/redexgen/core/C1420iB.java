package com.facebook.ads.redexgen.core;

import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C1420iB implements InterfaceC0628Om {
    public final SharedPreferences A00;

    public C1420iB(SharedPreferences sharedPreferences) {
        this.A00 = sharedPreferences;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0628Om
    public final C1421iC A6I() {
        return new C1421iC(this.A00.edit());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0628Om
    public final long A8Q(String str, long j) {
        return this.A00.getLong(str, j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0628Om
    public final String A9E(String str, String str2) {
        return this.A00.getString(str, str2);
    }
}
