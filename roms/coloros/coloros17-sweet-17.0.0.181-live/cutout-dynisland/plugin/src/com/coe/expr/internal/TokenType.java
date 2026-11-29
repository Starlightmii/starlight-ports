package com.coe.expr.internal;

import kotlin.enums.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class TokenType {
    public static final TokenType b;
    public static final TokenType c;
    public static final TokenType d;
    public static final TokenType e;
    public static final TokenType f;
    public static final TokenType g;
    public static final TokenType h;
    public static final TokenType i;
    public static final TokenType j;
    public static final TokenType k;
    public static final TokenType l;
    public static final TokenType m;
    public static final TokenType n;
    public static final TokenType o;
    public static final TokenType p;
    public static final TokenType q;
    public static final TokenType r;
    public static final TokenType s;
    public static final TokenType t;
    public static final TokenType u;
    public static final TokenType v;
    public static final TokenType w;
    public static final /* synthetic */ TokenType[] x;

    static {
        TokenType tokenType = new TokenType("PLUS", 0);
        b = tokenType;
        TokenType tokenType2 = new TokenType("MINUS", 1);
        c = tokenType2;
        TokenType tokenType3 = new TokenType("STAR", 2);
        d = tokenType3;
        TokenType tokenType4 = new TokenType("SLASH", 3);
        e = tokenType4;
        TokenType tokenType5 = new TokenType("MODULO", 4);
        f = tokenType5;
        TokenType tokenType6 = new TokenType("EXPONENT", 5);
        g = tokenType6;
        TokenType tokenType7 = new TokenType("SQUARE_ROOT", 6);
        h = tokenType7;
        TokenType tokenType8 = new TokenType("ASSIGN", 7);
        i = tokenType8;
        TokenType tokenType9 = new TokenType("EQUAL_EQUAL", 8);
        j = tokenType9;
        TokenType tokenType10 = new TokenType("NOT_EQUAL", 9);
        k = tokenType10;
        TokenType tokenType11 = new TokenType("GREATER", 10);
        l = tokenType11;
        TokenType tokenType12 = new TokenType("GREATER_EQUAL", 11);
        m = tokenType12;
        TokenType tokenType13 = new TokenType("LESS", 12);
        n = tokenType13;
        TokenType tokenType14 = new TokenType("LESS_EQUAL", 13);
        o = tokenType14;
        TokenType tokenType15 = new TokenType("BAR_BAR", 14);
        p = tokenType15;
        TokenType tokenType16 = new TokenType("AMP_AMP", 15);
        q = tokenType16;
        TokenType tokenType17 = new TokenType("COMMA", 16);
        r = tokenType17;
        TokenType tokenType18 = new TokenType("LEFT_PAREN", 17);
        s = tokenType18;
        TokenType tokenType19 = new TokenType("RIGHT_PAREN", 18);
        t = tokenType19;
        TokenType tokenType20 = new TokenType("NUMBER", 19);
        u = tokenType20;
        TokenType tokenType21 = new TokenType("IDENTIFIER", 20);
        v = tokenType21;
        TokenType tokenType22 = new TokenType("EOF", 21);
        w = tokenType22;
        TokenType[] tokenTypeArr = {tokenType, tokenType2, tokenType3, tokenType4, tokenType5, tokenType6, tokenType7, tokenType8, tokenType9, tokenType10, tokenType11, tokenType12, tokenType13, tokenType14, tokenType15, tokenType16, tokenType17, tokenType18, tokenType19, tokenType20, tokenType21, tokenType22};
        x = tokenTypeArr;
        a.a(tokenTypeArr);
    }

    public static TokenType valueOf(String str) {
        return (TokenType) Enum.valueOf(TokenType.class, str);
    }

    public static TokenType[] values() {
        return (TokenType[]) x.clone();
    }
}
