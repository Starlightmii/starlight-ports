package g3;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class a implements x2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5995c;

    public /* synthetic */ a(int i7, Object obj, Object obj2) {
        this.f5993a = i7;
        this.f5994b = obj;
        this.f5995c = obj2;
    }

    @Override // x2.k
    public final z2.z a(Object obj, int i7, int i10, x2.i iVar) {
        boolean z10;
        w wVar;
        s3.e eVar;
        switch (this.f5993a) {
            case 0:
                z2.z zVarA = ((x2.k) this.f5994b).a(obj, i7, i10, iVar);
                if (zVarA == null) {
                    return null;
                }
                return new d((Resources) this.f5995c, zVarA);
            case 1:
                z2.z zVarC = ((i3.c) this.f5994b).c((Uri) obj, iVar);
                if (zVarC == null) {
                    return null;
                }
                return q.a((a3.b) this.f5995c, (Drawable) ((i3.b) zVarC).get(), i7, i10);
            default:
                InputStream inputStream = (InputStream) obj;
                if (inputStream instanceof w) {
                    wVar = (w) inputStream;
                    z10 = false;
                } else {
                    z10 = true;
                    wVar = new w(inputStream, (a3.g) this.f5995c);
                }
                ArrayDeque arrayDeque = s3.e.f8861c;
                synchronized (arrayDeque) {
                    eVar = (s3.e) arrayDeque.poll();
                    break;
                }
                if (eVar == null) {
                    eVar = new s3.e();
                }
                s3.e eVar2 = eVar;
                eVar2.f8862a = wVar;
                s3.l lVar = new s3.l(eVar2);
                q8.b bVar = new q8.b(6, wVar, eVar2);
                try {
                    o oVar = (o) this.f5994b;
                    d dVarA = oVar.a(new t8.a(lVar, oVar.d, oVar.f6035c), i7, i10, iVar, bVar);
                    eVar2.f8863b = null;
                    eVar2.f8862a = null;
                    synchronized (arrayDeque) {
                        arrayDeque.offer(eVar2);
                        break;
                    }
                    return dVarA;
                } finally {
                    eVar2.f8863b = null;
                    eVar2.f8862a = null;
                    ArrayDeque arrayDeque2 = s3.e.f8861c;
                    synchronized (arrayDeque2) {
                        arrayDeque2.offer(eVar2);
                        if (z10) {
                            wVar.j();
                        }
                    }
                }
        }
    }

    @Override // x2.k
    public final boolean b(Object obj, x2.i iVar) {
        switch (this.f5993a) {
            case 0:
                return ((x2.k) this.f5994b).b(obj, iVar);
            case 1:
                return "android.resource".equals(((Uri) obj).getScheme());
            default:
                return true;
        }
    }

    public a(Resources resources, x2.k kVar) {
        this.f5993a = 0;
        this.f5995c = resources;
        this.f5994b = kVar;
    }
}
