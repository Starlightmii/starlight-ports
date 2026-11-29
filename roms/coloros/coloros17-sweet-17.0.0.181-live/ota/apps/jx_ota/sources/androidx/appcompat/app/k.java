package androidx.appcompat.app;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class k implements androidx.p001savedstate.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f481a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f482b;

    public k(androidx.appcompat.widget.b0 registry) {
        kotlin.jvm.internal.j.g(registry, "registry");
        this.f482b = new LinkedHashSet();
        registry.e("androidx.savedstate.Restarter", this);
    }

    @Override // androidx.p001savedstate.b
    public final Bundle a() {
        switch (this.f481a) {
            case 0:
                Bundle bundle = new Bundle();
                ((AppCompatActivity) this.f482b).j0().getClass();
                return bundle;
            default:
                Bundle bundle2 = new Bundle();
                bundle2.putStringArrayList("classes_to_restore", new ArrayList<>((LinkedHashSet) this.f482b));
                return bundle2;
        }
    }

    public k(AppCompatActivity appCompatActivity) {
        this.f482b = appCompatActivity;
    }
}
