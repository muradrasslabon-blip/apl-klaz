package com.microsoft.clarity.models.ingest.analytics;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends a {
    public final /* synthetic */ int c;
    public final com.microsoft.clarity.models.ingest.d d;
    public final int e;
    public final float f;
    public final float g;
    public final boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(long j, com.microsoft.clarity.models.observers.f fVar, int i, float f, float f2, boolean z, int i2) {
        super(j, fVar);
        this.c = i2;
        switch (i2) {
            case 1:
                super(j, fVar);
                this.e = i;
                this.f = f;
                this.g = f2;
                this.h = z;
                this.d = com.microsoft.clarity.models.ingest.d.TouchEnd;
                break;
            case 2:
                super(j, fVar);
                this.e = i;
                this.f = f;
                this.g = f2;
                this.h = z;
                this.d = com.microsoft.clarity.models.ingest.d.TouchMove;
                break;
            case 3:
                super(j, fVar);
                this.e = i;
                this.f = f;
                this.g = f2;
                this.h = z;
                this.d = com.microsoft.clarity.models.ingest.d.TouchStart;
                break;
            default:
                this.e = i;
                this.f = f;
                this.g = f2;
                this.h = z;
                this.d = com.microsoft.clarity.models.ingest.d.TouchCancel;
                break;
        }
    }

    @Override // com.microsoft.clarity.models.ingest.j
    public final com.microsoft.clarity.models.ingest.d a() {
        switch (this.c) {
        }
        return this.d;
    }

    @Override // com.microsoft.clarity.models.ingest.j
    public final String b(long j) {
        switch (this.c) {
            case 0:
                StringBuilder sb = new StringBuilder("[");
                sb.append(this.a - j);
                sb.append(",");
                sb.append(this.d.a());
                sb.append(",0,");
                sb.append(StrictMath.round(this.f));
                sb.append(",");
                sb.append(StrictMath.round(this.g));
                sb.append(",");
                sb.append(this.e);
                sb.append(",\"");
                return s.y(sb, this.h, "\"]");
            case 1:
                StringBuilder sb2 = new StringBuilder("[");
                sb2.append(this.a - j);
                sb2.append(",");
                sb2.append(this.d.a());
                sb2.append(",0,");
                sb2.append(StrictMath.round(this.f));
                sb2.append(",");
                sb2.append(StrictMath.round(this.g));
                sb2.append(",");
                sb2.append(this.e);
                sb2.append(",\"");
                return s.y(sb2, this.h, "\"]");
            case 2:
                StringBuilder sb3 = new StringBuilder("[");
                sb3.append(this.a - j);
                sb3.append(",");
                sb3.append(this.d.a());
                sb3.append(",0,");
                sb3.append(StrictMath.round(this.f));
                sb3.append(",");
                sb3.append(StrictMath.round(this.g));
                sb3.append(",");
                sb3.append(this.e);
                sb3.append(",\"");
                return s.y(sb3, this.h, "\"]");
            default:
                StringBuilder sb4 = new StringBuilder("[");
                sb4.append(this.a - j);
                sb4.append(",");
                sb4.append(this.d.a());
                sb4.append(",0,");
                sb4.append(StrictMath.round(this.f));
                sb4.append(",");
                sb4.append(StrictMath.round(this.g));
                sb4.append(",");
                sb4.append(this.e);
                sb4.append(",\"");
                return s.y(sb4, this.h, "\"]");
        }
    }

    public final String toString() {
        switch (this.c) {
        }
        return b(0L);
    }
}
