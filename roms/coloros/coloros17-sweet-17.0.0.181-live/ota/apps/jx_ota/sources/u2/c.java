package u2;

import java.util.Observable;

/* JADX INFO: loaded from: classes.dex */
public final class c extends Observable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13233b;
    public int c;

    public final void a(int i9) {
        int iMin = Math.min(Math.max(i9, this.c), this.f13233b);
        int i10 = this.f13232a;
        this.f13232a = iMin;
        setChanged();
        notifyObservers(Integer.valueOf(i10));
    }
}
