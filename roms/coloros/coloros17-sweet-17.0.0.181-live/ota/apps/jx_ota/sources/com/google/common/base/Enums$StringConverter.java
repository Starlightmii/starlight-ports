package com.google.common.base;

import java.io.Serializable;
import java.lang.Enum;

/* JADX INFO: loaded from: classes.dex */
final class Enums$StringConverter<T extends Enum<T>> extends l implements Serializable {
    private static final long serialVersionUID = 0;
    private final Class<T> enumClass;

    public Enums$StringConverter(Class<T> cls) {
        cls.getClass();
        this.enumClass = cls;
    }

    @Override // com.google.common.base.l, com.google.common.base.o
    public boolean equals(Object obj) {
        if (obj instanceof Enums$StringConverter) {
            return this.enumClass.equals(((Enums$StringConverter) obj).enumClass);
        }
        return false;
    }

    public int hashCode() {
        return this.enumClass.hashCode();
    }

    public String toString() {
        return "Enums.stringConverter(" + this.enumClass.getName() + ".class)";
    }

    @Override // com.google.common.base.l
    public String doBackward(T t4) {
        return t4.name();
    }

    @Override // com.google.common.base.l
    public T doForward(String str) {
        return (T) Enum.valueOf(this.enumClass, str);
    }
}
