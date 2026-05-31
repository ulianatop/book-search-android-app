// Uliana Topilina
// This class sets up the search bar and RecyclerView
// Makes the API request and shows the results
// Opens the detail screen when you click on the book

package com.example.androidtemplate;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.annotation.NonNull;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity
{
    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private BookAdapter adapter;
    private EditText searchEditText;
    private Button searchButton;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        searchEditText = findViewById(R.id.searchEditText);
        searchButton = findViewById(R.id.searchButton);
        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progressBar);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setVisibility(View.VISIBLE);

        // Load books by default query "lord"
        searchBooks("lord");

        searchButton.setOnClickListener(view ->
        {
            String query = searchEditText.getText().toString().trim();

            if (query.isEmpty())
            {
                Toast.makeText(MainActivity.this, "Please enter book title or author name", Toast.LENGTH_SHORT).show();
            }
            else
            {
                searchBooks(query);
            }

            // Hide the keyboard
            InputMethodManager manager = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            if (manager != null)
            {
                manager.hideSoftInputFromWindow(searchEditText.getWindowToken(), 0);
            }
        });
    }

    private void searchBooks(String query)
    {
        // Show the loading process
        progressBar.setVisibility(View.VISIBLE);

        // Make an API call
        RetrofitClient.getApiService().searchBooks(query).enqueue(new Callback<BookResponse>()
        {
            @Override
            public void onResponse(@NonNull Call<BookResponse> call, @NonNull Response<BookResponse> response)
            {
                progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null)
                {
                    // Get the list of books
                    List<Book> books = response.body().getItems();

                    // If books are found
                    if (books != null && !books.isEmpty())
                    {
                        // Create a new adapter with the list of books
                        adapter = new BookAdapter(books, book ->
                        {
                            // Open the second activity with book details
                            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                            intent.putExtra("book", book);
                            startActivity(intent);
                        });
                        recyclerView.setAdapter(adapter);
                    }
                    else
                    {
                        Toast.makeText(MainActivity.this, "No results", Toast.LENGTH_SHORT).show();
                    }
                }
                else
                {
                    Toast.makeText(MainActivity.this, "Failed to load results", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<BookResponse> call, @NonNull Throwable t)
            {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
