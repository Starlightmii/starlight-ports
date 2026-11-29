package z5;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.core.view.h f13742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FloatingActionButton f13743b;

    public h(FloatingActionButton floatingActionButton, androidx.core.view.h hVar) {
        this.f13743b = floatingActionButton;
        this.f13742a = hVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof h) && ((h) obj).f13742a.equals(this.f13742a);
    }

    public final int hashCode() {
        return this.f13742a.hashCode();
    }
}
