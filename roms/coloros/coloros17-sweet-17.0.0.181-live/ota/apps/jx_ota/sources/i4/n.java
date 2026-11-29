package i4;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class n extends com.google.android.gms.internal.common.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.internal.b f9765b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(com.google.android.gms.common.internal.b bVar, Looper looper) {
        super(looper, 0);
        Objects.requireNonNull(bVar);
        this.f9765b = bVar;
    }

    @Override // com.google.android.gms.internal.common.f, android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        j jVar;
        com.google.android.gms.common.internal.b bVar = this.f9765b;
        if (bVar.f5125v.get() != message.arg1) {
            int i9 = message.what;
            if ((i9 == 2 || i9 == 1 || i9 == 7) && (jVar = (j) message.obj) != null) {
                synchronized (jVar) {
                    jVar.f9758a = null;
                }
                com.google.android.gms.common.internal.b bVar2 = jVar.c;
                synchronized (bVar2.f5114k) {
                    bVar2.f5114k.remove(jVar);
                }
                return;
            }
            return;
        }
        int i10 = message.what;
        if ((i10 == 1 || i10 == 7 || i10 == 4 || i10 == 5) && !bVar.f()) {
            j jVar2 = (j) message.obj;
            if (jVar2 != null) {
                synchronized (jVar2) {
                    jVar2.f9758a = null;
                }
                com.google.android.gms.common.internal.b bVar3 = jVar2.c;
                synchronized (bVar3.f5114k) {
                    bVar3.f5114k.remove(jVar2);
                }
                return;
            }
            return;
        }
        int i11 = message.what;
        if (i11 == 4) {
            bVar.f5122s = new ConnectionResult(message.arg2, null, null);
            if (!bVar.f5123t && !TextUtils.isEmpty(bVar.r()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(bVar.r());
                    if (!bVar.f5123t) {
                        bVar.w(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            ConnectionResult connectionResult = bVar.f5122s;
            if (connectionResult == null) {
                connectionResult = new ConnectionResult(8, null, null);
            }
            bVar.f5112i.a(connectionResult);
            System.currentTimeMillis();
            return;
        }
        if (i11 == 5) {
            ConnectionResult connectionResult2 = bVar.f5122s;
            if (connectionResult2 == null) {
                connectionResult2 = new ConnectionResult(8, null, null);
            }
            bVar.f5112i.a(connectionResult2);
            System.currentTimeMillis();
            return;
        }
        if (i11 == 3) {
            Object obj = message.obj;
            bVar.f5112i.a(new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null));
            System.currentTimeMillis();
            return;
        }
        if (i11 == 6) {
            bVar.w(5, null);
            i iVar = bVar.f5117n;
            if (iVar != null) {
                ((com.google.android.gms.common.api.g) iVar.f9757a).a(message.arg2);
            }
            System.currentTimeMillis();
            bVar.v(5, 1, null);
            return;
        }
        if (i11 == 2 && !bVar.a()) {
            j jVar3 = (j) message.obj;
            if (jVar3 != null) {
                synchronized (jVar3) {
                    jVar3.f9758a = null;
                }
                com.google.android.gms.common.internal.b bVar4 = jVar3.c;
                synchronized (bVar4.f5114k) {
                    bVar4.f5114k.remove(jVar3);
                }
                return;
            }
            return;
        }
        int i12 = message.what;
        if (i12 != 2 && i12 != 1 && i12 != 7) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 34);
            sb2.append("Don't know how to handle message: ");
            sb2.append(i12);
            Log.wtf("GmsClient", sb2.toString(), new Exception());
            return;
        }
        j jVar4 = (j) message.obj;
        synchronized (jVar4) {
            try {
                bool = jVar4.f9758a;
                if (jVar4.f9759b) {
                    String string = jVar4.toString();
                    StringBuilder sb3 = new StringBuilder(string.length() + 47);
                    sb3.append("Callback proxy ");
                    sb3.append(string);
                    sb3.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb3.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            com.google.android.gms.common.internal.b bVar5 = jVar4.f9761f;
            int i13 = jVar4.d;
            if (i13 != 0) {
                bVar5.w(1, null);
                Bundle bundle = jVar4.f9760e;
                jVar4.b(new ConnectionResult(i13, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!jVar4.a()) {
                bVar5.w(1, null);
                jVar4.b(new ConnectionResult(8, null, null));
            }
        }
        synchronized (jVar4) {
            jVar4.f9759b = true;
        }
        synchronized (jVar4) {
            jVar4.f9758a = null;
        }
        com.google.android.gms.common.internal.b bVar6 = jVar4.c;
        synchronized (bVar6.f5114k) {
            bVar6.f5114k.remove(jVar4);
        }
    }
}
