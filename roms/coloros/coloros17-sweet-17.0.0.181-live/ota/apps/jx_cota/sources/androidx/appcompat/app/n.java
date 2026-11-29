package androidx.appcompat.app;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class n implements z0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f402a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f403b;

    public n(z0.d dVar) {
        ka.i.e(dVar, "registry");
        this.f403b = new LinkedHashSet();
        dVar.c("androidx.savedstate.Restarter", this);
    }

    @Override // z0.c
    public final Bundle a() {
        switch (this.f402a) {
            case 0:
                Bundle bundle = new Bundle();
                ((AppCompatActivity) this.f403b).s().getClass();
                return bundle;
            default:
                Bundle bundle2 = new Bundle();
                bundle2.putStringArrayList("classes_to_restore", new ArrayList<>((LinkedHashSet) this.f403b));
                return bundle2;
        }
    }

    public n(AppCompatActivity appCompatActivity) {
        this.f403b = appCompatActivity;
    }
}
