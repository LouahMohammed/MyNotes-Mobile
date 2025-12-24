package com.ensa.mynotes;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

public class NoteAdapter extends BaseAdapter {
    private Context context;
    private List<Note> notes;
    private LayoutInflater inflater;

    public NoteAdapter(Context context, List<Note> notes) {
        this.context = context;
        this.notes = notes;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return notes.size();
    }

    @Override
    public Object getItem(int position) {
        return notes.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_note, parent, false);
            holder = new ViewHolder();
            holder.tvNom = convertView.findViewById(R.id.tvNoteNom);
            holder.tvDate = convertView.findViewById(R.id.tvNoteDate);
            holder.tvPriorite = convertView.findViewById(R.id.tvNotePriorite);
            holder.viewColorIndicator = convertView.findViewById(R.id.viewColorIndicator);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Note note = notes.get(position);
        holder.tvNom.setText(note.getNom());
        holder.tvDate.setText(note.getDate());
        holder.tvPriorite.setText(note.getPriorite());

        // Couleur selon la priorité
        int color;
        switch (note.getPriorite()) {
            case "Haute":
                color = Color.parseColor("#FF5252"); // Rouge
                break;
            case "Moyenne":
                color = Color.parseColor("#FFA726"); // Orange
                break;
            case "Basse":
                color = Color.parseColor("#66BB6A"); // Vert
                break;
            default:
                color = Color.GRAY;
        }
        holder.viewColorIndicator.setBackgroundColor(color);

        return convertView;
    }

    static class ViewHolder {
        TextView tvNom;
        TextView tvDate;
        TextView tvPriorite;
        View viewColorIndicator;
    }
}
