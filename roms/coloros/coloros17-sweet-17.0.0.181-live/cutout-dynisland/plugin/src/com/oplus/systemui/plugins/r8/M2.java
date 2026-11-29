package com.oplus.systemui.plugins.r8;

import android.content.ContentProviderClient;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class M2 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ M2(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    public HashSet a() {
        HashSet hashSet = new HashSet();
        int i = 23;
        Cursor cursorQuery = ((Uc) this.c).d.query(new C0667x1(i, "SELECT * FROM room_table_modification_log WHERE invalidated = 1;", (Object) null));
        while (cursorQuery.moveToNext()) {
            try {
                hashSet.add(Integer.valueOf(cursorQuery.getInt(0)));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        if (!hashSet.isEmpty()) {
            ((Uc) this.c).g.k();
        }
        return hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashSet hashSetA;
        C0275j0 c0275j0;
        switch (this.b) {
            case 0:
                Ke ke = (Ke) this.c;
                if (ke.p) {
                    boolean z = ke.n;
                    L2 l2 = ke.b;
                    if (z) {
                        ke.n = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        l2.e = jCurrentAnimationTimeMillis;
                        l2.g = -1L;
                        l2.f = jCurrentAnimationTimeMillis;
                        l2.h = 0.5f;
                    }
                    if ((l2.g > 0 && AnimationUtils.currentAnimationTimeMillis() > l2.g + ((long) l2.i)) || !ke.e()) {
                        ke.p = false;
                        return;
                    }
                    boolean z2 = ke.o;
                    ListView listView = ke.d;
                    if (z2) {
                        ke.o = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        listView.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (l2.f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = l2.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - l2.f;
                    l2.f = jCurrentAnimationTimeMillis2;
                    ke.r.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * l2.d));
                    WeakHashMap weakHashMap = Yp.a;
                    listView.postOnAnimation(this);
                    return;
                }
                return;
            case 1:
                Object obj = ((Vg) this.c).c;
                return;
            case 2:
                RunnableC0192g0 runnableC0192g0 = (RunnableC0192g0) this.c;
                ContentProviderClient contentProviderClient = (ContentProviderClient) runnableC0192g0.c;
                R7 r7 = (R7) runnableC0192g0.d;
                r7.getClass();
                try {
                    contentProviderClient.close();
                    break;
                } catch (Throwable th) {
                    AbstractC0594uc.h("DRS_SDK_COMM_CPClientPool", "close client failed: " + th.getMessage());
                }
                ((Set) r7.c).remove("com.oplus.framework.network.drs.sdk.track");
                AbstractC0594uc.m("DRS_SDK_COMM_CPClientPool", "evict: delayed close done for authority=com.oplus.framework.network.drs.sdk.track");
                return;
            case 3:
                C0340l9 c0340l9 = (C0340l9) this.c;
                c0340l9.m = null;
                c0340l9.drawableStateChanged();
                return;
            case 4:
                C0119da c0119da = new C0119da();
                while (c0119da.c) {
                    ArrayList arrayListA = c0119da.next();
                    int size = arrayListA.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayListA.get(i);
                        i++;
                        C0035aa c0035aa = ((C0202ga) ((M2) this.c).c).a;
                        AbstractC0063ba.a.P((C0146ea) obj2);
                    }
                    c0119da.remove();
                }
                return;
            case 5:
                ((C0202ga) this.c).d.execute(new M2(4, this));
                return;
            case 6:
                Lock closeLock = ((Uc) this.c).d.getCloseLock();
                closeLock.lock();
                try {
                    try {
                        if (((Uc) this.c).a() && ((Uc) this.c).e.compareAndSet(true, false) && !((Uc) this.c).d.inTransaction()) {
                            try {
                                InterfaceC0048an interfaceC0048anX = ((Uc) this.c).d.getOpenHelper().x();
                                interfaceC0048anX.u();
                                try {
                                    hashSetA = a();
                                    try {
                                        interfaceC0048anX.t();
                                        interfaceC0048anX.c();
                                        closeLock.unlock();
                                        ((Uc) this.c).getClass();
                                        if (hashSetA == null || hashSetA.isEmpty()) {
                                            return;
                                        }
                                        synchronized (((Uc) this.c).i) {
                                            try {
                                                Iterator it = ((Uc) this.c).i.iterator();
                                                while (true) {
                                                    C0267ik c0267ik = (C0267ik) it;
                                                    if (!c0267ik.hasNext()) {
                                                        break;
                                                    } else {
                                                        Tc tc = (Tc) ((Map.Entry) c0267ik.next()).getValue();
                                                        int[] iArr = tc.a;
                                                        int length = iArr.length;
                                                        Set tables = null;
                                                        for (int i2 = 0; i2 < length; i2++) {
                                                            if (hashSetA.contains(Integer.valueOf(iArr[i2]))) {
                                                                if (length == 1) {
                                                                    tables = tc.d;
                                                                } else {
                                                                    if (tables == null) {
                                                                        tables = new HashSet(length);
                                                                    }
                                                                    tables.add(tc.b[i2]);
                                                                }
                                                            }
                                                        }
                                                        if (tables != null) {
                                                            C0228h8 c0228h8 = tc.c;
                                                            c0228h8.getClass();
                                                            Intrinsics.checkNotNullParameter(tables, "tables");
                                                            c0228h8.b.g(Unit.a);
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                        return;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        interfaceC0048anX.c();
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } catch (SQLiteException | IllegalStateException e) {
                                e = e;
                                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                            }
                        }
                        closeLock.unlock();
                        ((Uc) this.c).getClass();
                        return;
                    } catch (SQLiteException | IllegalStateException e2) {
                        e = e2;
                        hashSetA = null;
                    }
                } catch (Throwable th5) {
                    closeLock.unlock();
                    ((Uc) this.c).getClass();
                    throw th5;
                }
                break;
            case 7:
                for (Ck ck : ((Fk) this.c).a.values()) {
                    if (ck != null) {
                        int andSet = ck.u.getAndSet(0);
                        int andSet2 = ck.v.getAndSet(0);
                        String str = ck.a;
                        if (andSet > 0) {
                            Fk.g(andSet, str, "client_prefilter_status_drop");
                        }
                        if (andSet2 > 0) {
                            Fk.g(andSet2, str, "client_prefilter_sample_drop");
                        }
                    }
                }
                return;
            default:
                ActionMenuView actionMenuView = ((Toolbar) this.c).b;
                if (actionMenuView == null || (c0275j0 = actionMenuView.u) == null) {
                    return;
                }
                c0275j0.l();
                return;
        }
    }

    public M2(Vg vg, int i) {
        this.b = 1;
        this.c = vg;
    }
}
