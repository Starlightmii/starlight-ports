package com.google.common.base;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class Predicates$ContainsPatternFromStringPredicate extends Predicates$ContainsPatternPredicate {
    private static final long serialVersionUID = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Predicates$ContainsPatternFromStringPredicate(String str) {
        super(new JdkPattern(Pattern.compile(str)));
        str.getClass();
    }

    @Override // com.google.common.base.Predicates$ContainsPatternPredicate
    public String toString() {
        return "Predicates.containsPattern(" + this.pattern.pattern() + ")";
    }
}
