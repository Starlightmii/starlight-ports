package com.google.common.reflect;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes.dex */
public final class f extends com.coui.appcompat.progressbar.o {
    public final /* synthetic */ TypeVariable c;
    public final /* synthetic */ com.coui.appcompat.progressbar.o d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(TypeVariable typeVariable, com.coui.appcompat.progressbar.o oVar) {
        super(4);
        this.c = typeVariable;
        this.d = oVar;
    }

    @Override // com.coui.appcompat.progressbar.o
    public final Type j(TypeVariable typeVariable, f fVar) {
        return typeVariable.getGenericDeclaration().equals(this.c.getGenericDeclaration()) ? typeVariable : this.d.j(typeVariable, fVar);
    }
}
