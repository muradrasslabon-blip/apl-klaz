package androidx.camera.video.internal.encoder;

import android.media.MediaCodecInfo;
import android.util.Range;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class w implements u {
    public static final v c = new v();
    public final MediaCodecInfo.CodecCapabilities a;
    public final MediaCodecInfo.VideoCapabilities b;

    public w(MediaCodecInfo mediaCodecInfo, String str) throws InvalidConfigException {
        mediaCodecInfo.getClass();
        str.getClass();
        mediaCodecInfo.getClass();
        str.getClass();
        try {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
            capabilitiesForType.getClass();
            this.a = capabilitiesForType;
            MediaCodecInfo.VideoCapabilities videoCapabilities = this.a.getVideoCapabilities();
            videoCapabilities.getClass();
            this.b = videoCapabilities;
        } catch (RuntimeException e) {
            throw new InvalidConfigException("Unable to get CodecCapabilities for mime: ".concat(str), e);
        }
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final boolean a() {
        return true;
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final Range b(int i) {
        try {
            Range<Integer> supportedWidthsFor = this.b.getSupportedWidthsFor(i);
            supportedWidthsFor.getClass();
            return supportedWidthsFor;
        } finally {
        }
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final int c() {
        return this.b.getHeightAlignment();
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final boolean d(int i, int i2) {
        return this.b.isSizeSupported(i, i2);
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final int f() {
        return this.b.getWidthAlignment();
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final Range g() {
        Range<Integer> bitrateRange = this.b.getBitrateRange();
        bitrateRange.getClass();
        return bitrateRange;
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final Range h(int i) {
        try {
            Range<Integer> supportedHeightsFor = this.b.getSupportedHeightsFor(i);
            supportedHeightsFor.getClass();
            return supportedHeightsFor;
        } finally {
        }
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final Range i() {
        Range<Integer> supportedWidths = this.b.getSupportedWidths();
        supportedWidths.getClass();
        return supportedWidths;
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final Range j() {
        Range<Integer> supportedHeights = this.b.getSupportedHeights();
        supportedHeights.getClass();
        return supportedHeights;
    }
}
