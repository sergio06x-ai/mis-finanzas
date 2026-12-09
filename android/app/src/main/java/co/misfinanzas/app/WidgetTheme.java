package co.misfinanzas.app;

import android.widget.RemoteViews;
import org.json.JSONObject;

/** Aplica el tema elegido en la app (claro u oscuro) a un widget. En "auto" sigue el tema del celular. */
final class WidgetTheme {
    private static final int INK_LIGHT = 0xFF15201B, MUTED_LIGHT = 0xFF6F7C76;
    private static final int INK_DARK = 0xFFEEF2F0, MUTED_DARK = 0xFF9AA6A1;

    private WidgetTheme() {}

    static void apply(RemoteViews rv, JSONObject d, int root, int[] ink, int[] muted) {
        String t = d == null ? "auto" : d.optString("tema", "auto");
        if (!"claro".equals(t) && !"oscuro".equals(t)) return;
        boolean dark = "oscuro".equals(t);
        rv.setInt(root, "setBackgroundResource", dark ? R.drawable.widget_bg_dark : R.drawable.widget_bg_light);
        int ci = dark ? INK_DARK : INK_LIGHT, cm = dark ? MUTED_DARK : MUTED_LIGHT;
        if (ink != null) for (int id : ink) rv.setTextColor(id, ci);
        if (muted != null) for (int id : muted) rv.setTextColor(id, cm);
    }
}
