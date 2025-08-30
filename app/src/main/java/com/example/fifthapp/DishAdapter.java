package com.example.fifthapp;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fifthapp.databinding.ItemDishBinding;

import java.util.ArrayList;

public class DishAdapter extends RecyclerView.Adapter<DishAdapter.DishViewHolder> {

    private ArrayList<Dish> dishes;
    private ArrayList<Dish> allDishes;
    private RecyclerView recyclerView;

    public DishAdapter(ArrayList<Dish> dishes, RecyclerView recyclerView) {
        this.dishes = dishes;
        this.allDishes = new ArrayList<>(dishes);
        this.recyclerView = recyclerView;
    }

    @NonNull
    @Override
    public DishViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemDishBinding binding = ItemDishBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false
        );
        return new DishViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull DishViewHolder holder, int position) {
        holder.bind(dishes.get(position), position);
    }

    @Override
    public int getItemCount() {
        return dishes.size();
    }

    public class DishViewHolder extends RecyclerView.ViewHolder{
        private ItemDishBinding binding;

        public DishViewHolder(ItemDishBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Dish dish, int position){
            binding.dishName.setText(dish.getName());
            binding.dishPrice.setText(String.valueOf(dish.getPrice()));
            binding.dishImage.setImageResource(dish.getImageResId());

            if (dish.isSelected()) {
                binding.dishFrame.setImageDrawable(null);
                binding.dishFrame.setBackgroundResource(R.drawable.ic_burger_frame_selected);
                binding.dishName.setTextColor(ContextCompat.getColor(binding.getRoot().getContext(), R.color.white));
                binding.dishPrice.setTextColor(ContextCompat.getColor(binding.getRoot().getContext(), R.color.white));
                binding.dollar.setTextColor(ContextCompat.getColor(binding.getRoot().getContext(), R.color.white));
            } else {
                binding.dishFrame.setImageDrawable(null);
                binding.dishFrame.setBackgroundResource(R.drawable.ic_category_frame);
                binding.dishName.setTextColor(ContextCompat.getColor(binding.getRoot().getContext(), R.color.gray_dark));
                binding.dishPrice.setTextColor(ContextCompat.getColor(binding.getRoot().getContext(), R.color.gray_dark));
                binding.dollar.setTextColor(ContextCompat.getColor(binding.getRoot().getContext(), R.color.gray_dark));
            }

            binding.getRoot().setOnClickListener(view -> selectDish(position));
        }
        private void selectDish(int position) {
            for (Dish d : dishes) d.setSelected(false);
            Dish dish = dishes.get(position);
            dish.setSelected(true);

            dishes.remove(position);
            dishes.add(0, dish);
            notifyDataSetChanged();
            recyclerView.scrollToPosition(0);

        }
    }

    public void filter(String text) {
        dishes.clear();
        if (text.isEmpty()) {
            dishes.addAll(allDishes);
        } else {
            text = text.toLowerCase();
            for (Dish d : allDishes) {
                if (d.getName().toLowerCase().contains(text)) {
                    dishes.add(d);
                }
            }
        }

        // Automatically select first match
        if (!dishes.isEmpty()) {
            for (Dish d : dishes) d.setSelected(false);
            dishes.get(0).setSelected(true);
        }

        notifyDataSetChanged();
        recyclerView.scrollToPosition(0);
    }
}