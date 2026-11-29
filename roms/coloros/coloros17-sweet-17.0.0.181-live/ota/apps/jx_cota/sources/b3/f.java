package b3;

import android.app.ActivityManager;
import android.content.Context;
import java.util.List;
import r8.n0;

/* JADX INFO: loaded from: classes.dex */
public final class f implements h1.b, l7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2532c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2533e;

    public f(Context context) {
        this.f2530a = 0;
        this.f2531b = 1;
        this.f2532c = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.d = activityManager;
        this.f2533e = new n0(context.getResources().getDisplayMetrics());
        if (activityManager.isLowRamDevice()) {
            this.f2531b = 0.0f;
        }
    }

    @Override // h1.b, l7.b
    public float a() {
        switch (this.f2530a) {
            case 1:
                return ((r1.a) a0.c.j((List) this.f2532c, 1)).a();
            default:
                return ((v7.a) a0.c.j((List) this.f2532c, 1)).a();
        }
    }

    @Override // h1.b, l7.b
    public boolean b(float f2) {
        switch (this.f2530a) {
            case 1:
                r1.a aVar = (r1.a) this.f2533e;
                r1.a aVar2 = (r1.a) this.d;
                if (aVar == aVar2 && this.f2531b == f2) {
                    return true;
                }
                this.f2533e = aVar2;
                this.f2531b = f2;
                return false;
            default:
                v7.a aVar3 = (v7.a) this.f2533e;
                v7.a aVar4 = (v7.a) this.d;
                if (aVar3 == aVar4 && this.f2531b == f2) {
                    return true;
                }
                this.f2533e = aVar4;
                this.f2531b = f2;
                return false;
        }
    }

    @Override // h1.b, l7.b
    public float c() {
        switch (this.f2530a) {
            case 1:
                return ((r1.a) ((List) this.f2532c).get(0)).b();
            default:
                return ((v7.a) ((List) this.f2532c).get(0)).b();
        }
    }

    @Override // l7.b
    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public v7.a mo1d() {
        return (v7.a) this.d;
    }

    @Override // h1.b, l7.b
    public boolean e(float f2) {
        switch (this.f2530a) {
            case 1:
                r1.a aVar = (r1.a) this.d;
                if (f2 >= aVar.b() && f2 < aVar.a()) {
                    return true ^ ((r1.a) this.d).c();
                }
                this.d = f(f2);
                return true;
            default:
                v7.a aVar2 = (v7.a) this.d;
                if (f2 >= aVar2.b() && f2 < aVar2.a()) {
                    return true ^ ((v7.a) this.d).c();
                }
                this.d = g(f2);
                return true;
        }
    }

    public r1.a f(float f2) {
        List list = (List) this.f2532c;
        r1.a aVar = (r1.a) a0.c.j(list, 1);
        if (f2 >= aVar.b()) {
            return aVar;
        }
        for (int size = list.size() - 2; size >= 1; size--) {
            r1.a aVar2 = (r1.a) list.get(size);
            if (((r1.a) this.d) != aVar2 && f2 >= aVar2.b() && f2 < aVar2.a()) {
                return aVar2;
            }
        }
        return (r1.a) list.get(0);
    }

    public v7.a g(float f2) {
        List list = (List) this.f2532c;
        v7.a aVar = (v7.a) a0.c.j(list, 1);
        if (f2 >= aVar.b()) {
            return aVar;
        }
        for (int size = list.size() - 2; size >= 1; size--) {
            v7.a aVar2 = (v7.a) list.get(size);
            if (((v7.a) this.d) != aVar2 && f2 >= aVar2.b() && f2 < aVar2.a()) {
                return aVar2;
            }
        }
        return (v7.a) list.get(0);
    }

    @Override // h1.b, l7.b
    public boolean isEmpty() {
        switch (this.f2530a) {
        }
        return false;
    }

    @Override // h1.b
    public r1.a d() {
        return (r1.a) this.d;
    }

    public f(List list, int i7) {
        this.f2530a = i7;
        switch (i7) {
            case 2:
                this.f2533e = null;
                this.f2531b = -1.0f;
                this.f2532c = list;
                this.d = g(0.0f);
                break;
            default:
                this.f2533e = null;
                this.f2531b = -1.0f;
                this.f2532c = list;
                this.d = f(0.0f);
                break;
        }
    }
}
