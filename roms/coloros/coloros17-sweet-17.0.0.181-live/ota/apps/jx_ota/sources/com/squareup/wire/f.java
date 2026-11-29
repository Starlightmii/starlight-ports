package com.squareup.wire;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f8464b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, FieldEncoding fieldEncoding, int i9) {
        super(fieldEncoding, List.class);
        this.f8463a = i9;
        switch (i9) {
            case 1:
                this.f8464b = hVar;
                super(fieldEncoding, List.class);
                break;
            default:
                this.f8464b = hVar;
                break;
        }
    }

    @Override // com.squareup.wire.h
    public final Object decode(i iVar) throws IOException {
        switch (this.f8463a) {
            case 0:
                return Collections.singletonList(this.f8464b.decode(iVar));
            case 1:
                return Collections.singletonList(this.f8464b.decode(iVar));
            default:
                long jC = iVar.c();
                Object objDecode = null;
                Object objDecode2 = null;
                while (true) {
                    int iF = iVar.f();
                    if (iF == -1) {
                        iVar.d(jC);
                        if (objDecode == null) {
                            throw new IllegalStateException("Map entry with null key");
                        }
                        if (objDecode2 != null) {
                            return Collections.singletonMap(objDecode, objDecode2);
                        }
                        throw new IllegalStateException("Map entry with null value");
                    }
                    g gVar = (g) this.f8464b;
                    if (iF == 1) {
                        objDecode = gVar.f8465a.decode(iVar);
                    } else if (iF == 2) {
                        objDecode2 = gVar.f8466b.decode(iVar);
                    }
                }
                break;
        }
    }

    @Override // com.squareup.wire.h
    public final void encode(j jVar, Object obj) {
        switch (this.f8463a) {
            case 0:
                List list = (List) obj;
                int size = list.size();
                for (int i9 = 0; i9 < size; i9++) {
                    this.f8464b.encode(jVar, list.get(i9));
                }
                return;
            case 1:
                throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
            default:
                throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
        }
    }

    @Override // com.squareup.wire.h
    public final void encodeWithTag(j jVar, int i9, Object obj) throws IOException {
        switch (this.f8463a) {
            case 0:
                List list = (List) obj;
                if (!list.isEmpty()) {
                    super.encodeWithTag(jVar, i9, list);
                }
                break;
            case 1:
                List list2 = (List) obj;
                int size = list2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f8464b.encodeWithTag(jVar, i9, list2.get(i10));
                }
                break;
            default:
                Iterator it = ((Map) obj).entrySet().iterator();
                while (it.hasNext()) {
                    ((g) this.f8464b).encodeWithTag(jVar, i9, (Map.Entry) it.next());
                }
                break;
        }
    }

    @Override // com.squareup.wire.h
    public final int encodedSize(Object obj) {
        switch (this.f8463a) {
            case 0:
                List list = (List) obj;
                int size = list.size();
                int iEncodedSize = 0;
                for (int i9 = 0; i9 < size; i9++) {
                    iEncodedSize += this.f8464b.encodedSize(list.get(i9));
                }
                return iEncodedSize;
            case 1:
                throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
            default:
                throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
        }
    }

    @Override // com.squareup.wire.h
    public final int encodedSizeWithTag(int i9, Object obj) {
        switch (this.f8463a) {
            case 0:
                List list = (List) obj;
                if (list.isEmpty()) {
                    return 0;
                }
                return super.encodedSizeWithTag(i9, list);
            case 1:
                List list2 = (List) obj;
                int size = list2.size();
                int iEncodedSizeWithTag = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    iEncodedSizeWithTag += this.f8464b.encodedSizeWithTag(i9, list2.get(i10));
                }
                return iEncodedSizeWithTag;
            default:
                Iterator it = ((Map) obj).entrySet().iterator();
                int iEncodedSizeWithTag2 = 0;
                while (it.hasNext()) {
                    iEncodedSizeWithTag2 += ((g) this.f8464b).encodedSizeWithTag(i9, (Map.Entry) it.next());
                }
                return iEncodedSizeWithTag2;
        }
    }

    @Override // com.squareup.wire.h
    public final Object redact(Object obj) {
        switch (this.f8463a) {
            case 0:
                return Collections.emptyList();
            case 1:
                return Collections.emptyList();
            default:
                return Collections.emptyMap();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, h hVar2) {
        super(FieldEncoding.LENGTH_DELIMITED, null);
        this.f8463a = 2;
        this.f8464b = new g(hVar, hVar2);
    }
}
