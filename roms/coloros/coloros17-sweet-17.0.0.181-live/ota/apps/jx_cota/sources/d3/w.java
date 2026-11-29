package d3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class w implements com.bumptech.glide.load.data.e, com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t8.a f5403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5404c;
    public com.bumptech.glide.f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.bumptech.glide.load.data.d f5405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f5406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5407g;

    public w(ArrayList arrayList, t8.a aVar) {
        this.f5403b = aVar;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f5402a = arrayList;
        this.f5404c = 0;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        return ((com.bumptech.glide.load.data.e) this.f5402a.get(0)).a();
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        List list = this.f5406f;
        if (list != null) {
            this.f5403b.E(list);
        }
        this.f5406f = null;
        ArrayList arrayList = this.f5402a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            ((com.bumptech.glide.load.data.e) obj).b();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c(Exception exc) {
        List list = this.f5406f;
        s3.g.c(list, "Argument must not be null");
        list.add(exc);
        g();
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        this.f5407g = true;
        ArrayList arrayList = this.f5402a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            ((com.bumptech.glide.load.data.e) obj).cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void d(Object obj) {
        if (obj != null) {
            this.f5405e.d(obj);
        } else {
            g();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final int e() {
        return ((com.bumptech.glide.load.data.e) this.f5402a.get(0)).e();
    }

    @Override // com.bumptech.glide.load.data.e
    public final void f(com.bumptech.glide.f fVar, com.bumptech.glide.load.data.d dVar) {
        this.d = fVar;
        this.f5405e = dVar;
        this.f5406f = (List) this.f5403b.c();
        ((com.bumptech.glide.load.data.e) this.f5402a.get(this.f5404c)).f(fVar, this);
        if (this.f5407g) {
            cancel();
        }
    }

    public final void g() {
        if (this.f5407g) {
            return;
        }
        if (this.f5404c < this.f5402a.size() - 1) {
            this.f5404c++;
            f(this.d, this.f5405e);
        } else {
            s3.g.b(this.f5406f);
            this.f5405e.c(new z2.v("Fetch failed", new ArrayList(this.f5406f)));
        }
    }
}
