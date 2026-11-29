package com.oplus.ota.service;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.HashMap;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements ServiceConnection {
    public static final HashMap d = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ServiceConnection f8107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IBinder f8108b;
    public boolean c;

    public static a a(ServiceConnection serviceConnection) {
        a aVar;
        HashMap map = d;
        synchronized (map) {
            try {
                aVar = map.containsKey(serviceConnection) ? (a) map.remove(serviceConnection) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            synchronized (aVar) {
                aVar.f8107a = null;
            }
        }
        return aVar;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        ServiceConnection serviceConnection;
        l.c("BindServiceHelper", "onBindingDied");
        synchronized (this) {
            try {
                if (!this.c) {
                    this.c = true;
                    notifyAll();
                }
                serviceConnection = this.f8107a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (serviceConnection != null) {
            serviceConnection.onBindingDied(componentName);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        ServiceConnection serviceConnection;
        l.c("BindServiceHelper", "onNullBinding");
        synchronized (this) {
            try {
                if (!this.c) {
                    this.c = true;
                    notifyAll();
                }
                serviceConnection = this.f8107a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (serviceConnection != null) {
            serviceConnection.onNullBinding(componentName);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ServiceConnection serviceConnection;
        l.c("BindServiceHelper", "onServiceConnected");
        synchronized (this) {
            try {
                if (!this.c) {
                    this.c = true;
                    this.f8108b = iBinder;
                    notifyAll();
                }
                serviceConnection = this.f8107a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (serviceConnection != null) {
            serviceConnection.onServiceConnected(componentName, iBinder);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ServiceConnection serviceConnection;
        l.c("BindServiceHelper", "onServiceDisconnected--" + this);
        synchronized (this) {
            try {
                if (!this.c) {
                    this.c = true;
                    notifyAll();
                }
                serviceConnection = this.f8107a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (serviceConnection != null) {
            serviceConnection.onServiceDisconnected(componentName);
        }
    }
}
