package co.misfinanzas.app;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.view.View;
import android.widget.RemoteViews;
import org.json.JSONObject;

/** Widget "Resumen del mes": gastos, ingresos, ahorro, saldo disponible y presupuesto. */
public class ResumenWidget extends AppWidgetProvider {

    @Override
    public void onUpdate(Context ctx, AppWidgetManager manager, int[] ids) {
        render(ctx, manager, ids);
    }

    static void render(Context ctx, AppWidgetManager manager, int[] ids) {
        JSONObject d = WidgetData.read(ctx);
        for (int id : ids) {
            RemoteViews rv = new RemoteViews(ctx.getPackageName(), R.layout.widget_resumen);
            if (d == null) {
                rv.setTextViewText(R.id.w_mes, "Mis Finanzas");
                rv.setTextViewText(R.id.w_gastos, "—");
                rv.setTextViewText(R.id.w_ingresos, "Abre la app para cargar tus datos");
                rv.setTextViewText(R.id.w_ahorro, "");
                rv.setTextViewText(R.id.w_disp, "");
                rv.setViewVisibility(R.id.w_bud_row, View.GONE);
                rv.setTextViewText(R.id.w_upd, "");
            } else {
                rv.setTextViewText(R.id.w_mes, d.optString("mes", ""));
                rv.setTextViewText(R.id.w_gastos, d.optString("gastos", "—"));
                rv.setTextViewText(R.id.w_ingresos, "Ingresos " + d.optString("ingresos", ""));
                rv.setTextViewText(R.id.w_ahorro, "Ahorro " + d.optString("ahorro", ""));
                rv.setTextColor(R.id.w_ahorro, ctx.getResources().getColor(d.optBoolean("ahorroNeg", false) ? R.color.w_crit : R.color.w_good, null));
                rv.setTextViewText(R.id.w_disp, "Disponible " + d.optString("disponible", ""));
                int p = d.optInt("presupuesto", -1);
                if (p >= 0) {
                    rv.setViewVisibility(R.id.w_bud_row, View.VISIBLE);
                    rv.setProgressBar(R.id.w_bud_bar, 100, Math.min(100, p), false);
                    rv.setTextViewText(R.id.w_bud, "Presupuesto " + p + " % · " + d.optString("presupuestoTxt", ""));
                } else {
                    rv.setViewVisibility(R.id.w_bud_row, View.GONE);
                }
                rv.setTextViewText(R.id.w_upd, "Act. " + d.optString("actualizado", ""));
            }
            WidgetTheme.apply(rv, d, R.id.w_root, new int[]{R.id.w_gastos, R.id.w_disp}, new int[]{R.id.w_mes, R.id.w_ingresos, R.id.w_bud, R.id.w_upd});
            rv.setOnClickPendingIntent(R.id.w_root, WidgetData.openApp(ctx, null, 10));
            rv.setOnClickPendingIntent(R.id.w_add, WidgetData.openApp(ctx, "misfinanzas://nuevo", 11));
            manager.updateAppWidget(id, rv);
        }
    }
}
