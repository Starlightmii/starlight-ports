package com.oplus.pantanal.plugin;

/* JADX INFO: loaded from: classes2.dex */
public final class Constants {
    public static final Constants INSTANCE = new Constants();

    public static final class PluginClassField {
        public static final PluginClassField INSTANCE = new PluginClassField();
        public static final String METHOD_GET_INSTANCE_SEEDLING_MANAGER = "getInstance";

        private PluginClassField() {
        }
    }

    public static final class PluginFilePath {
        public static final String FILE_CONFIG = "config.json";
        public static final PluginFilePath INSTANCE = new PluginFilePath();

        private PluginFilePath() {
        }
    }

    public static final class PluginType {
        public static final String BUILT_IN_PLUGIN_VERSION = "builtInPluginVersion";
        public static final String ERROR_VERSION = "error_version";
        public static final PluginType INSTANCE = new PluginType();
        public static final String LOCAL_PLUGIN_VERSION = "localPluginVersion";
        public static final String REMOTE_PLUGIN_VERSION = "remotePluginVersion";

        private PluginType() {
        }
    }

    private Constants() {
    }
}
