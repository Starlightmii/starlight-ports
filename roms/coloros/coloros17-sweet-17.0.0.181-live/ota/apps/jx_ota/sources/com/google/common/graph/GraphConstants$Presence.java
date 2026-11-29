package com.google.common.graph;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class GraphConstants$Presence {
    public static final GraphConstants$Presence EDGE_EXISTS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ GraphConstants$Presence[] f6575a;

    static {
        GraphConstants$Presence graphConstants$Presence = new GraphConstants$Presence("EDGE_EXISTS", 0);
        EDGE_EXISTS = graphConstants$Presence;
        f6575a = new GraphConstants$Presence[]{graphConstants$Presence};
    }

    public static GraphConstants$Presence valueOf(String str) {
        return (GraphConstants$Presence) Enum.valueOf(GraphConstants$Presence.class, str);
    }

    public static GraphConstants$Presence[] values() {
        return (GraphConstants$Presence[]) f6575a.clone();
    }
}
