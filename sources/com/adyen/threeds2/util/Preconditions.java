package com.adyen.threeds2.util;

import androidx.camera.camera2.adapter.b0;
import com.adyen.threeds2.exception.InvalidInputException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class Preconditions {
    private Preconditions() {
    }

    public static void requireNonEmpty(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            throw new InvalidInputException(b0.c(str, " must not be empty."), null);
        }
    }

    public static void requireNonLessThan(String str, int i, int i2) {
        if (i >= i2) {
            return;
        }
        throw new InvalidInputException(str + " must not be less than " + i2 + ".", null);
    }

    public static void requireNonNegative(String str, int i) {
        if (i < 0) {
            throw new InvalidInputException(b0.c(str, " must not be negative."), null);
        }
    }

    public static void requireNonNull(String str, Object obj) {
        if (obj == null) {
            throw new InvalidInputException(b0.c(str, " must not be null."), null);
        }
    }
}
