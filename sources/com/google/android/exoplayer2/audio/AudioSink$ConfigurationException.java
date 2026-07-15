package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class AudioSink$ConfigurationException extends Exception {
    public final Format a;

    public AudioSink$ConfigurationException(AudioProcessor$UnhandledAudioFormatException audioProcessor$UnhandledAudioFormatException, Format format) {
        super(audioProcessor$UnhandledAudioFormatException);
        this.a = format;
    }

    public AudioSink$ConfigurationException(String str, Format format) {
        super(str);
        this.a = format;
    }
}
