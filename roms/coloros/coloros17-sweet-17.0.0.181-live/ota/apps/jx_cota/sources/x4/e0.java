package x4;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10519c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f10522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f10523h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f10524i;

    public final f0 a() {
        f0 f0Var = new f0();
        f0Var.f10529b = 0;
        f0Var.d = 0;
        f0Var.f10528a = this.f10517a;
        f0Var.f10533g = this.f10522g;
        f0Var.j = this.f10520e;
        f0Var.f10534h = this.f10523h;
        f0Var.f10535i = this.f10521f;
        f0Var.f10530c = this.d;
        f0Var.f10532f = this.f10519c;
        f0Var.f10531e = 7;
        f0Var.f10529b = this.f10518b;
        ArrayList arrayList = this.f10524i;
        if (arrayList != null) {
            f0Var.f10536k = arrayList;
            this.f10524i = null;
        }
        return f0Var;
    }

    public final void b() {
        this.f10517a = -1;
        this.f10522g = null;
        this.f10520e = true;
        this.f10523h = null;
        this.f10521f = false;
        this.d = -1;
        this.f10519c = -1;
        this.f10518b = 0;
        this.f10524i = null;
    }
}
