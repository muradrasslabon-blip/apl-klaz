package androidx.camera.video.internal.workaround;

import android.os.Build;
import android.util.Range;
import android.util.Size;
import androidx.camera.video.internal.compat.quirk.MediaCodecInfoReportIncorrectInfoQuirk;
import androidx.camera.video.internal.encoder.u;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements u {
    public final u a;
    public final Range b;
    public final Range c;
    public final HashSet d;

    public d(u uVar) {
        this.a = uVar;
        HashSet hashSet = new HashSet();
        this.d = hashSet;
        int iF = uVar.f();
        Range rangeCreate = Range.create(Integer.valueOf(iF), Integer.valueOf(((int) Math.ceil(4096.0d / ((double) iF))) * iF));
        rangeCreate.getClass();
        this.b = rangeCreate;
        int iC = uVar.c();
        Range rangeCreate2 = Range.create(Integer.valueOf(iC), Integer.valueOf(((int) Math.ceil(2160.0d / ((double) iC))) * iC));
        rangeCreate2.getClass();
        this.c = rangeCreate2;
        Set setSingleton = MediaCodecInfoReportIncorrectInfoQuirk.a.contains(Build.MODEL.toLowerCase(Locale.US)) ? Collections.singleton(new Size(1920, 1080)) : Collections.EMPTY_SET;
        setSingleton.getClass();
        hashSet.addAll(setSingleton);
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final boolean a() {
        return this.a.a();
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final Range b(int i) {
        Integer numValueOf = Integer.valueOf(i);
        Range range = this.c;
        boolean zContains = range.contains(numValueOf);
        u uVar = this.a;
        if (zContains && i % uVar.c() == 0) {
            return this.b;
        }
        StringBuilder sb = new StringBuilder("Not supported height: ");
        sb.append(i);
        sb.append(" which is not in ");
        sb.append(range);
        int iC = uVar.c();
        sb.append(" or can not be divided by alignment ");
        sb.append(iC);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final int c() {
        return this.a.c();
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final boolean d(int i, int i2) {
        u uVar = this.a;
        if (uVar.d(i, i2)) {
            return true;
        }
        HashSet<Size> hashSet = this.d;
        if (hashSet == null || !hashSet.isEmpty()) {
            for (Size size : hashSet) {
                if (size.getWidth() == i && size.getHeight() == i2) {
                    return true;
                }
            }
        }
        return this.b.contains(Integer.valueOf(i)) && this.c.contains(Integer.valueOf(i2)) && i % uVar.f() == 0 && i2 % uVar.c() == 0;
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final int f() {
        return this.a.f();
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final Range g() {
        return this.a.g();
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final Range h(int i) {
        Integer numValueOf = Integer.valueOf(i);
        Range range = this.b;
        boolean zContains = range.contains(numValueOf);
        u uVar = this.a;
        if (zContains && i % uVar.f() == 0) {
            return this.c;
        }
        StringBuilder sb = new StringBuilder("Not supported width: ");
        sb.append(i);
        sb.append(" which is not in ");
        sb.append(range);
        int iF = uVar.f();
        sb.append(" or can not be divided by alignment ");
        sb.append(iF);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final Range i() {
        return this.b;
    }

    @Override // androidx.camera.video.internal.encoder.u
    public final Range j() {
        return this.c;
    }
}
