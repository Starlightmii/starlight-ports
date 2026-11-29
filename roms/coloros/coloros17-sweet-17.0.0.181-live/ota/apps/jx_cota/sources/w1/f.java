package w1;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class f extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f9900c;
    public final boolean d;

    public f(Class cls, b2.d dVar) {
        super(cls, dVar);
        boolean z10 = false;
        this.d = false;
        t1.b bVarC = dVar.c();
        if (bVarC != null) {
            Class clsDeserializeUsing = bVarC.deserializeUsing();
            if (clsDeserializeUsing != null && clsDeserializeUsing != Void.class) {
                z10 = true;
            }
            this.d = z10;
        }
    }

    @Override // w1.l
    public final int b() {
        r rVar = this.f9900c;
        if (rVar != null) {
            return rVar.d();
        }
        return 2;
    }

    @Override // w1.l
    public final void c(v1.b bVar, Object obj, Type type, HashMap map) {
        v1.b bVar2;
        Object objE;
        if (this.f9900c == null) {
            f(bVar.f9716b);
        }
        r rVarC = this.f9900c;
        b2.d dVar = this.f9906a;
        Type typeF = dVar.f2445f;
        if (type instanceof ParameterizedType) {
            v1.i iVar = bVar.f9719f;
            if (iVar != null) {
                iVar.f9768e = (ParameterizedType) type;
            }
            if (typeF != type) {
                typeF = b2.d.f(this.f9907b, type, typeF, null);
                if (rVarC instanceof n) {
                    rVarC = bVar.f9716b.c(typeF);
                }
            }
        }
        Type type2 = typeF;
        boolean z10 = rVarC instanceof m;
        int i7 = dVar.j;
        String str = dVar.f2441a;
        if (!z10 || i7 == 0) {
            String str2 = dVar.f2455q;
            if (!(str2 == null && i7 == 0) && (rVarC instanceof e)) {
                bVar2 = bVar;
                objE = ((e) rVarC).e(bVar2, type2, dVar.f2441a, str2, dVar.j);
            } else {
                bVar2 = bVar;
                objE = rVarC.b(bVar2, type2, str);
            }
        } else {
            objE = ((m) rVarC).e(bVar, type2, str, i7);
            bVar2 = bVar;
        }
        if (objE instanceof byte[]) {
            String str3 = dVar.f2455q;
            if ("gzip".equals(str3) || "gzip,base64".equals(str3)) {
                try {
                    GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream((byte[]) objE));
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        byte[] bArr = new byte[1024];
                        int i10 = gZIPInputStream.read(bArr);
                        if (i10 == -1) {
                            break;
                        } else if (i10 > 0) {
                            byteArrayOutputStream.write(bArr, 0, i10);
                        }
                    }
                    objE = byteArrayOutputStream.toByteArray();
                } catch (IOException e10) {
                    throw new s1.d("unzip bytes error.", e10);
                }
            }
        }
        if (bVar2.j == 1) {
            v1.a aVarF = bVar2.F();
            aVarF.f9714c = this;
            aVarF.d = bVar2.f9719f;
            bVar2.j = 0;
            return;
        }
        if (obj == null) {
            map.put(str, objE);
        } else {
            d(obj, objE);
        }
    }

    public final r f(v1.l lVar) {
        if (this.f9900c == null) {
            b2.d dVar = this.f9906a;
            t1.b bVarC = dVar.c();
            if (bVarC == null || bVarC.deserializeUsing() == Void.class) {
                this.f9900c = lVar.d(dVar.f2445f, dVar.f2444e);
            } else {
                try {
                    this.f9900c = (r) bVarC.deserializeUsing().newInstance();
                } catch (Exception e10) {
                    throw new s1.d("create deserializeUsing ObjectDeserializer error", e10);
                }
            }
        }
        return this.f9900c;
    }
}
