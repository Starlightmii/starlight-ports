package bb;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import com.bumptech.glide.d;
import db.f;

/* JADX INFO: loaded from: classes.dex */
public final class c extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2655b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj, Looper looper, int i7) {
        super(looper);
        this.f2654a = i7;
        this.f2655b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x02e8, code lost:
    
        if (z7.e.k().j(2) != false) goto L99;
     */
    /* JADX WARN: Type inference failed for: r1v117, types: [java.lang.Object, w9.c] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(android.os.Message r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bb.c.a(android.os.Message):void");
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Throwable {
        ServiceConnection serviceConnection;
        switch (this.f2654a) {
            case 0:
                super.handleMessage(message);
                String string = message.getData().getString("IdType");
                int i7 = message.what;
                if (i7 == 1) {
                    f fVar = (f) this.f2655b;
                    fVar.getClass();
                    if (fVar.f5516a == null) {
                        Log.e("IDHelper", ((f) this.f2655b).f5517b + " 1009");
                        return;
                    }
                    try {
                        String strD = ((f) this.f2655b).d(string);
                        f fVar2 = (f) this.f2655b;
                        Context context = fVar2.f5522h;
                        switch (fVar2.f5524k) {
                            case 0:
                                db.b.f5511a.h(context, string, strD);
                                break;
                            case 1:
                                db.b.f5511a.h(context, string, strD);
                                break;
                            default:
                                q9.a.f8475a.h(context, string, strD);
                                break;
                        }
                        synchronized (((f) this.f2655b).d) {
                            try {
                                ((f) this.f2655b).d.notify();
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                        return;
                    } catch (RemoteException e10) {
                        d.t("1005", e10);
                        return;
                    } catch (Exception e11) {
                        d.t("1054", e11);
                        return;
                    }
                }
                if (i7 == 2) {
                    f fVar3 = (f) this.f2655b;
                    synchronized (fVar3) {
                        try {
                            try {
                                if (fVar3.f5516a != null) {
                                    Context context2 = fVar3.f5522h;
                                    if (context2 != null && (serviceConnection = fVar3.f5519e) != null) {
                                        context2.unbindService(serviceConnection);
                                    }
                                    fVar3.f5516a = null;
                                }
                            } catch (Exception e12) {
                                d.t("1010", e12);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return;
                }
                if (i7 != 3) {
                    return;
                }
                if (((f) this.f2655b).f5516a == null) {
                    Log.e("IDHelper", ((f) this.f2655b).f5517b + " 1009");
                    return;
                }
                try {
                    ((f) this.f2655b).d(string);
                    synchronized (((f) this.f2655b).d) {
                        try {
                            ((f) this.f2655b).d.notify();
                        } catch (Throwable th3) {
                            throw th3;
                        }
                        break;
                    }
                    return;
                } catch (RemoteException e13) {
                    d.t("1055", e13);
                    return;
                } catch (Exception e14) {
                    d.t("1056", e14);
                    return;
                }
            case 1:
                a(message);
                return;
            default:
                super.handleMessage(message);
                int i10 = message.what;
                f0.c cVar = (f0.c) this.f2655b;
                if (i10 == 1) {
                    ((Runnable) cVar.f5639c).run();
                    return;
                } else {
                    if (i10 == 2 && ((View) cVar.f5638b).isEnabled()) {
                        ((Runnable) cVar.f5639c).run();
                        sendEmptyMessageDelayed(2, 100L);
                        return;
                    }
                    return;
                }
        }
    }
}
