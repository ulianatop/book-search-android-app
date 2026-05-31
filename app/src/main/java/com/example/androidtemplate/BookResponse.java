// Uliana Topilina
// This class handles the data from the API

package com.example.androidtemplate;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class BookResponse
{
    // Match the "docs" in JSON
    @SerializedName("docs")
    private List<Book> books;

    public List<Book> getItems()
    {
        return books;
    }
}
