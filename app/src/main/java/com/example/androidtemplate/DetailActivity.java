// Uliana Topilina
// This class shows details about the selected book

package com.example.androidtemplate;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class DetailActivity extends AppCompatActivity
{
    private TextView titleText;
    private TextView authorText;
    private ImageView coverImage;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Button backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());

        titleText = findViewById(R.id.detail_title);
        authorText = findViewById(R.id.detail_author);
        coverImage = findViewById(R.id.detail_cover);

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("book"))
        {
            // Get book data
            Book book = (Book) intent.getSerializableExtra("book");

            if (book != null)
            {
                titleText.setText(book.getTitle());
                authorText.setText(book.getAuthorName()[0]);

                // Load the book cover
                if (book.getCoverId() != 0)
                {
                    String coverUrl = "https://covers.openlibrary.org/b/id/" + book.getCoverId() + "-L.jpg";
                    Glide.with(this).load(coverUrl).into(coverImage);
                }
                else
                {
                    // If no cover, show a placeholder
                    coverImage.setImageResource(R.drawable.ic_launcher_foreground);
                }
            }
        }
    }
}
