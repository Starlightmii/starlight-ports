package com.oplus.systemui.plugins.r8;

import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.xm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0688xm extends AbstractC0746zo {
    public static final C2 c = new C2(5);
    public final /* synthetic */ int a;
    public final AbstractC0746zo b;

    public /* synthetic */ C0688xm(AbstractC0746zo abstractC0746zo, int i) {
        this.a = i;
        this.b = abstractC0746zo;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final Object a(C0456pd c0456pd) throws IOException {
        switch (this.a) {
            case 0:
                Date date = (Date) this.b.a(c0456pd);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
            case 1:
                return new AtomicLong(((Number) this.b.a(c0456pd)).longValue());
            case 2:
                ArrayList arrayList = new ArrayList();
                c0456pd.a();
                while (c0456pd.G()) {
                    arrayList.add(Long.valueOf(((Number) this.b.a(c0456pd)).longValue()));
                }
                c0456pd.A();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i = 0; i < size; i++) {
                    atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
                }
                return atomicLongArray;
            default:
                if (c0456pd.T() != JsonToken.j) {
                    return this.b.a(c0456pd);
                }
                c0456pd.P();
                return null;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0746zo
    public final void b(C0595ud c0595ud, Object obj) throws IOException {
        switch (this.a) {
            case 0:
                this.b.b(c0595ud, (Timestamp) obj);
                break;
            case 1:
                this.b.b(c0595ud, Long.valueOf(((AtomicLong) obj).get()));
                break;
            case 2:
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                c0595ud.b();
                int length = atomicLongArray.length();
                for (int i = 0; i < length; i++) {
                    this.b.b(c0595ud, Long.valueOf(atomicLongArray.get(i)));
                }
                c0595ud.A();
                break;
            default:
                if (obj == null) {
                    c0595ud.E();
                } else {
                    this.b.b(c0595ud, obj);
                }
                break;
        }
    }
}
