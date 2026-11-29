package o5;

import java.util.Observable;

/* JADX INFO: loaded from: classes.dex */
public final class c extends Observable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7586c;

    public final void a(int i7) {
        int iMin = Math.min(Math.max(i7, this.f7586c), this.f7585b);
        int i10 = this.f7584a;
        this.f7584a = iMin;
        setChanged();
        notifyObservers(Integer.valueOf(i10));
    }
}
