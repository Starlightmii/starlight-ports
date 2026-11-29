package com.google.common.base;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class l implements o {
    private final boolean handleNullAutomatically = true;
    private transient l reverse;

    public static <A, B> l from(o oVar, o oVar2) {
        return new Converter$FunctionBasedConverter(oVar, oVar2, null);
    }

    public static <T> l identity() {
        return (Converter$IdentityConverter) Converter$IdentityConverter.INSTANCE;
    }

    public final <C> l andThen(l lVar) {
        return doAndThen(lVar);
    }

    @Override // com.google.common.base.o
    @Deprecated
    public final Object apply(Object obj) {
        return convert(obj);
    }

    public final Object convert(Object obj) {
        return correctedDoForward(obj);
    }

    public Iterable<Object> convertAll(final Iterable<Object> iterable) {
        y.l(iterable, "fromIterable");
        return new Iterable() { // from class: com.google.common.base.j
            @Override // java.lang.Iterable
            public final Iterator iterator() {
                l lVar = this.f6028a;
                lVar.getClass();
                return new k(lVar, iterable);
            }
        };
    }

    public Object correctedDoBackward(Object obj) {
        if (!this.handleNullAutomatically) {
            return doBackward(obj);
        }
        if (obj == null) {
            return null;
        }
        Object objDoBackward = doBackward(obj);
        objDoBackward.getClass();
        return objDoBackward;
    }

    public Object correctedDoForward(Object obj) {
        if (!this.handleNullAutomatically) {
            return doForward(obj);
        }
        if (obj == null) {
            return null;
        }
        Object objDoForward = doForward(obj);
        objDoForward.getClass();
        return objDoForward;
    }

    public <C> l doAndThen(l lVar) {
        lVar.getClass();
        return new Converter$ConverterComposition(this, lVar);
    }

    public abstract Object doBackward(Object obj);

    public abstract Object doForward(Object obj);

    @Override // com.google.common.base.o
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public l reverse() {
        l lVar = this.reverse;
        if (lVar != null) {
            return lVar;
        }
        Converter$ReverseConverter converter$ReverseConverter = new Converter$ReverseConverter(this);
        this.reverse = converter$ReverseConverter;
        return converter$ReverseConverter;
    }
}
