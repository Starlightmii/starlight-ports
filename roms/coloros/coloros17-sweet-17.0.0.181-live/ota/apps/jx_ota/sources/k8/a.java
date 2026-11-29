package k8;

import com.oplus.anim.parser.moshi.JsonEncodingException;
import com.oplus.anim.parser.moshi.JsonReader$Token;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a8.d f10698a = a8.d.v("k", "x", "y");

    public static j8.b a(com.oplus.anim.parser.moshi.b bVar, com.oplus.anim.a aVar) throws JsonEncodingException, EOFException {
        ArrayList arrayList = new ArrayList();
        if (bVar.k() == JsonReader$Token.BEGIN_ARRAY) {
            bVar.a();
            while (bVar.f()) {
                arrayList.add(new d8.l(aVar, q.b(bVar, aVar, l8.f.c(), f.f10713e, bVar.k() == JsonReader$Token.BEGIN_OBJECT, false)));
            }
            bVar.c();
            r.b(arrayList);
        } else {
            arrayList.add(new m8.b(p.b(bVar, l8.f.c())));
        }
        return new j8.b(arrayList, 8);
    }

    public static g8.e b(com.oplus.anim.parser.moshi.b bVar, com.oplus.anim.a aVar) throws IOException {
        bVar.b();
        j8.b bVarA = null;
        g8.b bVarQ = null;
        boolean z10 = false;
        g8.b bVarQ2 = null;
        while (bVar.k() != JsonReader$Token.END_OBJECT) {
            int iM = bVar.m(f10698a);
            if (iM == 0) {
                bVarA = a(bVar, aVar);
            } else if (iM != 1) {
                if (iM != 2) {
                    bVar.n();
                    bVar.o();
                } else if (bVar.k() == JsonReader$Token.STRING) {
                    bVar.o();
                    z10 = true;
                } else {
                    bVarQ = e9.a.Q(bVar, aVar, true);
                }
            } else if (bVar.k() == JsonReader$Token.STRING) {
                bVar.o();
                z10 = true;
            } else {
                bVarQ2 = e9.a.Q(bVar, aVar, true);
            }
        }
        bVar.d();
        if (z10) {
            aVar.a("EffectiveAnimation doesn't support expressions.");
        }
        return bVarA != null ? bVarA : new g8.c(bVarQ2, bVarQ);
    }
}
