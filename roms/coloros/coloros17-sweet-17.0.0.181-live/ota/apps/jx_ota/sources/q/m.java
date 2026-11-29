package q;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.support.v4.app.INotificationSideChannel;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Handler.Callback, ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f12601b;
    public final HashMap c = new HashMap();
    public HashSet d = new HashSet();

    public m(Context context) {
        this.f12600a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f12601b = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(l lVar) {
        boolean z10;
        ArrayDeque arrayDeque;
        boolean zIsLoggable = Log.isLoggable("NotifManCompat", 3);
        ComponentName componentName = lVar.f12597a;
        if (zIsLoggable) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + lVar.d.size() + " queued tasks");
        }
        if (lVar.d.isEmpty()) {
            return;
        }
        if (lVar.f12598b) {
            z10 = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f12600a;
            boolean zBindService = context.bindService(component, this, 33);
            lVar.f12598b = zBindService;
            if (zBindService) {
                lVar.f12599e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z10 = lVar.f12598b;
        }
        if (!z10 || lVar.c == null) {
            b(lVar);
            return;
        }
        while (true) {
            arrayDeque = lVar.d;
            j jVar = (j) arrayDeque.peek();
            if (jVar == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + jVar);
                }
                lVar.c.notify(jVar.f12593a, jVar.f12594b, jVar.c, jVar.d);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e3) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e3);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(lVar);
    }

    public final void b(l lVar) {
        Handler handler = this.f12601b;
        ComponentName componentName = lVar.f12597a;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i9 = lVar.f12599e;
        int i10 = i9 + 1;
        lVar.f12599e = i10;
        if (i10 <= 6) {
            int i11 = (1 << i9) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i11 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i11);
            return;
        }
        StringBuilder sb2 = new StringBuilder("Giving up on delivering ");
        ArrayDeque arrayDeque = lVar.d;
        sb2.append(arrayDeque.size());
        sb2.append(" tasks to ");
        sb2.append(componentName);
        sb2.append(" after ");
        sb2.append(lVar.f12599e);
        sb2.append(" retries");
        Log.w("NotifManCompat", sb2.toString());
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i9 = message.what;
        if (i9 != 0) {
            if (i9 == 1) {
                k kVar = (k) message.obj;
                ComponentName componentName = kVar.f12595a;
                IBinder iBinder = kVar.f12596b;
                l lVar = (l) this.c.get(componentName);
                if (lVar != null) {
                    lVar.c = INotificationSideChannel.Stub.asInterface(iBinder);
                    lVar.f12599e = 0;
                    a(lVar);
                }
                return true;
            }
            if (i9 != 2) {
                if (i9 != 3) {
                    return false;
                }
                l lVar2 = (l) this.c.get((ComponentName) message.obj);
                if (lVar2 != null) {
                    a(lVar2);
                }
                return true;
            }
            l lVar3 = (l) this.c.get((ComponentName) message.obj);
            if (lVar3 != null) {
                if (lVar3.f12598b) {
                    this.f12600a.unbindService(this);
                    lVar3.f12598b = false;
                }
                lVar3.c = null;
            }
            return true;
        }
        j jVar = (j) message.obj;
        String string = Settings.Secure.getString(this.f12600a.getContentResolver(), "enabled_notification_listeners");
        synchronized (n.f12602b) {
            if (string != null) {
                try {
                    if (!string.equals(n.c)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet2 = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet2.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        n.d = hashSet2;
                        n.c = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            hashSet = n.d;
        }
        if (!hashSet.equals(this.d)) {
            this.d = hashSet;
            List<ResolveInfo> listQueryIntentServices = this.f12600a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet3 = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName2 = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName2 + ", not adding listener record.");
                    } else {
                        hashSet3.add(componentName2);
                    }
                }
            }
            for (ComponentName componentName3 : hashSet3) {
                if (!this.c.containsKey(componentName3)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Adding listener record for " + componentName3);
                    }
                    this.c.put(componentName3, new l(componentName3));
                }
            }
            Iterator it = this.c.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet3.contains(entry.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                    }
                    l lVar4 = (l) entry.getValue();
                    if (lVar4.f12598b) {
                        this.f12600a.unbindService(this);
                        lVar4.f12598b = false;
                    }
                    lVar4.c = null;
                    it.remove();
                }
            }
        }
        for (l lVar5 : this.c.values()) {
            lVar5.d.add(jVar);
            a(lVar5);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.f12601b.obtainMessage(1, new k(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.f12601b.obtainMessage(2, componentName).sendToTarget();
    }
}
