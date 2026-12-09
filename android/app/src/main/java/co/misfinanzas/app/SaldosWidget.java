package co.misfinanzas.app;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.view.View;
import android.widget.RemoteViews;
import org.json.JSONArray;
import org.json.JSONObject;

/** Widget "Saldos": hasta cuatro cuentas y tarjetas con su saldo o deuda. */
public class SaldosWidget extends AppWidgetProvider {
    private static final int[] ROWS = {R.id.s_row1, R.id.s_row2, R.id.s_row3, R.id.s_row4};
    private static final int[] NAMES = {R.id.s_n1, R.id.s_n2, R.id.s_n3, R.id.s_n4};
    private static final int[] SUBS = {R.id.s_s1, R.id.s_s2, R.id.s_s3, R.id.s_s4};
    private static final int[] VALS = {R.id.s_v1, R.id.s_v2, R.id.s_v3, R.id.s_v4};

    @Override
    public void onUpdate(Context ctx, AppWidgetManager manager, int[] ids) {
        render(ctx, manager, ids);
    }

    static void render(Context ctx, AppWidgetManager manager, int[] ids) {
        JSONObject d = WidgetData.read(ctx);
        JSONArray list = d == null ? null : d.optJSONArray("cuentas");
        int n = list == null ? 0 : Math.min(4, list.length());
        for (int id : ids) {
            RemoteViews rv = new RemoteViews(ctx.getPackageName(), R.layout.widget_saldos);
            rv.setTextViewText(R.id.s_total, d == null ? "" : "Disponible " + d.optString("disponible", ""));
            for (int i = 0; i < 4; i++) {
                JSONObject it = i < n ? list.optJSONObject(i) : null;
                if (it == null) { rv.setViewVisibility(ROWS[i], View.GONE); continue; }
                rv.setViewVisibility(ROWS[i], View.VISIBLE);
                rv.setTextViewText(NAMES[i], it.optString("n", ""));
                rv.setTextViewText(SUBS[i], it.optString("s", ""));
                rv.setTextViewText(VALS[i], it.optString("v", ""));
            }
            rv.setViewVisibility(R.id.s_empty, n == 0 ? View.VISIBLE : View.GONE);
            WidgetTheme.apply(rv, d, R.id.s_root, concat(NAMES, VALS, new int[]{R.id.s_total}), concat(SUBS, new int[]{R.id.s_title, R.id.s_empty}));
            for (int i = 0; i < n; i++) {
                JSONObject it = list.optJSONObject(i);
                if (it != null && it.optBoolean("neg", false)) rv.setTextColor(VALS[i], ctx.getResources().getColor(R.color.w_crit, null));
            }
            rv.setOnClickPendingIntent(R.id.s_root, WidgetData.openApp(ctx, "misfinanzas://cuentas", 30));
            manager.updateAppWidget(id, rv);
        }
    }

    static int[] concat(int[]... arrays) {
        int len = 0;
        for (int[] a : arrays) len += a.length;
        int[] out = new int[len];
        int k = 0;
        for (int[] a : arrays) for (int v : a) out[k++] = v;
        return out;
    }
}
