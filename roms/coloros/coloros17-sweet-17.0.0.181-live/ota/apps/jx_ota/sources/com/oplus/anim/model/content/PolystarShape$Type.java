package com.oplus.anim.model.content;

/* JADX INFO: loaded from: classes.dex */
public enum PolystarShape$Type {
    STAR(1),
    POLYGON(2);

    private final int value;

    PolystarShape$Type(int i9) {
        this.value = i9;
    }

    public static PolystarShape$Type forValue(int i9) {
        for (PolystarShape$Type polystarShape$Type : values()) {
            if (polystarShape$Type.value == i9) {
                return polystarShape$Type;
            }
        }
        return null;
    }
}
