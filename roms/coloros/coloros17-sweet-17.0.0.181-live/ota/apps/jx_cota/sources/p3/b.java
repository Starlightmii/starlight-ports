package p3;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.bumptech.glide.R$id;
import java.util.ArrayList;
import n6.k;
import o3.f;
import s3.g;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f8123e = R$id.glide_custom_view_target_tag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f8124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f8125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Animatable f8126c;
    public final /* synthetic */ int d;

    public b(ImageView imageView, int i7) {
        this.d = i7;
        g.c(imageView, "Argument must not be null");
        this.f8124a = imageView;
        this.f8125b = new e(imageView);
    }

    @Override // p3.d
    public final void a(Drawable drawable) {
        l(null);
        this.f8126c = null;
        this.f8124a.setImageDrawable(drawable);
    }

    @Override // com.bumptech.glide.manager.e
    public final void b() {
        Animatable animatable = this.f8126c;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // p3.d
    public final void c(o3.c cVar) {
        this.f8124a.setTag(f8123e, cVar);
    }

    @Override // p3.d
    public final void d(Drawable drawable) {
        l(null);
        this.f8126c = null;
        this.f8124a.setImageDrawable(drawable);
    }

    @Override // p3.d
    public final o3.c e() {
        Object tag = this.f8124a.getTag(f8123e);
        if (tag == null) {
            return null;
        }
        if (tag instanceof o3.c) {
            return (o3.c) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // p3.d
    public final void f(Drawable drawable) {
        e eVar = this.f8125b;
        ViewTreeObserver viewTreeObserver = eVar.f8127a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(eVar.f8129c);
        }
        eVar.f8129c = null;
        eVar.f8128b.clear();
        Animatable animatable = this.f8126c;
        if (animatable != null) {
            animatable.stop();
        }
        l(null);
        this.f8126c = null;
        this.f8124a.setImageDrawable(drawable);
    }

    @Override // p3.d
    public final void g(Object obj) {
        l(obj);
        if (!(obj instanceof Animatable)) {
            this.f8126c = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.f8126c = animatable;
        animatable.start();
    }

    @Override // com.bumptech.glide.manager.e
    public final void h() {
        Animatable animatable = this.f8126c;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // p3.d
    public final void j(f fVar) {
        this.f8125b.f8128b.remove(fVar);
    }

    @Override // p3.d
    public final void k(f fVar) throws Throwable {
        e eVar = this.f8125b;
        ImageView imageView = eVar.f8127a;
        int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int iA = eVar.a(imageView.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        ImageView imageView2 = eVar.f8127a;
        int paddingBottom = imageView2.getPaddingBottom() + imageView2.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        int iA2 = eVar.a(imageView2.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
            fVar.m(iA, iA2);
            return;
        }
        ArrayList arrayList = eVar.f8128b;
        if (!arrayList.contains(fVar)) {
            arrayList.add(fVar);
        }
        if (eVar.f8129c == null) {
            ViewTreeObserver viewTreeObserver = imageView2.getViewTreeObserver();
            k kVar = new k(eVar);
            eVar.f8129c = kVar;
            viewTreeObserver.addOnPreDrawListener(kVar);
        }
    }

    public final void l(Object obj) {
        switch (this.d) {
            case 0:
                this.f8124a.setImageBitmap((Bitmap) obj);
                break;
            default:
                this.f8124a.setImageDrawable((Drawable) obj);
                break;
        }
    }

    public final String toString() {
        return "Target for: " + this.f8124a;
    }
}
