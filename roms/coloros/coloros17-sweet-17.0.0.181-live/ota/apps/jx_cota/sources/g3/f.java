package g3;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class f implements x2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f6009b;

    public /* synthetic */ f(o oVar, int i7) {
        this.f6008a = i7;
        this.f6009b = oVar;
    }

    @Override // x2.k
    public final z2.z a(Object obj, int i7, int i10, x2.i iVar) {
        switch (this.f6008a) {
            case 0:
                o oVar = this.f6009b;
                return oVar.a(new t8.a((ByteBuffer) obj, oVar.d, oVar.f6035c, 9), i7, i10, iVar, o.j);
            default:
                o oVar2 = this.f6009b;
                return oVar2.a(new t8.a((ParcelFileDescriptor) obj, oVar2.d, oVar2.f6035c), i7, i10, iVar, o.j);
        }
    }

    @Override // x2.k
    public final boolean b(Object obj, x2.i iVar) {
        switch (this.f6008a) {
            case 0:
                return true;
            default:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                String str = Build.MANUFACTURER;
                return (!("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912) && !"robolectric".equals(Build.FINGERPRINT);
        }
    }
}
