package com.google.common.collect;

import java.util.AbstractMap;

/* JADX INFO: loaded from: classes.dex */
public final class d9 extends f {
    public final /* synthetic */ int c;
    public Cut d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l4 f6312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e9 f6313f;

    public /* synthetic */ d9(e9 e9Var, Cut cut, l4 l4Var, int i9) {
        this.c = i9;
        this.f6312e = l4Var;
        this.f6313f = e9Var;
        this.d = cut;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.common.collect.f
    public final Object a() {
        Range rangeCreate;
        switch (this.c) {
            case 0:
                if (this.f6313f.c.upperBound.isLessThan(this.d) || this.d == Cut.aboveAll()) {
                    this.f6332a = AbstractIterator$State.DONE;
                    return null;
                }
                l4 l4Var = this.f6312e;
                if (l4Var.hasNext()) {
                    Range range = (Range) l4Var.next();
                    rangeCreate = Range.create(this.d, range.lowerBound);
                    this.d = range.upperBound;
                } else {
                    rangeCreate = Range.create(this.d, Cut.aboveAll());
                    this.d = Cut.aboveAll();
                }
                return new AbstractMap.SimpleImmutableEntry(rangeCreate.lowerBound, rangeCreate);
            default:
                if (this.d == Cut.belowAll()) {
                    this.f6332a = AbstractIterator$State.DONE;
                    return null;
                }
                l4 l4Var2 = this.f6312e;
                boolean zHasNext = l4Var2.hasNext();
                e9 e9Var = this.f6313f;
                if (zHasNext) {
                    Range range2 = (Range) l4Var2.next();
                    Range rangeCreate2 = Range.create(range2.upperBound, this.d);
                    this.d = range2.lowerBound;
                    if (e9Var.c.lowerBound.isLessThan(rangeCreate2.lowerBound)) {
                        return new AbstractMap.SimpleImmutableEntry(rangeCreate2.lowerBound, rangeCreate2);
                    }
                } else if (e9Var.c.lowerBound.isLessThan(Cut.belowAll())) {
                    Range rangeCreate3 = Range.create(Cut.belowAll(), this.d);
                    this.d = Cut.belowAll();
                    return new AbstractMap.SimpleImmutableEntry(Cut.belowAll(), rangeCreate3);
                }
                this.f6332a = AbstractIterator$State.DONE;
                return null;
        }
    }
}
