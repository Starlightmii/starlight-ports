package ma;

import androidx.appcompat.widget.c0;
import com.oplus.drs.core.db.service.s;
import com.oplus.drs.core.db.service.t;
import com.oplus.drs.core.upload.UploadBatchAssembler$ProtocolType;
import com.oplus.drs.core.upload.gate.n;
import com.oplus.drs.core.upload.upload.ChannelType;
import com.oplus.drs.core.upload.upload.ContinueAction;
import com.oplus.drs.core.upload.upload.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public final class c extends k {
    public volatile int c = 0;
    public final AtomicInteger d = new AtomicInteger(0);

    @Override // com.oplus.drs.core.upload.upload.k
    public final boolean a() {
        return this.d.getAndSet(0) > 0;
    }

    @Override // com.oplus.drs.core.upload.upload.k
    public final ChannelType b() {
        return ChannelType.REALTIME;
    }

    @Override // com.oplus.drs.core.upload.upload.k
    public final void c() {
        this.f7653a.d = false;
        this.f7653a.b();
        d.j("RealtimeChannel", "onTaskComplete");
    }

    @Override // com.oplus.drs.core.upload.upload.k
    public final void d(String str) {
        this.f7653a.d = false;
        super.d(str);
        d.j("RealtimeChannel", "onTaskError: " + str);
    }

    @Override // com.oplus.drs.core.upload.upload.k
    public final void e() {
        this.f7654b = false;
        com.oplus.drs.core.upload.upload.b bVar = this.f7653a;
        bVar.b();
        bVar.d = true;
        this.c = 0;
        this.d.set(0);
        d.j("RealtimeChannel", "onTaskStart");
    }

    @Override // com.oplus.drs.core.upload.upload.k
    public final void f(List list, c0 c0Var, boolean z10) {
        int size;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.oplus.drs.core.upload.d dVar = (com.oplus.drs.core.upload.d) it.next();
            String str = dVar.f7551a;
            if (str == null || str.isEmpty()) {
                throw new IllegalStateException("Scoped piggyback requires non-empty appId");
            }
            List list2 = dVar.c;
            if (!dVar.d && dVar.f7554f == UploadBatchAssembler$ProtocolType.TRACK && (size = list2.size()) < 100) {
                int i9 = 100 - size;
                Iterator it2 = list2.iterator();
                long length = 0;
                while (true) {
                    int length2 = 0;
                    if (!it2.hasNext()) {
                        break;
                    }
                    h9.c cVar = (h9.c) it2.next();
                    byte[] bArr = cVar.f9580g;
                    int length3 = bArr != null ? bArr.length : 0;
                    String str2 = cVar.f9578e;
                    if (str2 != null) {
                        length2 = str2.length();
                    }
                    length += (long) (length3 + length2 + 200);
                }
                int iMin = Math.min(100, i9 * 5);
                int i10 = iMin <= 0 ? i9 : iMin;
                boolean zC = ((n) c0Var.c).f7606a.c();
                t tVar = (t) c0Var.f716a;
                tVar.getClass();
                List<h9.c> list3 = (List) t.m(new s(tVar, dVar.f7551a, i10, z10, zC));
                if (list3 != null && !list3.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (h9.c cVar2 : list3) {
                        if (cVar2.f9587n != 0) {
                            cVar2.f9592s = false;
                            cVar2.f9593t = false;
                            arrayList.add(cVar2);
                        }
                    }
                    List listG = c0Var.g(arrayList);
                    ArrayList arrayList2 = new ArrayList();
                    int i11 = 0;
                    while (i11 < listG.size()) {
                        h9.c cVar3 = (h9.c) listG.get(i11);
                        byte[] bArr2 = cVar3.f9580g;
                        int length4 = bArr2 != null ? bArr2.length : 0;
                        String str3 = cVar3.f9578e;
                        length += (long) (length4 + (str3 != null ? str3.length() : 0) + 200);
                        if (length > 1048576) {
                            while (i11 < listG.size()) {
                                arrayList2.add((h9.c) listG.get(i11));
                                i11++;
                            }
                            break;
                        } else {
                            list2.add(cVar3);
                            if (list2.size() >= 100) {
                                while (true) {
                                    i11++;
                                    if (i11 >= listG.size()) {
                                        break;
                                    } else {
                                        arrayList2.add((h9.c) listG.get(i11));
                                    }
                                }
                            } else {
                                i11++;
                            }
                        }
                    }
                    tVar.l(arrayList2);
                }
            }
        }
    }

    @Override // com.oplus.drs.core.upload.upload.k
    public final List g(c0 c0Var, boolean z10) {
        List listO;
        com.oplus.drs.core.upload.upload.b bVar = this.f7653a;
        long[] jArr = bVar.f7618a;
        long[] jArr2 = bVar.f7619b;
        t tVar = (t) c0Var.f716a;
        tVar.getClass();
        tVar.i(System.currentTimeMillis());
        if (((AtomicInteger) c0Var.f719f).incrementAndGet() % (u4.d.Q(q8.a.f12648b, "ff_core_rt_migration_cutover", false) ? 20 : 5) == 0 && (listO = c0Var.o(z10)) != null && !((ArrayList) listO).isEmpty()) {
            return listO;
        }
        List listR = c0Var.r(z10, jArr, jArr2, false);
        return (listR == null || listR.isEmpty()) ? c0Var.o(z10) : listR;
    }

    @Override // com.oplus.drs.core.upload.upload.k
    public final ContinueAction h() {
        this.c++;
        if (this.c < 30) {
            return ContinueAction.CONTINUE_NOW;
        }
        d.j("RealtimeChannel", "shouldContinue: reached MAX_CONSECUTIVE_LOOPS (30), yield current task by YIELD_AND_CONTINUE");
        this.c = 0;
        return ContinueAction.YIELD_AND_CONTINUE;
    }
}
