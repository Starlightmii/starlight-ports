package c7;

import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.OutputPrefixType;
import j7.c2;
import j7.d2;
import j7.f2;
import j7.g2;
import j7.h2;
import j7.i2;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2760a = 0;

    static {
        Charset.forName("UTF-8");
    }

    public static i2 a(d2 d2Var) {
        f2 f2VarP = i2.p();
        int iR = d2Var.r();
        f2VarP.d();
        i2.m((i2) f2VarP.f6817b, iR);
        for (c2 c2Var : d2Var.q()) {
            g2 g2VarR = h2.r();
            String strR = c2Var.q().r();
            g2VarR.d();
            h2.m((h2) g2VarR.f6817b, strR);
            KeyStatusType keyStatusTypeT = c2Var.t();
            g2VarR.d();
            h2.o((h2) g2VarR.f6817b, keyStatusTypeT);
            OutputPrefixType outputPrefixTypeS = c2Var.s();
            g2VarR.d();
            h2.n((h2) g2VarR.f6817b, outputPrefixTypeS);
            int iR2 = c2Var.r();
            g2VarR.d();
            h2.p((h2) g2VarR.f6817b, iR2);
            h2 h2Var = (h2) g2VarR.b();
            f2VarP.d();
            i2.n((i2) f2VarP.f6817b, h2Var);
        }
        return (i2) f2VarP.b();
    }
}
