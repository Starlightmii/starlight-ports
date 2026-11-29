package ae;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import com.oplus.drs.statistics.DataTypeConstants;
import s_a.s_b;
import s_a.s_c;
import s_a.s_e;
import s_a.s_f;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f244b;

    public /* synthetic */ d(Object obj, int i9) {
        this.f243a = i9;
        this.f244b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        IInterface aVar = null;
        switch (this.f243a) {
            case 0:
                g gVar = (g) this.f244b;
                gVar.f254i = 0;
                if (gVar.c) {
                    a8.e.d("SauUpdateAgent", "has bound, only return");
                    return;
                }
                gVar.c = true;
                Message messageObtainMessage = gVar.f250e.obtainMessage(DataTypeConstants.SPECIAL_APP_START);
                messageObtainMessage.obj = iBinder;
                messageObtainMessage.sendToTarget();
                return;
            case 1:
                gh.e eVar = (gh.e) this.f244b;
                if (iBinder == null) {
                    String str = s_b.f13048s_a;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(s_b.f13048s_a);
                    aVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof s_c)) ? new dh.a(iBinder) : (s_c) iInterfaceQueryLocalInterface;
                }
                eVar.f9344a = aVar;
                try {
                    iBinder.linkToDeath(((gh.e) this.f244b).f9351j, 0);
                    break;
                } catch (RemoteException e3) {
                    s4.a.N("1028", e3);
                } catch (Exception e10) {
                    s4.a.N("1067", e10);
                }
                synchronized (((gh.e) this.f244b).d) {
                    ((gh.e) this.f244b).d.notify();
                    break;
                }
                return;
            case 2:
                gh.e eVar2 = (gh.e) this.f244b;
                int i9 = s_e.f13049s_a;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface2 = iBinder.queryLocalInterface("com.oplus.stdid.IStdID");
                    aVar = (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof s_f)) ? new dh.b(iBinder) : (s_f) iInterfaceQueryLocalInterface2;
                }
                eVar2.f9344a = aVar;
                try {
                    iBinder.linkToDeath(((gh.e) this.f244b).f9351j, 0);
                    break;
                } catch (RemoteException e11) {
                    s4.a.N("1028", e11);
                } catch (Exception e12) {
                    s4.a.N("1071", e12);
                }
                synchronized (((gh.e) this.f244b).d) {
                    ((gh.e) this.f244b).d.notify();
                    break;
                }
                return;
            default:
                gh.e eVar3 = (gh.e) this.f244b;
                int i10 = s_e.f13049s_a;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface3 = iBinder.queryLocalInterface("com.oplus.stdid.IStdID");
                    aVar = (iInterfaceQueryLocalInterface3 == null || !(iInterfaceQueryLocalInterface3 instanceof s_f)) ? new dh.b(iBinder) : (s_f) iInterfaceQueryLocalInterface3;
                }
                eVar3.f9344a = aVar;
                try {
                    iBinder.linkToDeath(((gh.e) this.f244b).f9351j, 0);
                    break;
                } catch (RemoteException e13) {
                    s4.a.N("1076", e13);
                } catch (Exception e14) {
                    s4.a.N("1077", e14);
                }
                synchronized (((gh.e) this.f244b).d) {
                    ((gh.e) this.f244b).d.notify();
                    break;
                }
                return;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f243a) {
            case 0:
                a8.e.d("SauUpdateAgent", "on services disconnected will unbind service");
                g gVar = (g) this.f244b;
                gVar.f249b = null;
                gVar.c = false;
                gVar.f250e.removeMessages(1002);
                break;
            case 1:
                ((gh.e) this.f244b).f9344a = null;
                break;
            case 2:
                ((gh.e) this.f244b).f9344a = null;
                break;
            default:
                ((gh.e) this.f244b).f9344a = null;
                break;
        }
    }
}
