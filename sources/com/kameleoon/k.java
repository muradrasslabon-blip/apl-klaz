package com.kameleoon;

import com.braze.models.r;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public final com.kameleoon.configuration.l a;
    public final com.kameleoon.configuration.d b;
    public final com.kameleoon.configuration.g c;

    public k(com.kameleoon.configuration.l lVar, com.kameleoon.configuration.d dVar, com.kameleoon.configuration.g gVar) {
        if (dVar == null) {
            r.c("experiment is marked non-null but is null");
            throw null;
        }
        if (gVar == null) {
            r.c("ruleType is marked non-null but is null");
            throw null;
        }
        this.a = lVar;
        this.b = dVar;
        this.c = gVar;
    }

    public final String toString() {
        return "EvaluatedExperiment{varByExp:" + this.a + ",experiment:" + this.b + ",ruleType:" + this.c + "}";
    }

    public k(com.kameleoon.configuration.l lVar, com.kameleoon.configuration.h hVar) {
        this.a = lVar;
        this.b = hVar.e;
        this.c = hVar.c;
    }
}
