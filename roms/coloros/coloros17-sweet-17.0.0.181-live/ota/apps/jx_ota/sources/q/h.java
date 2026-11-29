package q;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f12574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f12575b;
    public final boolean c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f12577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PendingIntent f12578g;

    public h(int i9, PendingIntent pendingIntent, String str) {
        IconCompat iconCompatA = i9 == 0 ? null : IconCompat.a(i9);
        Bundle bundle = new Bundle();
        this.d = true;
        this.f12575b = iconCompatA;
        if (iconCompatA != null) {
            int i10 = iconCompatA.f1360a;
            if ((i10 == -1 ? v.f.c(iconCompatA.f1361b) : i10) == 2) {
                this.f12576e = iconCompatA.b();
            }
        }
        this.f12577f = i.b(str);
        this.f12578g = pendingIntent;
        this.f12574a = bundle;
        this.c = true;
        this.d = true;
    }
}
