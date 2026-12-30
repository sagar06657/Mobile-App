package np.com.thapamagarsagar.FirstApp.Adaptor;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import np.com.thapamagarsagar.FirstApp.DetailsActivity;
import np.com.thapamagarsagar.FirstApp.Model.Item;
import np.com.thapamagarsagar.FirstApp.R;

public class ItemAdaptor extends RecyclerView.Adapter<ItemAdaptor.ItemViewHolder> {

    private final Item[] itemList;

    public ItemAdaptor(Item[] itemList) {
        this.itemList = itemList;
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item, parent, false);
        return new ItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        Item item = itemList[position];
        Context context = holder.itemView.getContext();

        holder.tvTitle.setText(item.getTitle());
        holder.tvDay.setText(context.getString(R.string.item_duration, item.getDay()));
        holder.tvCompany.setText(context.getString(R.string.item_company, item.getCompanyName()));
        holder.tvAppliedBy.setText(context.getString(R.string.item_applied_by, item.getAppliedBy()));

        if (holder.cvItem != null) {
            holder.cvItem.setOnClickListener(v -> {
                Intent i = new Intent(context, DetailsActivity.class);
                context.startActivity(i);
            });
        }
    }

    @Override
    public int getItemCount() {
        return itemList != null ? itemList.length : 0;
    }

    public static class ItemViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDay, tvCompany, tvAppliedBy;
        CardView cvItem;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvtitle);
            tvDay = itemView.findViewById(R.id.tvdays);
            tvCompany = itemView.findViewById(R.id.tvCompanyName);
            tvAppliedBy = itemView.findViewById(R.id.tvappliedby);
            cvItem = itemView.findViewById(R.id.cvItem);
        }
    }
}