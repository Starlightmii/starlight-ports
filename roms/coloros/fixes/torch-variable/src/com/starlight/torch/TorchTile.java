package com.starlight.torch;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.provider.Settings;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;

public class TorchTile extends TileService {
    public static final String KEY_ON = "starlight_torch_on";
    public static final String KEY_LEVEL = "starlight_torch_level";
    public static final String TILE_SPEC = "custom(com.starlight.torch/.TorchTile)";
    public static final int DEFAULT_LEVEL = 200;
    public static final int MAX_LEVEL = 500;

    @Override
    public void onStartListening() {
        updateTile();
    }

    @Override
    public void onTileAdded() {
        updateTile();
    }

    @Override
    public void onClick() {
        setOn(this, !isOn(this));
        updateTile();
    }


    private void updateTile() {
        Tile tile = getQsTile();
        if (tile == null) return;
        boolean on = isOn(this);
        tile.setState(on ? Tile.STATE_ACTIVE : Tile.STATE_INACTIVE);
        tile.setLabel(getString(R.string.tile_label));
        int pct = getLevel(this) * 100 / MAX_LEVEL;
        tile.setSubtitle(on ? getString(R.string.level_value, pct) : null);
        tile.setIcon(Icon.createWithResource(this, R.drawable.ic_torch));
        tile.updateTile();
    }

    public static boolean isOn(Context c) {
        return Settings.Global.getInt(c.getContentResolver(), KEY_ON, 0) == 1;
    }

    public static int getLevel(Context c) {
        int v = Settings.Global.getInt(c.getContentResolver(), KEY_LEVEL, DEFAULT_LEVEL);
        if (v < 1) v = 1;
        if (v > MAX_LEVEL) v = MAX_LEVEL;
        return v;
    }

    public static void setOn(Context c, boolean on) {
        try {
            Settings.Global.putInt(c.getContentResolver(), KEY_ON, on ? 1 : 0);
        } catch (SecurityException ignored) {
        }
    }

    public static void setLevel(Context c, int level) {
        if (level < 1) level = 1;
        if (level > MAX_LEVEL) level = MAX_LEVEL;
        try {
            Settings.Global.putInt(c.getContentResolver(), KEY_LEVEL, level);
        } catch (SecurityException ignored) {
        }
    }

    public static final String KEY_TILES_OPLUS = "oplus_sysui_qs_tiles";
    public static final String KEY_TILES_AOSP = "sysui_qs_tiles";

    public static void ensureTileSpec(Context c) {
        try {
            String tiles = secureGet(c, KEY_TILES_OPLUS);
            String writeKey = KEY_TILES_OPLUS;
            if (tiles == null || tiles.isEmpty()) {
                tiles = secureGet(c, KEY_TILES_AOSP);
                writeKey = KEY_TILES_AOSP;
            }
            if (tiles == null || tiles.isEmpty()) {
                String def = defaultTiles(c);
                if (def == null || def.isEmpty()) return;
                tiles = def;
            }
            StringBuilder sb = new StringBuilder();
            boolean have = false;
            for (String raw : tiles.split(",")) {
                String p = raw.trim();
                if (p.isEmpty()) continue;
                if (p.equals("flashlight")) p = TILE_SPEC;
                if (p.equals(TILE_SPEC)) {
                    if (have) continue;
                    have = true;
                }
                if (sb.length() > 0) sb.append(',');
                sb.append(p);
            }
            if (!have) {
                if (sb.length() > 0) sb.append(',');
                sb.append(TILE_SPEC);
            }
            String out = sb.toString();
            android.util.Log.i("StarlightTorch", "qs tiles (" + writeKey + ") before=[" + tiles + "] after=[" + out + "]");
            if (!out.equals(tiles)) {
                securePut(c, writeKey, out);
                if (!KEY_TILES_AOSP.equals(writeKey)) securePut(c, KEY_TILES_AOSP, out);
                android.util.Log.i("StarlightTorch", "qs tiles write ok");
            }
        } catch (Exception e) {
            android.util.Log.e("StarlightTorch", "qs tiles rewrite failed", e);
        }
    }

    private static String secureGet(Context c, String key) {
        try {
            return Settings.Secure.getString(c.getContentResolver(), key);
        } catch (Exception e) {
            android.util.Log.w("StarlightTorch", "secure get " + key + " failed: " + e);
            return null;
        }
    }

    private static void securePut(Context c, String key, String value) {
        try {
            Settings.Secure.putString(c.getContentResolver(), key, value);
        } catch (Exception e) {
            android.util.Log.w("StarlightTorch", "secure put " + key + " failed: " + e);
        }
    }

    private static String defaultTiles(Context c) {
        try {
            Resources r = c.getPackageManager().getResourcesForApplication("com.android.systemui");
            int id = r.getIdentifier("quick_settings_tiles_default", "string", "com.android.systemui");
            if (id != 0) return r.getString(id);
        } catch (Exception ignored) {
        }
        return null;
    }
}
