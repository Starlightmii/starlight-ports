package com.google.android.gms.internal.amapi;

import dc.a;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class zzaqr extends IOException {
    public zzaqr() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public zzaqr(long j2, long j3, int i9, Throwable th) {
        Locale locale = Locale.US;
        StringBuilder sbK = a.k("Pos: ", j2, ", limit: ");
        sbK.append(j3);
        sbK.append(", len: ");
        sbK.append(i9);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbK.toString()), th);
    }

    public zzaqr(Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
    }
}
