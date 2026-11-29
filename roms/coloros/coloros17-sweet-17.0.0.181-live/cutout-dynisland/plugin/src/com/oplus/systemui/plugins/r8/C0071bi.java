package com.oplus.systemui.plugins.r8;

import com.coe.expr.ExpressionException;
import com.coe.expr.internal.TokenType;
import java.math.BigDecimal;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.bi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0071bi {
    public final ArrayList a;
    public int b;

    public C0071bi(ArrayList tokens) {
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        this.a = tokens;
    }

    public void a(com.oplus.systemui.plugins.seedling.data.interceptor.c interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.a.add(interceptor);
    }

    public AbstractC0397na b() {
        AbstractC0397na abstractC0397naI = i();
        while (h(TokenType.b, TokenType.c)) {
            abstractC0397naI = new C0223h3(abstractC0397naI, j(), i(), 0);
        }
        return abstractC0397naI;
    }

    public AbstractC0397na c() {
        AbstractC0397na abstractC0397naF = f();
        while (h(TokenType.q)) {
            abstractC0397naF = new C0223h3(abstractC0397naF, j(), f(), 1);
        }
        while (h(TokenType.p)) {
            Jn jnJ = j();
            AbstractC0397na abstractC0397naF2 = f();
            while (h(TokenType.q)) {
                abstractC0397naF2 = new C0223h3(abstractC0397naF2, j(), f(), 1);
            }
            abstractC0397naF = new C0223h3(abstractC0397naF, jnJ, abstractC0397naF2, 1);
        }
        if (!h(TokenType.i)) {
            return abstractC0397naF;
        }
        AbstractC0397na abstractC0397naC = c();
        if (abstractC0397naF instanceof Ap) {
            return new G2(((Ap) abstractC0397naF).a, abstractC0397naC, 0);
        }
        Intrinsics.checkNotNullParameter("Invalid assignment target", "message");
        throw new ExpressionException("Invalid assignment target");
    }

    public boolean d(TokenType tokenType) {
        ArrayList arrayList = this.a;
        return !(((Jn) arrayList.get(this.b)).a == TokenType.w) && ((Jn) arrayList.get(this.b)).a == tokenType;
    }

    public AbstractC0397na e() {
        AbstractC0397na abstractC0397naB = b();
        while (h(TokenType.l, TokenType.m, TokenType.n, TokenType.o)) {
            abstractC0397naB = new C0223h3(abstractC0397naB, j(), b(), 0);
        }
        return abstractC0397naB;
    }

    public AbstractC0397na f() {
        AbstractC0397na abstractC0397naE = e();
        while (h(TokenType.j, TokenType.k)) {
            abstractC0397naE = new C0223h3(abstractC0397naE, j(), e(), 0);
        }
        return abstractC0397naE;
    }

    public boolean g(com.oplus.systemui.plugins.seedling.data.interactor.n model) {
        Intrinsics.checkNotNullParameter(model, "model");
        int i = this.b;
        ArrayList arrayList = this.a;
        if (i >= arrayList.size()) {
            this.b = 0;
            return false;
        }
        int i2 = this.b;
        this.b = i2 + 1;
        boolean zA = ((com.oplus.systemui.plugins.seedling.data.interceptor.c) arrayList.get(i2)).a(model, this);
        this.b = 0;
        return zA;
    }

    public boolean h(TokenType... tokenTypeArr) {
        for (TokenType tokenType : tokenTypeArr) {
            if (d(tokenType)) {
                if (((Jn) this.a.get(this.b)).a != TokenType.w) {
                    this.b++;
                }
                j();
                return true;
            }
        }
        return false;
    }

    public AbstractC0397na i() {
        AbstractC0397na abstractC0397naK = k();
        while (h(TokenType.d, TokenType.e, TokenType.f)) {
            abstractC0397naK = new C0223h3(abstractC0397naK, j(), k(), 0);
        }
        return abstractC0397naK;
    }

    public Jn j() {
        return (Jn) this.a.get(this.b - 1);
    }

    public AbstractC0397na k() {
        AbstractC0397na rb;
        if (!h(TokenType.c) && !h(TokenType.h)) {
            TokenType tokenType = TokenType.v;
            TokenType tokenType2 = TokenType.s;
            int i = this.b;
            boolean zH = h(tokenType);
            ArrayList arrayList = this.a;
            if (zH && h(tokenType2)) {
                Jn jn = (Jn) new Pair(arrayList.get(this.b - 2), arrayList.get(this.b - 1)).a();
                ArrayList arrayList2 = new ArrayList();
                if (!d(TokenType.t)) {
                    do {
                        arrayList2.add(c());
                    } while (h(TokenType.r));
                }
                if (!d(TokenType.t)) {
                    throw new ExpressionException("Expected ')' after function arguments");
                }
                if (((Jn) arrayList.get(this.b)).a != TokenType.w) {
                    this.b++;
                }
                j();
                rb = new G2(jn.b, arrayList2);
            } else {
                this.b = i;
                if (h(TokenType.u)) {
                    BigDecimal bigDecimal = j().c;
                    Intrinsics.checkNotNull(bigDecimal, "null cannot be cast to non-null type java.math.BigDecimal");
                    rb = new Rb(bigDecimal);
                } else if (h(tokenType)) {
                    rb = new Ap(j());
                } else {
                    if (!h(tokenType2)) {
                        throw new ExpressionException(com.heytap.log.a.j(new StringBuilder("Expected expression after '"), j().b, "'."));
                    }
                    AbstractC0397na abstractC0397naC = c();
                    String strJ = com.heytap.log.a.j(new StringBuilder("Expected ')' after '"), j().b, "'.");
                    if (!d(TokenType.t)) {
                        throw new ExpressionException(strJ);
                    }
                    if (((Jn) arrayList.get(this.b)).a != TokenType.w) {
                        this.b++;
                    }
                    j();
                    rb = new Rb(abstractC0397naC);
                }
            }
            return h(TokenType.g) ? new C0223h3(rb, j(), k(), 0) : rb;
        }
        return new G2(j(), k(), 1);
    }

    public C0071bi() {
        this.a = new ArrayList();
    }
}
