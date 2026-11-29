package com.coui.appcompat.uiutil;

/* JADX INFO: loaded from: classes.dex */
public enum AnimLevel {
    HIGN_END(1),
    MID_END(2),
    LOW_END(3),
    ULTRA_LOW_END(4);

    private final int mIntValue;

    AnimLevel(int i9) {
        this.mIntValue = i9;
    }

    public int getIntValue() {
        return this.mIntValue;
    }

    public static AnimLevel valueOf(int i9) {
        for (AnimLevel animLevel : values()) {
            if (animLevel.getIntValue() == i9) {
                return animLevel;
            }
        }
        throw new IllegalArgumentException("AnimLevel Invalid int value");
    }
}
