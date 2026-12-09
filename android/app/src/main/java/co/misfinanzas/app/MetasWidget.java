package co.misfinanzas.app;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.view.View;
import android.widget.RemoteViews;
import org.json.JSONObject;

/** Widget "Metas de ahorro": avance de hasta tres metas. */
public class MetasWidget extends AppWidgetProvider {
    private static final int[] ROWS = {R.id.m_row1, R.id.m_row2, R.id.m_row3};
    private static final int[] NAMES = {R.id.m_n1, R.id.m_n2, R.id.m_n3};
    private static final int[] PCTS = {R.id.m_p1, R.id.m_p2, R.id.m_p3};
    private static final int[] TEXTS = {R.id.m_t1, R.id.m_t2, R.id.m_t3};
    private static final int[] GOOD = {R.id.m_bgood1, R.id.m_bgood2, R.id.m_bgood3};
    private static final int[] WARN = {R.id.m_bwarn1, R.id.m_bwarn2, R.id.m_bwarn3};
    private static final int[] CRIT = {R.id.m_bcrit1, R.id.m_bcrit2, R.id.m_bcrit3};
    private static final int[] ACC = {R.id.m_bacc1, R.id.m_bacc2, R.id.m_bacc3};

    @Override
    public void onUpdate(Context ctx, AppWidgetManager manager, int[] ids) {
        render(ctx, manager, ids);
    }

    static void render(Context ctx, AppWidgetManager manager, int[] ids) {
        JSONObject d = WidgetData.read(ctx);
        for (int id : ids) {
            RemoteViews rv = new RemoteViews(ctx.getPackageName(), R.layout.widget_metas);
            int n = BarRows.fill(rv, d == null ? null : d.optJSONArray("metas"), ROWS, NAMES, PCTS, TEXTS, GOOD, WARN, CRIT, ACC);
            rv.setViewVisibility(R.id.m_empty, n == 0 ? View.VISIBLE : View.GONE);
            rv.setTextViewText(R.id.m_empty, d == null ? "Abre la app para cargar tus datos" : "Crea una meta en Planes");
            WidgetTheme.apply(rv, d, R.id.m_root, SaldosWidget.concat(NAMES, PCTS), SaldosWidget.concat(TEXTS, new int[]{R.id.m_title, R.id.m_empty}));
            rv.setOnClickPendingIntent(R.id.m_root, WidgetData.openApp(ctx, "misfinanzas://metas", 50));
            manager.updateAppWidget(id, rv);
        }
    }
}
