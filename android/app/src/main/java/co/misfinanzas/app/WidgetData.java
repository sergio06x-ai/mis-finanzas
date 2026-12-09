package co.misfinanzas.app;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import org.json.JSONObject;

/** Datos compartidos entre la app y los widgets. */
public final class WidgetData {
    public static final String PREFS = "mis_finanzas_widgets";
    public static final String KEY = "resumen";

    private WidgetData() {}

    public static JSONObject read(Context ctx) {
        String raw = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, null);
        if (raw == null) return null;
        try {
            return new JSONObject(raw);
        } catch (Exception e) {
            return null;
        }
    }

    public static void refreshAll(Context ctx) {
        AppWidgetManager m = AppWidgetManager.getInstance(ctx);
        int[] a = m.getAppWidgetIds(new ComponentName(ctx, ResumenWidget.class));
        if (a.length > 0) ResumenWidget.render(ctx, m, a);
        int[] b = m.getAppWidgetIds(new ComponentName(ctx, ProximosWidget.class));
        if (b.length > 0) ProximosWidget.render(ctx, m, b);
        int[] c = m.getAppWidgetIds(new ComponentName(ctx, SaldosWidget.class));
        if (c.length > 0) SaldosWidget.render(ctx, m, c);
        int[] e = m.getAppWidgetIds(new ComponentName(ctx, PresupuestoWidget.class));
        if (e.length > 0) PresupuestoWidget.render(ctx, m, e);
        int[] f = m.getAppWidgetIds(new ComponentName(ctx, MetasWidget.class));
        if (f.length > 0) MetasWidget.render(ctx, m, f);
        int[] g = m.getAppWidgetIds(new ComponentName(ctx, AccionesWidget.class));
        if (g.length > 0) AccionesWidget.render(ctx, m, g);
    }

    /** Abre la app; si uri no es null, la abre en esa acción (por ejemplo misfinanzas://nuevo). */
    public static PendingIntent openApp(Context ctx, String uri, int requestCode) {
        Intent i = new Intent(ctx, MainActivity.class);
        if (uri != null) {
            i.setAction(Intent.ACTION_VIEW);
            i.setData(Uri.parse(uri));
        } else {
            i.setAction(Intent.ACTION_MAIN);
            i.addCategory(Intent.CATEGORY_LAUNCHER);
        }
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        return PendingIntent.getActivity(ctx, requestCode, i, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }
}
