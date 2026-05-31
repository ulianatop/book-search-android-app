// Uliana Topilina
// This class handles showing the book list in the RecyclerView

package com.example.androidtemplate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder>
{

    private final List<Book> bookList;
    private final OnItemClickListener listener;

    public interface OnItemClickListener
    {
        void onItemClick(Book book);
    }

    public BookAdapter(List<Book> bookList, OnItemClickListener listener)
    {
        this.bookList = bookList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        // Create a new view
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.book_item, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position)
    {
        holder.bind(bookList.get(position), listener);
    }

    @Override
    public int getItemCount()
    {
        return bookList.size();
    }

    public static class BookViewHolder extends RecyclerView.ViewHolder
    {
        TextView title;
        TextView author;
        ImageView cover;

        public BookViewHolder(View itemView)
        {
            super(itemView);
            title = itemView.findViewById(R.id.book_title);
            author = itemView.findViewById(R.id.book_author);
            cover = itemView.findViewById(R.id.book_cover);
        }

        public void bind(Book book, OnItemClickListener listener)
        {
            title.setText(book.getTitle());
            author.setText(book.getAuthorName()[0]);

            // Load the book cover
            if (book.getCoverId() != 0)
            {
                String coverUrl = "https://covers.openlibrary.org/b/id/" + book.getCoverId() + "-L.jpg";
                Glide.with(itemView.getContext()).load(coverUrl).into(cover);
            }
            else
            {
                // If no cover, show a placeholder
                cover.setImageResource(R.drawable.ic_launcher_foreground);
            }

            // Open book details
            itemView.setOnClickListener(v ->
            {
                if (listener != null)
                {
                    listener.onItemClick(book);
                }
            });
        }
    }
}

