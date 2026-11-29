package ec;

import android.os.UpdateEngineCallback;
import java.util.ArrayList;
import java.util.Iterator;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends UpdateEngineCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f8735a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f8736b;

    public d(f fVar) {
        this.f8736b = fVar;
    }

    public final void a() {
        synchronized (this) {
            this.f8735a = new ArrayList(this.f8736b.c);
        }
        l.c("ABUpdateManager", "onUpdateEngineDeath, listener size:" + this.f8735a.size());
        Iterator it = this.f8735a.iterator();
        while (it.hasNext()) {
            ((e) it.next()).b(-1004);
        }
    }

    public final void onPayloadApplicationComplete(int i9) {
        l.d("ABUpdateManager", "UpdateEngineCallback onPayloadApplicationComplete ,resultCode = " + i9);
        synchronized (this) {
            this.f8735a = new ArrayList(this.f8736b.c);
        }
        int iE = ic.f.f9938f.e(-1, "update_state");
        int iE2 = oc.a.e(this.f8736b.f8738a);
        ArrayList<e> arrayList = this.f8735a;
        if (arrayList == null || (iE <= 1 && iE2 <= 1)) {
            l.d("ABUpdateManager", "ota has no update, maybe clear data, no need feedback to listener");
        } else {
            for (e eVar : arrayList) {
                if (i9 == 0 || i9 == 52) {
                    eVar.e();
                } else {
                    eVar.b(i9);
                }
                eVar.f(i9);
            }
        }
        this.f8736b.l();
    }

    public final void onStatusUpdate(int i9, float f3) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        synchronized (this.f8736b.f8745j) {
            this.f8736b.f8745j.notifyAll();
            this.f8736b.f8746k = true;
        }
        l.d("ABUpdateManager", "UpdateEngineCallback onStatusUpdate-- ,status = " + i9 + " ,progress=" + f3);
        int iE = ic.f.f9938f.e(-1, "update_state");
        f fVar = this.f8736b;
        fVar.d = i9;
        int iE2 = oc.a.e(fVar.f8738a);
        if (i9 == 0) {
            l.c("ABUpdateManager", "IDLE");
            return;
        }
        if (i9 != 11) {
            if (i9 == 2 || i9 == 3) {
                l.c("ABUpdateManager", "DOWNLOADING");
                if (f3 < 0.001f) {
                    return;
                }
                f fVar2 = this.f8736b;
                fVar2.f8740e = f3;
                if (f3 > 1.0f) {
                    fVar2.f8740e = 1.0f;
                }
                synchronized (this) {
                    arrayList = new ArrayList(this.f8736b.c);
                    this.f8735a = arrayList;
                }
                if (iE <= 1 && iE2 <= 1) {
                    l.d("ABUpdateManager", "ota has no update, maybe clear data, no need feedback to listener");
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).c(this.f8736b.f8740e);
                }
                return;
            }
            if (i9 == 4) {
                l.c("ABUpdateManager", "VERIFYING");
                if (f3 < 0.001f) {
                    return;
                }
                f fVar3 = this.f8736b;
                fVar3.f8741f = f3;
                if (f3 > 1.0f) {
                    fVar3.f8741f = 1.0f;
                }
                synchronized (this) {
                    arrayList2 = new ArrayList(this.f8736b.c);
                    this.f8735a = arrayList2;
                }
                if (iE <= 1) {
                    l.d("ABUpdateManager", "ota has no update, maybe clear data, no need feedback to listener");
                    return;
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((e) it2.next()).d(this.f8736b.f8741f);
                }
                return;
            }
            if (i9 == 5) {
                l.c("ABUpdateManager", "FINALIZING");
                if (f3 < 0.001f) {
                    return;
                }
                f fVar4 = this.f8736b;
                fVar4.f8742g = f3;
                if (f3 > 1.0f) {
                    fVar4.f8742g = 1.0f;
                }
                synchronized (this) {
                    arrayList3 = new ArrayList(this.f8736b.c);
                    this.f8735a = arrayList3;
                }
                if (iE <= 1 && iE2 <= 1) {
                    l.d("ABUpdateManager", "ota has no update, maybe clear data, no need feedback to listener");
                    return;
                }
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    ((e) it3.next()).a(this.f8736b.f8742g);
                }
                return;
            }
            if (i9 != 6) {
                l.d("ABUpdateManager", "TBD state...");
                synchronized (this) {
                    arrayList5 = new ArrayList(this.f8736b.c);
                    this.f8735a = arrayList5;
                }
                if (iE > 1 || iE2 > 1) {
                    Iterator it4 = arrayList5.iterator();
                    while (it4.hasNext()) {
                        ((e) it4.next()).b(i9);
                    }
                } else {
                    l.d("ABUpdateManager", "ota has no update, maybe clear data, no need feedback to listener");
                }
                this.f8736b.l();
                return;
            }
            l.c("ABUpdateManager", "UPDATED_NEED_REBOOT");
            synchronized (this) {
                arrayList4 = new ArrayList(this.f8736b.c);
                this.f8735a = arrayList4;
            }
            if (iE > 1 || iE2 > 1) {
                Iterator it5 = arrayList4.iterator();
                while (it5.hasNext()) {
                    ((e) it5.next()).e();
                }
            } else {
                l.d("ABUpdateManager", "ota has no update, maybe clear data, no need feedback to listener");
            }
            this.f8736b.l();
        }
    }
}
