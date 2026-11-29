package d3;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class o implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5393b;

    public o(Context context, int i7) {
        this.f5392a = i7;
        switch (i7) {
            case 1:
                this.f5393b = context.getApplicationContext();
                break;
            case 2:
                this.f5393b = context.getApplicationContext();
                break;
            default:
                this.f5393b = context;
                break;
        }
    }

    @Override // d3.s
    public final boolean a(Object obj) {
        switch (this.f5392a) {
            case 0:
                return ra.i.f((Uri) obj);
            case 1:
                Uri uri = (Uri) obj;
                return ra.i.f(uri) && !uri.getPathSegments().contains("video");
            default:
                Uri uri2 = (Uri) obj;
                return ra.i.f(uri2) && uri2.getPathSegments().contains("video");
        }
    }

    @Override // d3.s
    public final r b(Object obj, int i7, int i10, x2.i iVar) {
        Long l2;
        switch (this.f5392a) {
            case 0:
                Uri uri = (Uri) obj;
                return new r(new r3.b(uri), new n(0, this.f5393b, uri));
            case 1:
                Uri uri2 = (Uri) obj;
                if (i7 == Integer.MIN_VALUE || i10 == Integer.MIN_VALUE || i7 > 512 || i10 > 384) {
                    return null;
                }
                r3.b bVar = new r3.b(uri2);
                Context context = this.f5393b;
                return new r(bVar, e.c(context, uri2, new y2.a(context.getContentResolver(), 0)));
            default:
                Uri uri3 = (Uri) obj;
                if (i7 == Integer.MIN_VALUE || i10 == Integer.MIN_VALUE || i7 > 512 || i10 > 384 || (l2 = (Long) iVar.c(g3.f0.d)) == null || l2.longValue() != -1) {
                    return null;
                }
                r3.b bVar2 = new r3.b(uri3);
                Context context2 = this.f5393b;
                return new r(bVar2, e.c(context2, uri3, new y2.a(context2.getContentResolver(), 1)));
        }
    }
}
