package com.oplus.systemui.livealert.notification.origin;

import android.content.ContentResolver;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.l;
import com.oplus.wrapper.os.Trace;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ d c;

    public /* synthetic */ c(d dVar, int i) {
        this.b = i;
        this.c = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ContentResolver contentResolver;
        ContentResolver contentResolver2;
        ContentResolver contentResolver3;
        ContentResolver contentResolver4;
        switch (this.b) {
            case 0:
                long j = Trace.TRACE_TAG_VIEW;
                d dVar = this.c;
                EntryType entryType = dVar.c;
                String strW = d.w(dVar);
                StringBuilder sb = new StringBuilder("NotificationLADataModel-onDestroy ");
                sb.append(entryType);
                sb.append(" ");
                Trace.traceBegin(j, com.heytap.log.a.k(sb, dVar.n, " ", strW));
                try {
                    try {
                        l lVar = com.oplus.systemui.livealert.notification.common.b.b.k().a;
                        if (lVar != null && (contentResolver = lVar.a.getContentResolver()) != null) {
                            contentResolver.call(d.w(dVar), "onDestroy", "", dVar.k);
                            break;
                        }
                        Trace.traceEnd(j);
                        return;
                    } catch (Throwable th) {
                        Trace.traceEnd(Trace.TRACE_TAG_VIEW);
                        throw th;
                    }
                } catch (IllegalArgumentException e) {
                    o.j("EntryData", "NotificationLADataModel", "onDestroy: call error: " + e.getMessage(), 8);
                    Trace.traceEnd(Trace.TRACE_TAG_VIEW);
                    return;
                }
            case 1:
                long j2 = Trace.TRACE_TAG_VIEW;
                d dVar2 = this.c;
                EntryType entryType2 = dVar2.c;
                String strW2 = d.w(dVar2);
                StringBuilder sb2 = new StringBuilder("NotificationLADataModel-onShow ");
                sb2.append(entryType2);
                sb2.append(" ");
                Trace.traceBegin(j2, com.heytap.log.a.k(sb2, dVar2.n, " ", strW2));
                try {
                    try {
                        l lVar2 = com.oplus.systemui.livealert.notification.common.b.b.k().a;
                        if (lVar2 != null && (contentResolver2 = lVar2.a.getContentResolver()) != null) {
                            contentResolver2.call(d.w(dVar2), "onShow", "", dVar2.k);
                            break;
                        }
                        Trace.traceEnd(j2);
                        return;
                    } catch (Throwable th2) {
                        Trace.traceEnd(Trace.TRACE_TAG_VIEW);
                        throw th2;
                    }
                } catch (IllegalArgumentException e2) {
                    o.j("EntryData", "NotificationLADataModel", "onShow: call error: " + e2.getMessage(), 8);
                    Trace.traceEnd(Trace.TRACE_TAG_VIEW);
                    return;
                }
            case 2:
                long j3 = Trace.TRACE_TAG_VIEW;
                d dVar3 = this.c;
                EntryType entryType3 = dVar3.c;
                String strW3 = d.w(dVar3);
                StringBuilder sb3 = new StringBuilder("NotificationLADataModel-onHide ");
                sb3.append(entryType3);
                sb3.append(" ");
                Trace.traceBegin(j3, com.heytap.log.a.k(sb3, dVar3.n, " ", strW3));
                try {
                    try {
                        l lVar3 = com.oplus.systemui.livealert.notification.common.b.b.k().a;
                        if (lVar3 != null && (contentResolver3 = lVar3.a.getContentResolver()) != null) {
                            contentResolver3.call(d.w(dVar3), "onHide", "", dVar3.k);
                            break;
                        }
                        Trace.traceEnd(j3);
                        return;
                    } catch (Throwable th3) {
                        Trace.traceEnd(Trace.TRACE_TAG_VIEW);
                        throw th3;
                    }
                } catch (IllegalArgumentException e3) {
                    o.j("EntryData", "NotificationLADataModel", "onHide: call error: " + e3.getMessage(), 8);
                    Trace.traceEnd(Trace.TRACE_TAG_VIEW);
                    return;
                }
            default:
                long j4 = Trace.TRACE_TAG_VIEW;
                d dVar4 = this.c;
                EntryType entryType4 = dVar4.c;
                String strW4 = d.w(dVar4);
                StringBuilder sb4 = new StringBuilder("NotificationLADataModel-onCreate ");
                sb4.append(entryType4);
                sb4.append(" ");
                Trace.traceBegin(j4, com.heytap.log.a.k(sb4, dVar4.n, " ", strW4));
                try {
                    try {
                        l lVar4 = com.oplus.systemui.livealert.notification.common.b.b.k().a;
                        if (lVar4 != null && (contentResolver4 = lVar4.a.getContentResolver()) != null) {
                            contentResolver4.call(d.w(dVar4), "onCreate", "", dVar4.k);
                            break;
                        }
                        Trace.traceEnd(j4);
                        return;
                    } catch (Throwable th4) {
                        Trace.traceEnd(Trace.TRACE_TAG_VIEW);
                        throw th4;
                    }
                } catch (IllegalArgumentException e4) {
                    o.j("EntryData", "NotificationLADataModel", "onCreate: call error: " + e4.getMessage(), 8);
                    Trace.traceEnd(Trace.TRACE_TAG_VIEW);
                    return;
                }
        }
    }
}
