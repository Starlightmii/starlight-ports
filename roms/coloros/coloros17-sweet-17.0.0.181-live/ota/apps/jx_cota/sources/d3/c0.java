package d3;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c0 f5363b = new c0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5364a;

    public /* synthetic */ c0(int i7) {
        this.f5364a = i7;
    }

    @Override // d3.s
    public final boolean a(Object obj) {
        switch (this.f5364a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // d3.s
    public final r b(Object obj, int i7, int i10, x2.i iVar) {
        switch (this.f5364a) {
            case 0:
                return new r(new r3.b(obj), new d(1, obj));
            case 1:
                File file = (File) obj;
                return new r(new r3.b(file), new d(0, file));
            default:
                return null;
        }
    }
}
