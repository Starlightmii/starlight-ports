package com.oplus.nearx.protobuff.wire;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okio.Buffer;

/* JADX INFO: loaded from: classes.dex */
public final class e extends g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7906k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g f7907l;

    /* JADX WARN: Illegal instructions before constructor call */
    public e() {
        FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        super(fieldEncoding, null);
        this.f7907l = new f(fieldEncoding, null);
    }

    @Override // com.oplus.nearx.protobuff.wire.g
    public final Object b(h hVar) throws IOException {
        switch (this.f7906k) {
            case 0:
                return Collections.singletonList(this.f7907l.b(hVar));
            default:
                long jC = hVar.c();
                String utf8 = null;
                String utf9 = null;
                while (true) {
                    int iF = hVar.f();
                    if (iF == -1) {
                        hVar.d(jC);
                        if (utf8 == null) {
                            throw new IllegalStateException("Map entry with null key");
                        }
                        if (utf9 != null) {
                            return Collections.singletonMap(utf8, utf9);
                        }
                        throw new IllegalStateException("Map entry with null value");
                    }
                    Buffer buffer = hVar.f7916a;
                    f fVar = (f) this.f7907l;
                    if (iF == 1) {
                        fVar.getClass();
                        utf8 = buffer.readUtf8(hVar.b());
                    } else if (iF == 2) {
                        fVar.getClass();
                        utf9 = buffer.readUtf8(hVar.b());
                    }
                }
                break;
        }
    }

    @Override // com.oplus.nearx.protobuff.wire.g
    public final void d(a0.d dVar, Object obj) {
        switch (this.f7906k) {
            case 0:
                throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
            default:
                throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
        }
    }

    @Override // com.oplus.nearx.protobuff.wire.g
    public final void f(a0.d dVar, int i9, Object obj) {
        switch (this.f7906k) {
            case 0:
                List list = (List) obj;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f7907l.f(dVar, i9, list.get(i10));
                }
                break;
            default:
                Iterator it = ((Map) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((f) this.f7907l).f(dVar, i9, (Map.Entry) it.next());
                }
                break;
        }
    }

    @Override // com.oplus.nearx.protobuff.wire.g
    public final int g(Object obj) {
        switch (this.f7906k) {
            case 0:
                throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
            default:
                throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
        }
    }

    @Override // com.oplus.nearx.protobuff.wire.g
    public final int h(int i9, Object obj) {
        switch (this.f7906k) {
            case 0:
                List list = (List) obj;
                int size = list.size();
                int iH = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    iH += this.f7907l.h(i9, list.get(i10));
                }
                return iH;
            default:
                Iterator it = ((Map) obj).entrySet().iterator();
                int iH2 = 0;
                while (it.hasNext()) {
                    iH2 += ((f) this.f7907l).h(i9, (Map.Entry) it.next());
                }
                return iH2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, FieldEncoding fieldEncoding) {
        super(fieldEncoding, List.class);
        this.f7907l = gVar;
    }
}
