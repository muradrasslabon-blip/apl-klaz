package com.facebook.ads.redexgen.core;

import android.media.AudioDeviceInfo;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8z, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public interface InterfaceC02438z {
    void A59(C1892qI c1892qI, int i, int[] iArr) throws C02388s;

    void A5z();

    void A6M();

    void A6T();

    long A7f(boolean z);

    C1871px A8m();

    boolean A9e(ByteBuffer byteBuffer, long j, int i) throws C02428y, C02398t;

    void A9h();

    boolean A9o();

    boolean AAP();

    void AH0();

    void AH2() throws C02428y;

    void AJG(C1898qQ c1898qQ);

    void AJH(int i);

    void AJI(AnonymousClass21 anonymousClass21);

    @MetaExoPlayerCustomization(type = {"NEW_METHOD"}, value = "Enable Retry Audio Track")
    void AJQ(boolean z);

    void AJV(InterfaceC02408v interfaceC02408v);

    void AJd(C1871px c1871px);

    void AJg(C8O c8o);

    void AJi(AudioDeviceInfo audioDeviceInfo);

    void AJo(boolean z);

    boolean AKN(C1892qI c1892qI);

    @MetaExoPlayerCustomization(type = {"TEMPORARY"}, value = "Old API that can be removed when we move to MediaCodecRenderer2")
    boolean AKP(int i, int i2);

    void flush();

    void pause();

    void setVolume(float f);
}
