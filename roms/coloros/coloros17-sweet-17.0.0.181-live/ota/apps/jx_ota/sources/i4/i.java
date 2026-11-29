package i4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.view.View;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zax;
import com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class i implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f9756b = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f9757a;

    public /* synthetic */ i(Object obj) {
        this.f9757a = obj;
    }

    public static View d(Context context, int i9, int i10) throws RemoteCreator$RemoteCreatorException {
        i iVar = f9756b;
        try {
            zax zaxVar = new zax(1, i9, i10, null);
            return (View) com.google.android.gms.dynamic.a.a(((g) iVar.c(context)).e(new com.google.android.gms.dynamic.a(context), zaxVar));
        } catch (Exception e3) {
            throw new RemoteCreator$RemoteCreatorException(androidx.view.e.g(i9, "Could not get button with size ", i10, " and color "), e3);
        }
    }

    @Override // i4.a
    public void a(ConnectionResult connectionResult) {
        boolean zK = connectionResult.k();
        z4.a aVar = (z4.a) this.f9757a;
        if (zK) {
            aVar.c(null, aVar.f5126w);
            return;
        }
        i iVar = aVar.f5118o;
        if (iVar != null) {
            ((com.google.android.gms.common.api.h) iVar.f9757a).c(connectionResult);
        }
    }

    public g b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ISignInButtonCreator");
        return iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new g(iBinder, "com.google.android.gms.common.internal.ISignInButtonCreator", 2);
    }

    public Object c(Context context) throws RemoteCreator$RemoteCreatorException {
        Context contextCreatePackageContext;
        if (((g) this.f9757a) == null) {
            l.d(context);
            AtomicBoolean atomicBoolean = f4.c.f8800a;
            try {
                contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
            } catch (PackageManager.NameNotFoundException unused) {
                contextCreatePackageContext = null;
            }
            if (contextCreatePackageContext == null) {
                throw new RemoteCreator$RemoteCreatorException("Could not get remote context.");
            }
            try {
                this.f9757a = b((IBinder) contextCreatePackageContext.getClassLoader().loadClass("com.google.android.gms.common.ui.SignInButtonCreatorImpl").newInstance());
            } catch (ClassNotFoundException e3) {
                throw new RemoteCreator$RemoteCreatorException("Could not load creator class.", e3);
            } catch (IllegalAccessException e10) {
                throw new RemoteCreator$RemoteCreatorException("Could not access creator.", e10);
            } catch (InstantiationException e11) {
                throw new RemoteCreator$RemoteCreatorException("Could not instantiate creator.", e11);
            }
        }
        return (g) this.f9757a;
    }
}
