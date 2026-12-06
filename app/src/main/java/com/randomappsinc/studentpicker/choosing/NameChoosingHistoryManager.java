package com.randomappsinc.studentpicker.choosing;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.afollestad.materialdialogs.MaterialDialog;
import com.randomappsinc.studentpicker.R;
import com.randomappsinc.studentpicker.models.ListInfo;
import com.randomappsinc.studentpicker.models.NameDO;
import com.randomappsinc.studentpicker.utils.NameUtils;
import com.randomappsinc.studentpicker.utils.UIUtils;
import com.squareup.picasso.Picasso;

import java.util.List;

/**
 * Shows the user their name-choosing history in a dialog.
 *
 * <p>Issue #181 — images in name history: each history entry now stores a {@link NameDO}
 * (name + photo URI) instead of a bare string. When a chosen name has a photo, a thumbnail
 * appears beside the name in the history dialog using Picasso.
 *
 * <p>The dialog holds a dynamically built list of rows. Because MaterialDialog only accepts a
 * single CharSequence as {@code setContent()}, we inflate a vertical LinearLayout containing
 * one {@link R.layout#name_history_item} row per entry and pass that view as content.
 */
class NameChoosingHistoryManager {

    interface Delegate {
        ListInfo getChoosingStateListInfo();
    }

    private Delegate delegate;
    private MaterialDialog dialog;
    private Context context;

    NameChoosingHistoryManager(Delegate delegate, Context context) {
        this.delegate = delegate;
        this.context = context;
    }

    void maybeShowNamesHistory() {
        List<NameDO> nameHistory = delegate.getChoosingStateListInfo().getNameHistory();
        if (!nameHistory.isEmpty()) {
            showHistoryDialog(nameHistory);
        } else {
            UIUtils.showLongToast(R.string.empty_names_history, context);
        }
    }

    private void showHistoryDialog(List<NameDO> nameHistory) {
        dialog = new MaterialDialog.Builder(context)
                .title(R.string.chosen_names_history)
                .positiveText(R.string.okay)
                .neutralText(R.string.clear)
                .negativeText(R.string.copy_text)
                .customView(buildHistoryView(nameHistory), false)
                .onNeutral((d, which) -> {
                    delegate.getChoosingStateListInfo().clearNameHistory();
                    UIUtils.showShortToast(R.string.name_history_cleared, d.getContext());
                })
                .onNegative((d, which) -> NameUtils.copyNamesToClipboard(
                        getFormattedNameHistory(),
                        0,
                        true,
                        context))
                .build();
        dialog.show();
    }

    /**
     * Builds a vertical list of history rows. Each row shows the chosen name; if that name
     * has a photo, the thumbnail appears to its left via Picasso.
     */
    private View buildHistoryView(List<NameDO> nameHistory) {
        LinearLayout container = new LinearLayout(context);
        container.setOrientation(LinearLayout.VERTICAL);

        LayoutInflater inflater = LayoutInflater.from(context);
        for (NameDO nameDO : nameHistory) {
            View row = inflater.inflate(R.layout.name_history_item, container, false);

            TextView nameView = row.findViewById(R.id.history_item_name);
            ImageView photoView = row.findViewById(R.id.history_item_photo);

            nameView.setText(nameDO.getName());

            String photoUri = nameDO.getPhotoUri();
            if (!TextUtils.isEmpty(photoUri)) {
                photoView.setVisibility(View.VISIBLE);
                Picasso.get()
                        .load(photoUri)
                        .fit()
                        .centerCrop()
                        .into(photoView);
            } else {
                photoView.setVisibility(View.GONE);
            }

            container.addView(row);
        }
        return container;
    }

    /**
     * Produces a plain-text rendering of the history (names only, newline-separated) for the
     * clipboard copy action.
     */
    private String getFormattedNameHistory() {
        List<NameDO> nameHistory = delegate.getChoosingStateListInfo().getNameHistory();
        StringBuilder namesHistory = new StringBuilder();
        for (int i = 0; i < nameHistory.size(); i++) {
            if (i != 0) {
                namesHistory.append("\n");
            }
            namesHistory.append(nameHistory.get(i).getName());
        }
        return namesHistory.toString();
    }
}
