package com.google.android.datatransport.runtime.dagger.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class MembersInjectors$NoOpMembersInjector {
    public static final MembersInjectors$NoOpMembersInjector INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ MembersInjectors$NoOpMembersInjector[] f4935a;

    static {
        MembersInjectors$NoOpMembersInjector membersInjectors$NoOpMembersInjector = new MembersInjectors$NoOpMembersInjector("INSTANCE", 0);
        INSTANCE = membersInjectors$NoOpMembersInjector;
        f4935a = new MembersInjectors$NoOpMembersInjector[]{membersInjectors$NoOpMembersInjector};
    }

    public static MembersInjectors$NoOpMembersInjector valueOf(String str) {
        return (MembersInjectors$NoOpMembersInjector) Enum.valueOf(MembersInjectors$NoOpMembersInjector.class, str);
    }

    public static MembersInjectors$NoOpMembersInjector[] values() {
        return (MembersInjectors$NoOpMembersInjector[]) f4935a.clone();
    }

    public void injectMembers(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Cannot inject members into a null reference");
        }
    }
}
