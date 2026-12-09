package co.misfinanzas.app;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.widget.RemoteViews;
import org.json.JSONObject;

/** Widget "Acciones rápidas": registrar gasto, ingreso o transferencia, o abrir el calendario. */
public class AccionesWidget extends AppWidgetProvider {

    @Override
    public void onUpdate(Context ctx, AppWidgetManager manager, int[] ids) {
        render(ctx, manager, ids);
    }

    static void render(Context ctx, AppWidgetManager manager, int[] ids) {
        JSONObject d = WidgetData.read(ctx);
        for (int id : ids) {
            RemoteViews rv = new RemoteViews(ctx.getPackageName(), R.layout.widget_acciones);
            WidgetTheme.apply(rv, d, R.id.a_root, new int[]{R.id.a_ingreso, R.id.a_transf, R.id.a_cal}, null);
            rv.setOnClickPendingIntent(R.id.a_gasto, WidgetData.openApp(ctx, "misfinanzas://nuevo?tipo=gasto", 60));
            rv.setOnClickPendingIntent(R.id.a_ingreso, WidgetData.openApp(ctx, "misfinanzas://nuevo?tipo=ingreso", 61));
            rv.setOnClickPendingIntent(R.id.a_transf, WidgetData.openApp(ctx, "misfinanzas://nuevo?tipo=transferencia", 62));
            rv.setOnClickPendingIntent(R.id.a_cal, WidgetData.openApp(ctx, "misfinanzas://calendario", 63));
            manager.updateAppWidget(id, rv);
        }
    }
}
