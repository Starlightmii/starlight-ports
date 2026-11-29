package x2;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class c extends IOException {
    private static final long serialVersionUID = 1;

    public c(String str, int i7, IOException iOException) {
        super(str + ", status code: " + i7, iOException);
    }
}
