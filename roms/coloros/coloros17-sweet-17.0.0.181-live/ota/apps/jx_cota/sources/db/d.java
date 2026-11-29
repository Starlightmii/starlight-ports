package db;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f5514b;

    public /* synthetic */ d(f fVar, int i7) {
        this.f5513a = i7;
        this.f5514b = fVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ab.c cVar = null;
        ab.f fVar = null;
        ab.f fVar2 = null;
        switch (this.f5513a) {
            case 0:
                f fVar3 = this.f5514b;
                if (iBinder == null) {
                    String str = ab.b.f200a;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ab.b.f200a);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ab.c)) {
                        ab.a aVar = new ab.a();
                        aVar.f199a = iBinder;
                        cVar = aVar;
                    } else {
                        cVar = (ab.c) iInterfaceQueryLocalInterface;
                    }
                }
                fVar3.f5516a = cVar;
                try {
                    iBinder.linkToDeath(this.f5514b.j, 0);
                    break;
                } catch (RemoteException e10) {
                    com.bumptech.glide.d.t("1028", e10);
                } catch (Exception e11) {
                    com.bumptech.glide.d.t("1067", e11);
                }
                synchronized (this.f5514b.d) {
                    this.f5514b.d.notify();
                    break;
                }
                return;
            case 1:
                f fVar4 = this.f5514b;
                int i7 = ab.e.f202a;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface2 = iBinder.queryLocalInterface("com.oplus.stdid.IStdID");
                    if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof ab.f)) {
                        ab.d dVar = new ab.d();
                        dVar.f201a = iBinder;
                        fVar2 = dVar;
                    } else {
                        fVar2 = (ab.f) iInterfaceQueryLocalInterface2;
                    }
                }
                fVar4.f5516a = fVar2;
                try {
                    iBinder.linkToDeath(this.f5514b.j, 0);
                    break;
                } catch (RemoteException e12) {
                    com.bumptech.glide.d.t("1028", e12);
                } catch (Exception e13) {
                    com.bumptech.glide.d.t("1071", e13);
                }
                synchronized (this.f5514b.d) {
                    this.f5514b.d.notify();
                    break;
                }
                return;
            default:
                f fVar5 = this.f5514b;
                int i10 = ab.e.f202a;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface3 = iBinder.queryLocalInterface("com.oplus.stdid.IStdID");
                    if (iInterfaceQueryLocalInterface3 == null || !(iInterfaceQueryLocalInterface3 instanceof ab.f)) {
                        ab.d dVar2 = new ab.d();
                        dVar2.f201a = iBinder;
                        fVar = dVar2;
                    } else {
                        fVar = (ab.f) iInterfaceQueryLocalInterface3;
                    }
                }
                fVar5.f5516a = fVar;
                try {
                    iBinder.linkToDeath(this.f5514b.j, 0);
                    break;
                } catch (RemoteException e14) {
                    com.bumptech.glide.d.t("1076", e14);
                } catch (Exception e15) {
                    com.bumptech.glide.d.t("1077", e15);
                }
                synchronized (this.f5514b.d) {
                    this.f5514b.d.notify();
                    break;
                }
                return;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f5513a) {
            case 0:
                this.f5514b.f5516a = null;
                break;
            case 1:
                this.f5514b.f5516a = null;
                break;
            default:
                this.f5514b.f5516a = null;
                break;
        }
    }
}
