package co.misfinanzas.app;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.view.View;
import android.widget.RemoteViews;
import org.json.JSONArray;
import org.json.JSONObject;

/** Widget "Próximos pagos": los siguientes cuatro pagos de los próximos 30 días. */
public class ProximosWidget extends AppWidgetProvider {

    private static final int[] ROWS = {R.id.p_row1, R.id.p_row2, R.id.p_row3, R.id.p_row4};
    private static final int[] TITLES = {R.id.p_t1, R.id.p_t2, R.id.p_t3, R.id.p_t4};
    private static final int[] DATES = {R.id.p_f1, R.id.p_f2, R.id.p_f3, R.id.p_f4};
    private static final int[] AMOUNTS = {R.id.p_m1, R.id.p_m2, R.id.p_m3, R.id.p_m4};

    @Override
    public void onUpdate(Context ctx, AppWidgetManager manager, int[] ids) {
        render(ctx, manager, ids);
    }

    static void render(Context ctx, AppWidgetManager manager, int[] ids) {
        JSONObject d = WidgetData.read(ctx);
        JSONArray list = d == null ? null : d.optJSONArray("proximos");
        int n = list == null ? 0 : Math.min(4, list.length());
        for (int id : ids) {
            RemoteViews rv = new RemoteViews(ctx.getPackageName(), R.layout.widget_proximos);
            for (int i = 0; i < 4; i++) {
                if (i < n) {
                    JSONObject it = list.optJSONObject(i);
                    if (it == null) { rv.setViewVisibility(ROWS[i], View.GONE); continue; }
                    rv.setViewVisibility(ROWS[i], View.VISIBLE);
                    rv.setTextViewText(TITLES[i], it.optString("t", ""));
                    rv.setTextViewText(DATES[i], it.optString("f", ""));
                    rv.setTextViewText(AMOUNTS[i], it.optString("m", ""));
                    String c = it.optString("c", "info");
                    int color = "crit".equals(c) ? R.color.w_crit : "warn".equals(c) ? R.color.w_warn : R.color.w_muted;
                    rv.setTextColor(DATES[i], ctx.getResources().getColor(color, null));
                } else {
                    rv.setViewVisibility(ROWS[i], View.GONE);
                }
            }
            WidgetTheme.apply(rv, d, R.id.p_root, SaldosWidget.concat(TITLES, AMOUNTS), new int[]{R.id.p_title, R.id.p_empty});
            for (int i = 0; i < n; i++) {
                JSONObject it = list.optJSONObject(i);
                if (it == null) continue;
                String c = it.optString("c", "info");
                if ("crit".equals(c)) rv.setTextColor(DATES[i], ctx.getResources().getColor(R.color.w_crit, null));
                else if ("warn".equals(c)) rv.setTextColor(DATES[i], ctx.getResources().getColor(R.color.w_warn, null));
                else if (!"auto".equals(d.optString("tema", "auto"))) rv.setTextColor(DATES[i], "oscuro".equals(d.optString("tema")) ? 0xFF9AA6A1 : 0xFF6F7C76);
            }
            rv.setViewVisibility(R.id.p_empty, n == 0 ? View.VISIBLE : View.GONE);
            rv.setTextViewText(R.id.p_empty, d == null ? "Abre la app para cargar tus datos" : "No tienes pagos en los próximos 30 días");
            rv.setOnClickPendingIntent(R.id.p_root, WidgetData.openApp(ctx, "misfinanzas://proximos", 20));
            manager.updateAppWidget(id, rv);
        }
    }
}
