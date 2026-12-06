package com.randomappsinc.studentpicker.grouping;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.randomappsinc.studentpicker.R;
import com.randomappsinc.studentpicker.models.NameDO;
import com.randomappsinc.studentpicker.utils.NameUtils;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * Displays the groups produced by name grouping.
 *
 * <p>Issue #185 — images in group selection: each group now renders {@link NameDO} objects
 * (with photo URIs) instead of bare name strings. When a name has a photo, a thumbnail is
 * loaded via Picasso beside the name text.
 *
 * <p>The data model changed from {@code List<List<String>>} to
 * {@code List<List<NameDO>>}; callers must supply NameDO lists (produced by
 * {@link com.randomappsinc.studentpicker.utils.NameUtils#createGroupsWithPhotos}).
 */
public class GroupMakingAdapter
        extends RecyclerView.Adapter<GroupMakingAdapter.GroupViewHolder> {

    private List<List<NameDO>> listOfGroups = new ArrayList<>();

    void setData(List<List<NameDO>> listOfGroups) {
        this.listOfGroups.clear();
        this.listOfGroups.addAll(listOfGroups);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public GroupViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.group_list_item, parent, false);
        return new GroupViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GroupViewHolder holder, int position) {
        holder.loadData();
    }

    @Override
    public int getItemCount() {
        return listOfGroups.size();
    }

    class GroupViewHolder extends RecyclerView.ViewHolder {

        @BindView(R.id.group_number) TextView groupNumber;

        GroupViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }

        void loadData() {
            groupNumber.setText(groupNumber.getContext()
                    .getString(R.string.group_number, getAdapterPosition() + 1));

            ViewGroup container = itemView.findViewById(R.id.group_names_container);
            container.removeAllViews();

            List<NameDO> namesInGroup = listOfGroups.get(getAdapterPosition());
            LayoutInflater inflater = LayoutInflater.from(itemView.getContext());

            for (int i = 0; i < namesInGroup.size(); i++) {
                NameDO nameDO = namesInGroup.get(i);

                // Build a horizontal row: optional photo thumbnail + name text.
                View row = inflater.inflate(R.layout.group_name_row, container, false);
                TextView nameText = row.findViewById(R.id.group_row_name);
                ImageView photo = row.findViewById(R.id.group_row_photo);

                nameText.setText(NameUtils.getPrefix(i) + nameDO.getName());

                String photoUri = nameDO.getPhotoUri();
                if (!TextUtils.isEmpty(photoUri)) {
                    photo.setVisibility(View.VISIBLE);
                    Picasso.get()
                            .load(photoUri)
                            .fit()
                            .centerCrop()
                            .into(photo);
                } else {
                    photo.setVisibility(View.GONE);
                }

                container.addView(row);
            }
        }
    }
}
