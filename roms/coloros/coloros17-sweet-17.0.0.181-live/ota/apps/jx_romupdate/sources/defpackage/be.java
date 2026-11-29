package defpackage;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class be extends jf {
    public static final s3 c = new s3(5);
    public final /* synthetic */ int a;
    public jf b;

    public /* synthetic */ be(int i) {
        this.a = i;
    }

    @Override // defpackage.jf
    public final Object b(v8 v8Var) {
        switch (this.a) {
            case 0:
                Date date = (Date) this.b.b(v8Var);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
            case 1:
                return new AtomicLong(((Number) this.b.b(v8Var)).longValue());
            case 2:
                ArrayList arrayList = new ArrayList();
                v8Var.x();
                while (v8Var.F()) {
                    arrayList.add(Long.valueOf(((Number) this.b.b(v8Var)).longValue()));
                }
                v8Var.B();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i = 0; i < size; i++) {
                    atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
                }
                return atomicLongArray;
            default:
                if (v8Var.S() != 9) {
                    return this.b.b(v8Var);
                }
                v8Var.O();
                return null;
        }
    }

    @Override // defpackage.jf
    public final void c(w8 w8Var, Object obj) {
        switch (this.a) {
            case 0:
                this.b.c(w8Var, (Timestamp) obj);
                break;
            case 1:
                this.b.c(w8Var, Long.valueOf(((AtomicLong) obj).get()));
                break;
            case 2:
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                w8Var.y();
                int length = atomicLongArray.length();
                for (int i = 0; i < length; i++) {
                    this.b.c(w8Var, Long.valueOf(atomicLongArray.get(i)));
                }
                w8Var.B();
                break;
            default:
                if (obj == null) {
                    w8Var.F();
                } else {
                    this.b.c(w8Var, obj);
                }
                break;
        }
    }
}
