package k3;

import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;
import x2.m;
import z2.z;

/* JADX INFO: loaded from: classes.dex */
public final class d implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f6506b;

    public d(m mVar) {
        s3.g.c(mVar, "Argument must not be null");
        this.f6506b = mVar;
    }

    @Override // x2.m
    public final z a(Context context, z zVar, int i7, int i10) {
        c cVar = (c) zVar.get();
        z dVar = new g3.d(com.bumptech.glide.b.a(context).f2896a, ((h) cVar.f6498a.f6497b).f6524l);
        m mVar = this.f6506b;
        z zVarA = mVar.a(context, dVar, i7, i10);
        if (!dVar.equals(zVarA)) {
            dVar.d();
        }
        ((h) cVar.f6498a.f6497b).c(mVar, (Bitmap) zVarA.get());
        return zVar;
    }

    @Override // x2.f
    public final void b(MessageDigest messageDigest) {
        this.f6506b.b(messageDigest);
    }

    @Override // x2.f
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f6506b.equals(((d) obj).f6506b);
        }
        return false;
    }

    @Override // x2.f
    public final int hashCode() {
        return this.f6506b.hashCode();
    }
}
