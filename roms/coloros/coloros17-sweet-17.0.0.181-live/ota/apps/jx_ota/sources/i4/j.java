package i4;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f9758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9759b;
    public final /* synthetic */ com.google.android.gms.common.internal.b c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f9760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.internal.b f9761f;

    public j(com.google.android.gms.common.internal.b bVar, int i9, Bundle bundle) {
        Objects.requireNonNull(bVar);
        this.f9761f = bVar;
        Boolean bool = Boolean.TRUE;
        this.c = bVar;
        this.f9758a = bool;
        this.f9759b = false;
        this.d = i9;
        this.f9760e = bundle;
    }

    public abstract boolean a();

    public abstract void b(ConnectionResult connectionResult);
}
