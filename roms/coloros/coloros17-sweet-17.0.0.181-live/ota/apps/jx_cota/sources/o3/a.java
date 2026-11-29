package o3;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import g3.m;
import g3.r;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import s3.o;
import x2.h;
import x2.i;
import z2.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7533a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7539h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7542l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7543m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7545o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f7534b = l.d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.bumptech.glide.f f7535c = com.bumptech.glide.f.f2914c;
    public boolean d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7536e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7537f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public x2.f f7538g = r3.a.f8503b;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i f7540i = new i();
    public s3.c j = new s3.c();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Class f7541k = Object.class;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7544n = true;

    public static boolean f(int i7, int i10) {
        return (i7 & i10) != 0;
    }

    public a a(a aVar) {
        if (this.f7543m) {
            return clone().a(aVar);
        }
        int i7 = aVar.f7533a;
        if (f(aVar.f7533a, 1048576)) {
            this.f7545o = aVar.f7545o;
        }
        if (f(aVar.f7533a, 4)) {
            this.f7534b = aVar.f7534b;
        }
        if (f(aVar.f7533a, 8)) {
            this.f7535c = aVar.f7535c;
        }
        if (f(aVar.f7533a, 16)) {
            this.f7533a &= -33;
        }
        if (f(aVar.f7533a, 32)) {
            this.f7533a &= -17;
        }
        if (f(aVar.f7533a, 64)) {
            this.f7533a &= -129;
        }
        if (f(aVar.f7533a, 128)) {
            this.f7533a &= -65;
        }
        if (f(aVar.f7533a, CpioConstants.C_IRUSR)) {
            this.d = aVar.d;
        }
        if (f(aVar.f7533a, 512)) {
            this.f7537f = aVar.f7537f;
            this.f7536e = aVar.f7536e;
        }
        if (f(aVar.f7533a, 1024)) {
            this.f7538g = aVar.f7538g;
        }
        if (f(aVar.f7533a, 4096)) {
            this.f7541k = aVar.f7541k;
        }
        if (f(aVar.f7533a, 8192)) {
            this.f7533a &= -16385;
        }
        if (f(aVar.f7533a, 16384)) {
            this.f7533a &= -8193;
        }
        if (f(aVar.f7533a, 131072)) {
            this.f7539h = aVar.f7539h;
        }
        if (f(aVar.f7533a, 2048)) {
            this.j.putAll(aVar.j);
            this.f7544n = aVar.f7544n;
        }
        this.f7533a |= aVar.f7533a;
        this.f7540i.f10413b.i(aVar.f7540i.f10413b);
        j();
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            a aVar = (a) super.clone();
            i iVar = new i();
            aVar.f7540i = iVar;
            iVar.f10413b.i(this.f7540i.f10413b);
            s3.c cVar = new s3.c();
            aVar.j = cVar;
            cVar.putAll(this.j);
            aVar.f7542l = false;
            aVar.f7543m = false;
            return aVar;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public final a c(Class cls) {
        if (this.f7543m) {
            return clone().c(cls);
        }
        this.f7541k = cls;
        this.f7533a |= 4096;
        j();
        return this;
    }

    public final a d(l lVar) {
        if (this.f7543m) {
            return clone().d(lVar);
        }
        this.f7534b = lVar;
        this.f7533a |= 4;
        j();
        return this;
    }

    public final boolean e(a aVar) {
        aVar.getClass();
        if (Float.compare(1.0f, 1.0f) != 0) {
            return false;
        }
        char[] cArr = o.f8879a;
        return this.d == aVar.d && this.f7536e == aVar.f7536e && this.f7537f == aVar.f7537f && this.f7539h == aVar.f7539h && this.f7534b.equals(aVar.f7534b) && this.f7535c == aVar.f7535c && this.f7540i.equals(aVar.f7540i) && this.j.equals(aVar.j) && this.f7541k.equals(aVar.f7541k) && this.f7538g.equals(aVar.f7538g);
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return e((a) obj);
        }
        return false;
    }

    public final a g(m mVar, g3.e eVar) {
        if (this.f7543m) {
            return clone().g(mVar, eVar);
        }
        k(m.f6025g, mVar);
        return o(eVar, false);
    }

    public final a h(int i7, int i10) {
        if (this.f7543m) {
            return clone().h(i7, i10);
        }
        this.f7537f = i7;
        this.f7536e = i10;
        this.f7533a |= 512;
        j();
        return this;
    }

    public int hashCode() {
        char[] cArr = o.f8879a;
        return o.h(o.h(o.h(o.h(o.h(o.h(o.h(o.g(0, o.g(0, o.g(1, o.g(this.f7539h ? 1 : 0, o.g(this.f7537f, o.g(this.f7536e, o.g(this.d ? 1 : 0, o.h(o.g(0, o.h(o.g(0, o.h(o.g(0, o.g(Float.floatToIntBits(1.0f), 17)), null)), null)), null)))))))), this.f7534b), this.f7535c), this.f7540i), this.j), this.f7541k), this.f7538g), null);
    }

    public final a i() {
        com.bumptech.glide.f fVar = com.bumptech.glide.f.d;
        if (this.f7543m) {
            return clone().i();
        }
        this.f7535c = fVar;
        this.f7533a |= 8;
        j();
        return this;
    }

    public final void j() {
        if (this.f7542l) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    public final a k(h hVar, m mVar) {
        if (this.f7543m) {
            return clone().k(hVar, mVar);
        }
        s3.g.b(hVar);
        this.f7540i.f10413b.put(hVar, mVar);
        j();
        return this;
    }

    public final a l(r3.b bVar) {
        if (this.f7543m) {
            return clone().l(bVar);
        }
        this.f7538g = bVar;
        this.f7533a |= 1024;
        j();
        return this;
    }

    public final a m() {
        if (this.f7543m) {
            return clone().m();
        }
        this.d = false;
        this.f7533a |= CpioConstants.C_IRUSR;
        j();
        return this;
    }

    public final a n(Class cls, x2.m mVar, boolean z10) {
        if (this.f7543m) {
            return clone().n(cls, mVar, z10);
        }
        s3.g.b(mVar);
        this.j.put(cls, mVar);
        int i7 = this.f7533a;
        this.f7533a = 67584 | i7;
        this.f7544n = false;
        if (z10) {
            this.f7533a = i7 | 198656;
            this.f7539h = true;
        }
        j();
        return this;
    }

    public final a o(x2.m mVar, boolean z10) {
        if (this.f7543m) {
            return clone().o(mVar, z10);
        }
        r rVar = new r(mVar, z10);
        n(Bitmap.class, mVar, z10);
        n(Drawable.class, rVar, z10);
        n(BitmapDrawable.class, rVar, z10);
        n(k3.c.class, new k3.d(mVar), z10);
        j();
        return this;
    }

    public final a p() {
        if (this.f7543m) {
            return clone().p();
        }
        this.f7545o = true;
        this.f7533a |= 1048576;
        j();
        return this;
    }
}
