package com.coui.appcompat.animation.touchanimation.param;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/coui/appcompat/animation/touchanimation/param/PressMaterialType;", "", "JELLY", "CANDY", "coui-support-animation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PressMaterialType {
    public static final PressMaterialType CANDY;
    public static final PressMaterialType JELLY;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ PressMaterialType[] f3306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ a f3307b;

    static {
        PressMaterialType pressMaterialType = new PressMaterialType("JELLY", 0);
        JELLY = pressMaterialType;
        PressMaterialType pressMaterialType2 = new PressMaterialType("CANDY", 1);
        CANDY = pressMaterialType2;
        PressMaterialType[] pressMaterialTypeArr = {pressMaterialType, pressMaterialType2};
        f3306a = pressMaterialTypeArr;
        f3307b = b.a(pressMaterialTypeArr);
    }

    public static a getEntries() {
        return f3307b;
    }

    public static PressMaterialType valueOf(String str) {
        return (PressMaterialType) Enum.valueOf(PressMaterialType.class, str);
    }

    public static PressMaterialType[] values() {
        return (PressMaterialType[]) f3306a.clone();
    }
}
