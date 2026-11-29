package g3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class r implements x2.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x2.m f6038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6039c;

    public r(x2.m mVar, boolean z10) {
        this.f6038b = mVar;
        this.f6039c = z10;
    }

    @Override // x2.m
    public final z2.z a(Context context, z2.z zVar, int i7, int i10) {
        a3.b bVar = com.bumptech.glide.b.a(context).f2896a;
        Drawable drawable = (Drawable) zVar.get();
        d dVarA = q.a(bVar, drawable, i7, i10);
        if (dVarA != null) {
            z2.z zVarA = this.f6038b.a(context, dVarA, i7, i10);
            if (!zVarA.equals(dVarA)) {
                return new d(context.getResources(), zVarA);
            }
            zVarA.d();
            return zVar;
        }
        if (!this.f6039c) {
            return zVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // x2.f
    public final void b(MessageDigest messageDigest) {
        this.f6038b.b(messageDigest);
    }

    @Override // x2.f
    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f6038b.equals(((r) obj).f6038b);
        }
        return false;
    }

    @Override // x2.f
    public final int hashCode() {
        return this.f6038b.hashCode();
    }
}
