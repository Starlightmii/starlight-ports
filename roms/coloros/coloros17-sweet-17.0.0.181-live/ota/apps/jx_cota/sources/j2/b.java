package j2;

import android.content.Context;
import android.util.ArrayMap;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayMap f6441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f6442c;

    public b(b bVar) {
        this.f6440a = bVar.f6440a;
        this.f6441b = bVar.f6441b;
        this.f6442c = bVar.f6442c;
    }

    public b(Context context) {
        this.f6441b = null;
        this.f6442c = null;
        this.f6440a = context;
    }
}
