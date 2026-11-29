package i3;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.l;
import k3.e;
import k3.h;
import s3.g;
import w2.d;
import z2.w;
import z2.z;

/* JADX INFO: loaded from: classes.dex */
public final class b implements z, w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f6363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6364b;

    public b(Drawable drawable, int i7) {
        this.f6364b = i7;
        g.c(drawable, "Argument must not be null");
        this.f6363a = drawable;
    }

    private final void b() {
    }

    @Override // z2.w
    public void a() {
        switch (this.f6364b) {
            case 1:
                ((h) ((k3.c) this.f6363a).f6498a.f6497b).f6524l.prepareToDraw();
                break;
            default:
                Drawable drawable = this.f6363a;
                if (drawable instanceof BitmapDrawable) {
                    ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
                } else if (drawable instanceof k3.c) {
                    ((h) ((k3.c) drawable).f6498a.f6497b).f6524l.prepareToDraw();
                }
                break;
        }
    }

    @Override // z2.z
    public final Class c() {
        switch (this.f6364b) {
            case 0:
                return this.f6363a.getClass();
            default:
                return k3.c.class;
        }
    }

    @Override // z2.z
    public final void d() {
        a3.g gVar;
        a3.g gVar2;
        a3.g gVar3;
        switch (this.f6364b) {
            case 0:
                break;
            default:
                k3.c cVar = (k3.c) this.f6363a;
                cVar.stop();
                cVar.d = true;
                h hVar = (h) cVar.f6498a.f6497b;
                hVar.f6517c.clear();
                Bitmap bitmap = hVar.f6524l;
                if (bitmap != null) {
                    hVar.f6518e.i(bitmap);
                    hVar.f6524l = null;
                }
                hVar.f6519f = false;
                e eVar = hVar.f6522i;
                l lVar = hVar.d;
                if (eVar != null) {
                    lVar.l(eVar);
                    hVar.f6522i = null;
                }
                e eVar2 = hVar.f6523k;
                if (eVar2 != null) {
                    lVar.l(eVar2);
                    hVar.f6523k = null;
                }
                e eVar3 = hVar.f6525m;
                if (eVar3 != null) {
                    lVar.l(eVar3);
                    hVar.f6525m = null;
                }
                d dVar = hVar.f6515a;
                dVar.f9980l = null;
                byte[] bArr = dVar.f9978i;
                q8.b bVar = dVar.f9973c;
                if (bArr != null && (gVar3 = (a3.g) bVar.f8474c) != null) {
                    gVar3.g(bArr);
                }
                int[] iArr = dVar.j;
                if (iArr != null && (gVar2 = (a3.g) bVar.f8474c) != null) {
                    gVar2.g(iArr);
                }
                Bitmap bitmap2 = dVar.f9981m;
                if (bitmap2 != null) {
                    ((a3.b) bVar.f8473b).i(bitmap2);
                }
                dVar.f9981m = null;
                dVar.d = null;
                dVar.f9987s = null;
                byte[] bArr2 = dVar.f9974e;
                if (bArr2 != null && (gVar = (a3.g) bVar.f8474c) != null) {
                    gVar.g(bArr2);
                }
                hVar.j = true;
                break;
        }
    }

    @Override // z2.z
    public final Object get() {
        Drawable drawable = this.f6363a;
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable : constantState.newDrawable();
    }

    @Override // z2.z
    public final int getSize() {
        switch (this.f6364b) {
            case 0:
                Drawable drawable = this.f6363a;
                return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
            default:
                h hVar = (h) ((k3.c) this.f6363a).f6498a.f6497b;
                d dVar = hVar.f6515a;
                return (dVar.j.length * 4) + dVar.d.limit() + dVar.f9978i.length + hVar.f6526n;
        }
    }
}
