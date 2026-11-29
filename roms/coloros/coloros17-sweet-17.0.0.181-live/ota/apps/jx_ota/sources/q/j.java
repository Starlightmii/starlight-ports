package q;

import android.app.Notification;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12594b;
    public final String c;
    public final Notification d;

    public j(String str, int i9, String str2, Notification notification) {
        this.f12593a = str;
        this.f12594b = i9;
        this.c = str2;
        this.d = notification;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NotifyTask[packageName:");
        sb2.append(this.f12593a);
        sb2.append(", id:");
        sb2.append(this.f12594b);
        sb2.append(", tag:");
        return androidx.view.e.p(sb2, this.c, "]");
    }
}
