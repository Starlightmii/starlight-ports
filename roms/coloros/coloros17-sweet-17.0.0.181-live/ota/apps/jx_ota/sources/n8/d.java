package n8;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f11857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11858b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f11859e;

    public d(Context context, String str, String str2, boolean z10, int i9) {
        this.f11857a = context;
        this.f11858b = i9;
        this.c = z10;
        this.d = str;
        this.f11859e = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = this.f11857a.getContentResolver().acquireUnstableContentProviderClient(Uri.parse("content://com.oplus.upgradeguide/"));
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                try {
                    Bundle bundle = new Bundle();
                    bundle.putInt("updateStates", this.f11858b);
                    bundle.putBoolean("inRecruit", this.c);
                    bundle.putString("recruitId", this.d);
                    bundle.putString("newColorOSVer", this.f11859e);
                    l.c("CommonUtil", "OtaCard bundle" + bundle);
                    contentProviderClientAcquireUnstableContentProviderClient.call("callOtaCardUpdate", "", bundle);
                } catch (Throwable th) {
                    try {
                        contentProviderClientAcquireUnstableContentProviderClient.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
        } catch (Exception e3) {
            l.d("CommonUtil", e3.getMessage());
        }
    }
}
