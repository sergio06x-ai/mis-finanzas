package co.misfinanzas.app;

import android.view.View;
import android.widget.RemoteViews;
import org.json.JSONArray;
import org.json.JSONObject;

/** Llena filas con nombre, porcentaje, barra de color según estado y texto de detalle. */
final class BarRows {
    private BarRows() {}

    static int fill(RemoteViews rv, JSONArray list, int[] rows, int[] names, int[] pcts, int[] texts,
                    int[] good, int[] warn, int[] crit, int[] acc) {
        int n = list == null ? 0 : Math.min(rows.length, list.length());
        for (int i = 0; i < rows.length; i++) {
            JSONObject it = i < n ? list.optJSONObject(i) : null;
            if (it == null) { rv.setViewVisibility(rows[i], View.GONE); continue; }
            rv.setViewVisibility(rows[i], View.VISIBLE);
            int p = Math.max(0, Math.min(100, it.optInt("p", 0)));
            rv.setTextViewText(names[i], it.optString("n", ""));
            rv.setTextViewText(pcts[i], p + " %");
            rv.setTextViewText(texts[i], it.optString("t", ""));
            String c = it.optString("c", "info");
            int show = "good".equals(c) ? good[i] : "warn".equals(c) ? warn[i] : "crit".equals(c) ? crit[i] : acc[i];
            int[] all = {good[i], warn[i], crit[i], acc[i]};
            for (int id : all) {
                if (id == show) {
                    rv.setViewVisibility(id, View.VISIBLE);
                    rv.setProgressBar(id, 100, p, false);
                } else {
                    rv.setViewVisibility(id, View.GONE);
                }
            }
        }
        return n;
    }
}
