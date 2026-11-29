package z8;

import android.database.MatrixCursor;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class a extends MatrixCursor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f11123b = {"col"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bundle f11124a;

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final Bundle getExtras() {
        return this.f11124a;
    }
}
