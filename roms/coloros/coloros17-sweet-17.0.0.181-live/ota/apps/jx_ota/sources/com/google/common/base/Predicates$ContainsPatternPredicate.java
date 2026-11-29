package com.google.common.base;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class Predicates$ContainsPatternPredicate implements w, Serializable {
    private static final long serialVersionUID = 0;
    final i pattern;

    public Predicates$ContainsPatternPredicate(i iVar) {
        iVar.getClass();
        this.pattern = iVar;
    }

    @Override // com.google.common.base.w
    public boolean equals(Object obj) {
        if (!(obj instanceof Predicates$ContainsPatternPredicate)) {
            return false;
        }
        Predicates$ContainsPatternPredicate predicates$ContainsPatternPredicate = (Predicates$ContainsPatternPredicate) obj;
        return Objects.equals(this.pattern.pattern(), predicates$ContainsPatternPredicate.pattern.pattern()) && this.pattern.flags() == predicates$ContainsPatternPredicate.pattern.flags();
    }

    public int hashCode() {
        return Objects.hash(this.pattern.pattern(), Integer.valueOf(this.pattern.flags()));
    }

    public String toString() {
        com.coui.appcompat.poplist.d dVarE = y.E(this.pattern);
        dVarE.b(this.pattern.pattern(), "pattern");
        dVarE.a(this.pattern.flags(), "pattern.flags");
        return dc.a.u("Predicates.contains(", dVarE.toString(), ")");
    }

    @Override // com.google.common.base.w
    public boolean apply(CharSequence charSequence) {
        return ((q) this.pattern.matcher(charSequence)).f6032a.find();
    }
}
