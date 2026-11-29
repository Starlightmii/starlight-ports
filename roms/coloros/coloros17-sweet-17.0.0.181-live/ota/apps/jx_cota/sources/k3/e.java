package k3;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import s3.o;

/* JADX INFO: loaded from: classes.dex */
public final class e implements p3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o3.c f6509c;
    public final Handler d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f6511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f6512g;

    public e(Handler handler, int i7, long j) {
        if (!o.i(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
        }
        this.f6507a = Integer.MIN_VALUE;
        this.f6508b = Integer.MIN_VALUE;
        this.d = handler;
        this.f6510e = i7;
        this.f6511f = j;
    }

    @Override // p3.d
    public final void a(Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.e
    public final void b() {
    }

    @Override // p3.d
    public final void c(o3.c cVar) {
        this.f6509c = cVar;
    }

    @Override // p3.d
    public final void d(Drawable drawable) {
    }

    @Override // p3.d
    public final o3.c e() {
        return this.f6509c;
    }

    @Override // p3.d
    public final void f(Drawable drawable) {
        this.f6512g = null;
    }

    @Override // p3.d
    public final void g(Object obj) {
        this.f6512g = (Bitmap) obj;
        Handler handler = this.d;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f6511f);
    }

    @Override // com.bumptech.glide.manager.e
    public final void h() {
    }

    @Override // com.bumptech.glide.manager.e
    public final void i() {
    }

    @Override // p3.d
    public final void j(o3.f fVar) {
    }

    @Override // p3.d
    public final void k(o3.f fVar) throws Throwable {
        fVar.m(this.f6507a, this.f6508b);
    }
}
