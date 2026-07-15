package com.facebook.ads.redexgen.core;

import android.net.Uri;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C1684mt implements InterfaceC0439Hd {
    public final byte[] A00 = new byte[4096];

    @Override // com.facebook.ads.redexgen.core.InterfaceC0439Hd
    public final /* synthetic */ int AIp(InterfaceC00722c interfaceC00722c, int i, boolean z) {
        return AbstractC0436Ha.A00(this, interfaceC00722c, i, z);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0439Hd
    public final /* synthetic */ void AIr(C01394v c01394v, int i) {
        AbstractC0436Ha.A01(this, c01394v, i);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0439Hd
    public final void A6e(C1892qI c1892qI) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0439Hd
    public final int AIq(InterfaceC00722c interfaceC00722c, int i, boolean z, int i2) throws IOException {
        int bytesSkipped = interfaceC00722c.read(this.A00, 0, Math.min(this.A00.length, i));
        if (bytesSkipped == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return bytesSkipped;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0439Hd
    public final void AIs(C01394v c01394v, int i, int i2) {
        c01394v.A0g(i);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0439Hd
    public final void AIu(long j, int i, int i2, int i3, C0437Hb c0437Hb) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC0439Hd
    @MetaExoPlayerCustomization("New API added for Meta")
    public final void AKf(Uri uri) {
    }
}
