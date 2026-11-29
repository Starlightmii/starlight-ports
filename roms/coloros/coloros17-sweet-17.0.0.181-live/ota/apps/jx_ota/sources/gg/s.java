package gg;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s {
    public static int a(int i9, int i10, int i11) throws IOException {
        if ((i10 & 8) != 0) {
            i9--;
        }
        if (i11 <= i9) {
            return i9 - i11;
        }
        throw new IOException(androidx.view.e.g(i11, "PROTOCOL_ERROR padding ", i9, " > remaining length "));
    }
}
