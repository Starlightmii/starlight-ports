package n6;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r7.b f7266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FloatingActionButton f7267b;

    public g(FloatingActionButton floatingActionButton, r7.b bVar) {
        this.f7267b = floatingActionButton;
        this.f7266a = bVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof g) && ((g) obj).f7266a.equals(this.f7266a);
    }

    public final int hashCode() {
        return this.f7266a.hashCode();
    }
}
