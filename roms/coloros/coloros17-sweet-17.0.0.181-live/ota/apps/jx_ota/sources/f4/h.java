package f4;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.zzw;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.platform.usercenter.network.header.HeaderConstant;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends zzw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8810a;

    public h(byte[] bArr) {
        if (bArr.length != 25) {
            throw new IllegalArgumentException();
        }
        this.f8810a = Arrays.hashCode(bArr);
    }

    public static byte[] b(String str) {
        try {
            return str.getBytes(HeaderConstant.DEFAULT_CONTENT_CHARSET);
        } catch (UnsupportedEncodingException e3) {
            throw new AssertionError(e3);
        }
    }

    public abstract byte[] a();

    public final boolean equals(Object obj) {
        IObjectWrapper iObjectWrapperZzd;
        if (!(obj instanceof zzx)) {
            return false;
        }
        try {
            zzx zzxVar = (zzx) obj;
            if (zzxVar.zze() == this.f8810a && (iObjectWrapperZzd = zzxVar.zzd()) != null) {
                return Arrays.equals(a(), (byte[]) com.google.android.gms.dynamic.a.a(iObjectWrapperZzd));
            }
            return false;
        } catch (RemoteException e3) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            return false;
        }
    }

    public final int hashCode() {
        return this.f8810a;
    }

    @Override // com.google.android.gms.common.internal.zzx
    public final IObjectWrapper zzd() {
        return new com.google.android.gms.dynamic.a(a());
    }

    @Override // com.google.android.gms.common.internal.zzx
    public final int zze() {
        return this.f8810a;
    }
}
