package d3;

import android.content.res.Resources;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class f implements com.bumptech.glide.load.data.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources.Theme f5372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f5373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5374c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5375e;

    public f(Resources.Theme theme, Resources resources, g gVar, int i7) {
        this.f5372a = theme;
        this.f5373b = resources;
        this.f5374c = gVar;
        this.d = i7;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [d3.g, java.lang.Object] */
    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        return this.f5374c.a();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [d3.g, java.lang.Object] */
    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        Object obj = this.f5375e;
        if (obj != null) {
            try {
                this.f5374c.i(obj);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
    }

    @Override // com.bumptech.glide.load.data.e
    public final int e() {
        return 1;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [d3.g, java.lang.Object] */
    @Override // com.bumptech.glide.load.data.e
    public final void f(com.bumptech.glide.f fVar, com.bumptech.glide.load.data.d dVar) {
        try {
            Object objD = this.f5374c.d(this.f5373b, this.d, this.f5372a);
            this.f5375e = objD;
            dVar.d(objD);
        } catch (Resources.NotFoundException e10) {
            dVar.c(e10);
        }
    }
}
