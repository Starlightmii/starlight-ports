package d3;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class c implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5362b;

    public /* synthetic */ c(int i7, Object obj) {
        this.f5361a = i7;
        this.f5362b = obj;
    }

    @Override // d3.s
    public final boolean a(Object obj) {
        switch (this.f5361a) {
            case 0:
                return true;
            case 1:
                return obj.toString().startsWith("data:image");
            default:
                return true;
        }
    }

    @Override // d3.s
    public final r b(Object obj, int i7, int i10, x2.i iVar) {
        switch (this.f5361a) {
            case 0:
                byte[] bArr = (byte[]) obj;
                return new r(new r3.b(bArr), new n(1, bArr, (b0) this.f5362b));
            case 1:
                return new r(new r3.b(obj), new e(0, obj.toString(), (b0) this.f5362b));
            default:
                File file = (File) obj;
                return new r(new r3.b(file), new e(1, file, (b0) this.f5362b));
        }
    }
}
