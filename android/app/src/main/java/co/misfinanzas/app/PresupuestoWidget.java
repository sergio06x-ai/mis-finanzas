package co.misfinanzas.app;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.view.View;
import android.widget.RemoteViews;
import org.json.JSONObject;

/** Widget "Presupuesto": las cuatro categorías más cerca de su límite, con semáforo. */
public class PresupuestoWidget extends AppWidgetProvider {
    private static final int[] ROWS = {R.id.b_row1, R.id.b_row2, R.id.b_row3, R.id.b_row4};
    private static final int[] NAMES = {R.id.b_n1, R.id.b_n2, R.id.b_n3, R.id.b_n4};
    private static final int[] PCTS = {R.id.b_p1, R.id.b_p2, R.id.b_p3, R.id.b_p4};
    private static final int[] TEXTS = {R.id.b_t1, R.id.b_t2, R.id.b_t3, R.id.b_t4};
    private static final int[] GOOD = {R.id.b_bgood1, R.id.b_bgood2, R.id.b_bgood3, R.id.b_bgood4};
    private static final int[] WARN = {R.id.b_bwarn1, R.id.b_bwarn2, R.id.b_bwarn3, R.id.b_bwarn4};
    private static final int[] CRIT = {R.id.b_bcrit1, R.id.b_bcrit2, R.id.b_bcrit3, R.id.b_bcrit4};
    private static final int[] ACC = {R.id.b_bacc1, R.id.b_bacc2, R.id.b_bacc3, R.id.b_bacc4};

    @Override
    public void onUpdate(Context ctx, AppWidgetManager manager, int[] ids) {
        render(ctx, manager, ids);
    }

    static void render(Context ctx, AppWidgetManager manager, int[] ids) {
        JSONObject d = WidgetData.read(ctx);
        for (int id : ids) {
            RemoteViews rv = new RemoteViews(ctx.getPackageName(), R.layout.widget_presupuesto);
            int n = BarRows.fill(rv, d == null ? null : d.optJSONArray("presu"), ROWS, NAMES, PCTS, TEXTS, GOOD, WARN, CRIT, ACC);
            rv.setViewVisibility(R.id.b_empty, n == 0 ? View.VISIBLE : View.GONE);
            rv.setTextViewText(R.id.b_empty, d == null ? "Abre la app para cargar tus datos" : "Define tu presupuesto en Ajustes de la app");
            rv.setTextViewText(R.id.b_title, d == null ? "Presupuesto del mes" : "Presupuesto · " + d.optString("mes", ""));
            WidgetTheme.apply(rv, d, R.id.b_root, SaldosWidget.concat(NAMES, PCTS), SaldosWidget.concat(TEXTS, new int[]{R.id.b_title, R.id.b_empty}));
            rv.setOnClickPendingIntent(R.id.b_root, WidgetData.openApp(ctx, "misfinanzas://analisis", 40));
            manager.updateAppWidget(id, rv);
        }
    }
}
