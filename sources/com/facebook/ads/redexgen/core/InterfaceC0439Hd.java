package com.facebook.ads.redexgen.core;

import android.net.Uri;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public interface InterfaceC0439Hd {
    void A6e(C1892qI c1892qI);

    int AIp(InterfaceC00722c interfaceC00722c, int i, boolean z) throws IOException;

    int AIq(InterfaceC00722c interfaceC00722c, int i, boolean z, int i2) throws IOException;

    void AIr(C01394v c01394v, int i);

    void AIs(C01394v c01394v, int i, int i2);

    void AIu(long j, int i, int i2, int i3, C0437Hb c0437Hb);

    @MetaExoPlayerCustomization("New Meta API")
    void AKf(Uri uri);
}
